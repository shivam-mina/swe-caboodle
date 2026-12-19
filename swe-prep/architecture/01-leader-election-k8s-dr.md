# 01 — Stateful Scheduler Leader Election, Two-Cluster K8s HA/DR & Cisco CX Migration

> **30-Second Interview Hook:**
> I owned the backend and Kubernetes platform architecture for Rakuten Mobile's internal QA test execution platform (Java/Spring Boot, PostgreSQL, Redis, MinIO, Keycloak). To eliminate single-point-of-failure outages and duplicate test triggers across flaky lab networks, I implemented DB-based leader election for our stateful scheduler, deployed active/standby multi-cluster HA/DR across two Kubernetes clusters with F5 CIS alongside the network team, and led the test-case migration off Cisco CX Test Automation Manager while remediating broken RBAC and centralizing identity on Keycloak OIDC.

---

## 1. Requirements (Hello Interview Step 1)

### Functional Requirements
- **Scheduled & On-Demand Execution:** Trigger and track automated telecom/network test suites against physical and virtual lab environments without duplicate runs.
- **Multi-Cluster Failover:** Route user traffic and execution control cleanly to a standby Kubernetes cluster when the primary cluster or zone degrades.
- **Secure Multi-Tenant Access:** Authenticate engineers centrally via Keycloak (OIDC) and enforce strict least-privilege RBAC across both Kubernetes workloads and application APIs.
- **Legacy Cutover:** Migrate existing test suites and execution history from Cisco CX Test Automation Manager with zero loss of critical test definitions.

### Non-Functional Requirements & Real Scale
- **Availability / Continuity:** [FILL: e.g., 99.9% platform uptime] across planned cluster maintenance and unplanned node/cluster failures.
- **RPO / RTO:** Recovery Point Objective `[FILL: e.g., < 1 min / zero committed job loss via PG replication]`; Recovery Time Objective `[FILL: e.g., < X mins via F5 CIS pool failover]`.
- **Execution Safety (Exactly-Once Triggering):** At most one active scheduler instance dispatches a due job—duplicate triggers corrupt shared lab hardware state.
- **Failure Isolation:** Unreliable lab network links must fail individual test runs gracefully without stalling the scheduler or exhausting Spring Boot thread/connection pools.
- **Scale Context:** `[FILL: ~X concurrent engineers, ~Y daily test executions, ~Z migrated Cisco CX test cases]`.

---

## 2. Core Entities & Data Model (Hello Interview Step 2)

- **`scheduler_leases` (PostgreSQL):** Single-row (or per-shard) lock table storing `lock_name (PK)`, `holder_id` (pod name / UUID), `lease_until (timestamp)`, and `fencing_token (BIGINT monotonic counter)`.
- **`test_jobs` / `test_runs`:** `run_id`, `suite_id`, `status` (`QUEUED`, `DISPATCHED`, `RUNNING`, `PASSED`, `FAILED`, `TIMED_OUT`), `idempotency_key`, `fencing_token`, `heartbeat_at`, `artifact_uri` (MinIO path).
- **`identities` & `roles` (Keycloak OIDC + App/K8s RBAC):** OIDC groups/claims mapped to namespace-scoped K8s `RoleBindings` and Spring Security method/endpoint permissions.

---

## 3. Key Interfaces & Control Flow (Hello Interview Step 3)

- **User / CI Ingress:** `HTTPS -> F5 BIG-IP (managed dynamically by F5 CIS) -> Cluster Ingress/Service -> Spring Boot API (OIDC JWT validation via Keycloak)`
- **Leader Lease Acquisition (Internal):** Atomic conditional `UPDATE` / `INSERT ... ON CONFLICT` against PostgreSQL every `T` seconds (`[FILL: e.g., 5s heartbeat, 15s TTL]`).
- **Execution Dispatch:** Active leader polls due `test_jobs`, marks `DISPATCHED` with `fencing_token` inside a DB transaction, dispatches to execution workers, and persists logs/artifacts to MinIO.

---

## 4. High-Level Architecture (Hello Interview Step 4)

```mermaid
flowchart TB
    Users[Engineers / CI Pipelines] --> F5[F5 BIG-IP LTM/GTM]
    subgraph Primary[Kubernetes Cluster A - Primary]
        CIS_A[F5 CIS Controller] -. watches Services/CRDs .-> F5
        API_A[Spring Boot API + Keycloak OIDC]
        Sched_A[Stateful Scheduler - Active Leader]
    end
    subgraph Standby[Kubernetes Cluster B - Standby/DR]
        CIS_B[F5 CIS Controller] -. watches Services/CRDs .-> F5
        API_B[Spring Boot API + Keycloak OIDC]
        Sched_B[Stateful Scheduler - Standby]
    end
    F5 --> API_A
    F5 -. failover .-> API_B
    API_A & Sched_A --> PG[(PostgreSQL + Lease Table)]
    API_B & Sched_B --> PG
    Sched_A --> Labs[Unreliable Lab Network Targets]
    API_A --> MinIO[(MinIO Artifacts)]
    API_A --> Redis[(Redis Cache/State)]
```

---

## 5. Deep Dives & Engineering Trade-Offs (Hello Interview Step 5)

### Deep Dive 1: DB-Based Leader Election for the Stateful Scheduler
- **Problem:** Running multiple scheduler pods for HA caused race conditions and duplicate test executions on shared lab equipment; running 1 pod caused downtime during rolling upgrades or node evictions.
- **Mechanism:** Pods compete for a timed lease row in PostgreSQL using an atomic conditional update (`WHERE lease_until < NOW() OR holder_id = :podId`) that increments a monotonic `fencing_token`. Only the lease holder runs the scheduling loop and renews every `[FILL: e.g., TTL / 3]`.
- **Split-Brain & GC Pause Protection:** If the old leader pauses (long JVM GC or network partition) and wakes up after its lease expired, any state mutation it sends carries a stale `fencing_token` and is rejected by the DB/downstream guard (`WHERE fencing_token = current_token`).
- **Trade-Off (Why PostgreSQL over ZooKeeper / etcd / Kubernetes Lease API?):**
  - *Rejected ZooKeeper / Consul:* Unnecessary operational overhead for a single-cluster/two-cluster control plane already backed by HA PostgreSQL.
  - *Rejected K8s Lease API:* A Kubernetes `Lease` object is scoped to a single cluster's etcd—it does **not** protect against two leaders running simultaneously across *two separate clusters* during a DR event. Anchoring the lease in the shared/replicated DB solves both intra-cluster and cross-cluster split-brain with zero new infrastructure.
  - *When I would outgrow this:* At thousands of independent lease keys or sub-second failover requirements, I would move coordination to etcd/Raft or partition via Temporal.io.

### Deep Dive 2: Two-Cluster Kubernetes HA/DR with F5 CIS
- **What Problem F5 CIS Actually Solves:** In an enterprise telecom environment with hardware/virtual F5 BIG-IP load balancers sitting outside Kubernetes, manually updating F5 pool members every time K8s pods reschedule or scale breaks automation. **F5 Container Ingress Services (CIS)** runs inside each cluster, watches Kubernetes Services/Routes/CRDs, and automatically syncs live pod/node endpoints and health monitors into F5 BIG-IP via AS3 declarations.
- **Cross-Team Execution:** Partnered directly with the network team to define BGP/routing boundaries, health-check endpoints (`/actuator/health/readiness`), TLS termination, and failover thresholds so cluster-level outages shift traffic cleanly to Cluster B.
- **Data Layer Continuity:** `[FILL: Specify exact PG/MinIO replication mode between Cluster A and B—e.g., streaming replication + promotion runbook, or shared external DB—and your tested failover time]`.

### Deep Dive 3: Designing for Partial Failure (Lab Network Unreliability)
- **Context:** Unlike clean cloud-to-cloud APIs, physical telecom lab networks suffered intermittent packet loss, hanging TCP connections, and mid-run environment drops.
- **Failure Isolation Patterns Applied:**
  - **Bounded Timeouts & Thread Isolation:** Replaced unbounded blocking calls with explicit connect/read timeouts and isolated executor pools in Java/Spring Boot so hung lab targets could not starve API threads or DB connections (HikariCP).
  - **Heartbeat & Reaper Loop:** Execution workers emit periodic heartbeats; a separate reaper marks silently dead runs as `TIMED_OUT` rather than leaving lab resources locked forever.
  - **Idempotent Retries & Classified Errors:** Separated transient transport errors (safe to retry with jittered backoff) from deterministic test failures or hardware faults (fail fast + surface diagnostic logs).

### Deep Dive 4: Cisco CX Test Automation Manager Migration & Broken RBAC Fix
- **Migration Strategy:** Audited legacy Cisco CX test definitions, built repeatable migration/validation tooling to port test cases onto the internal platform, ran parallel verification `[FILL: e.g., shadow runs / parity checks]`, and decommissioned legacy dependencies without disrupting QA teams.
- **Fixing Broken RBAC + Keycloak OIDC:**
  - *What was broken:* `[FILL: e.g., Overly permissive cluster-admin / default ServiceAccount bindings in K8s and inconsistent legacy app-level permissions after migration]`.
  - *Fix:* Replaced shared/over-privileged accounts with least-privilege K8s `ServiceAccounts`, namespace-scoped `Roles`/`RoleBindings`, and centralized authentication/authorization through **Keycloak OIDC** so role changes propagate immediately via short-lived JWT claims and Spring Security guards.

---

## 6. Measurable Impact (Fill Exact Numbers Before Interviews)
- **Availability / Failover:** `[FILL: e.g., Eliminated single-cluster downtime; verified failover in X minutes]`.
- **Reliability:** `[FILL: e.g., Reduced duplicate scheduler triggers to 0; cut stuck/zombie lab jobs by X%]`.
- **Migration & Security:** `[FILL: e.g., Migrated X test suites from Cisco CX; resolved Y critical RBAC/OWASP Top 10 findings]`.

---

## 7. Staff-Level Interviewer Grill Questions (Rehearse Out Loud)

1. **"Walk me through the exact timeline of a split-brain event if Leader Pod A hits a 20-second JVM Stop-the-World GC pause."**
   - *Target answer:* Lease TTL expires at `t=15s`; Pod B acquires the lease with `fencing_token = N+1` at `t=16s`; Pod A wakes at `t=20s` holding token `N`. Explain where token `N` is validated before side effects hit the DB or lab target—and admit honestly if any non-idempotent side effect occurs outside the DB transaction.
2. **"Why didn't you just use `SELECT ... FOR UPDATE SKIP LOCKED` instead of leader election?"**
   - *Target answer:* Great contrast—`SKIP LOCKED` works well for stateless competing consumers pulling independent rows from a queue, whereas our stateful scheduler needed `[FILL: e.g., single global coordination over shared lab fixtures / cron evaluation / in-memory scheduling state]`. Knowing *when* `SKIP LOCKED` beats leader election is a classic Staff signal.
3. **"Your database is now the coordinator for leader election. What happens when PostgreSQL itself fails over between Cluster A and Cluster B?"**
   - *Target answer:* Walk through DB failover detection, HikariCP stale-connection eviction, read-only standby rejection, and how schedulers pause dispatch cleanly until the new primary accepts writes.
4. **"What happens if F5 CIS itself crashes or loses connectivity to F5 BIG-IP?"**
   - *Target answer:* Explain the data-plane vs. control-plane split—existing F5 pool members keep serving traffic (data plane survives), while dynamic endpoint updates pause until CIS restarts and reconciles declarative state.
5. **"During the Cisco CX RBAC fix, how did you tighten permissions without breaking live CI pipelines or QA engineers?"**
   - *Target answer:* Audit actual API/K8s verb usage first, roll out least-privilege roles in a staging/canary namespace, enforce via Helm values + Keycloak group mapping, and verify zero 403 regressions before revoking legacy bindings.

---

## 8. Gaps to Tighten (Updated After Saturday Antigravity Grills)
- [ ] Fill all `[FILL: ...]` metrics with exact real numbers from Rakuten.
- [ ] Verify exact PostgreSQL lease SQL query & clock-skew protection (`NOW()` DB server time, never pod local `System.currentTimeMillis()`).
- [ ] Write down exact F5 CIS CRD/mode used (`VirtualServer` / `TransportServer` / `ClusterIP` vs. `NodePort`).
