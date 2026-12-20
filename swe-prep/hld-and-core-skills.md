# HLD, Architecture Deep-Dives & Core Skills

**Cadence:**
- **Saturday (90 min):** Draft or Staff-grill one Rakuten 1-Pager or one Classic HLD prompt.
- **Sunday (60 min):** Work through 2–3 `Core` Skills checkboxes below (tie every topic to a real production story).
- **Freeze Rule:** No adding `Mid-depth` or `Peripheral` topics until all `Core` items and all 4 Architecture 1-Pagers are checked off.

---

## Part A: 4 Rakuten Architecture 1-Pagers (Finish by Mid-March)
Create/update one file per project inside `swe-prep/architecture/`:
- [ ] `01-leader-election-k8s-dr.md` — Stateful scheduler DB leader election + two-cluster K8s HA/DR + F5 CIS integration + Cisco CX RBAC migration
- [ ] `02-observability-stack.md` — Prometheus, Alertmanager, OpenTelemetry, Loki, Grafana built from scratch (RMI Network Division Award)
- [ ] `03-rag-log-analyzer.md` — Internal RAG documentation chat + 99% token-reduction Robot Framework log analyzer
- [ ] `04-temporal-multi-agent.md` — Natural-language, self-healing multi-agent test automation on Temporal.io

### Mandatory Interviewer Questions to Pre-Answer
- **For `01-leader-election-k8s-dr.md`:**
  - Explain your DB-based leader election design in depth (split-brain prevention, lease expiry, fencing tokens).
  - What problem does F5 CIS actually solve in your two-cluster HA deployment, and how did you partner with the network team?
  - Partial failure story: how did you design around lab network unreliability?
  - How did you diagnose and fix broken RBAC during the Cisco CX Test Automation Manager migration?
- **For `02-observability-stack.md`:**
  - How did you control high-cardinality label explosions, scrape overhead, and Loki/Prometheus retention costs?
- **For `03-rag-log-analyzer.md`:**
  - **Why FAISS now, and when would you migrate to a dedicated vector DB?** (Trade-offs: scale, metadata filtering, multi-node HA, ops overhead.)
  - **How does the log analyzer achieve up to 99% token savings** without dropping root-cause signal?
- **For `04-temporal-multi-agent.md`:**
  - **How does tool search select reliably from a large API surface?**
  - **How does the orchestrator decide routing** across agents, handle non-deterministic LLM failures, and cap retry/token loops inside Temporal workflows?

### 1-Pager Structure
> **1. Problem & Scale:** Users/services, QPS/volume, SLA, real constraints.
> **2. High-Level Architecture:** Core components, data flow, storage choices.
> **3. Top 3 Engineering Trade-Offs:** What you chose, what you rejected, and why.
> **4. Failure Modes & Safeguards:** Partial failures, split-brain, RPO/RTO, cardinality/token spikes.
> **5. Measurable Impact:** Concrete before/after numbers.
> **6. Gaps to Tighten:** (Antigravity appends weak answers after Saturday Staff-level grilling.)

---

## Part B: Hello Interview + Verified 2026 Tokyo HLD/LLD Track

### Step 0 — Framework (First Saturday, 60 min)
- [ ] **Hello Interview — System Design in a Hurry:** Delivery Framework + Redis / Kafka / Temporal deep dives

### Step 1 — 6 Core Prompts (Directly Mapped to 2025–2026 Tokyo Reports)
- [ ] **1. Ticketmaster (LLD + HLD)** *(PayPay Feb 2026)* — Entities, DB schema, APIs, concurrent bookings, table indexing, Elasticsearch-to-DB sync
- [ ] **2. Coupon Generation & Application Service** *(PayPay Sep 2026)* — High-throughput redemption, zero SPOF, per-user limits, idempotency
- [ ] **3. Payment System / Double-Charge Prevention** *(PayPay 2025–26)* — Idempotency keys, multi-device single-action lock, rate limiting at scale
- [ ] **4. Distributed Job Scheduler** *(Hello Interview + your Rakuten story)* — DB leader election, fencing tokens, failover
- [ ] **5. Metrics & Log Monitoring System** *(Hello Interview + your Rakuten story)* — Ingestion, cardinality, retention, alerting
- [ ] **6. Rate Limiter + Distributed Cache** *(PayPay / SmartNews)* — Cache crash recovery, Redis OOM/eviction, thundering herd

### Step 2 — Applied AI Edge
- [ ] **Hello Interview — Agentic System Design in a Hurry:** Agent Loop & Harness, Context Engineering, Permissions & Recovery

---

## Part C: `Core` Skills Checklist

### Java & Spring Boot (`Core`)
- [ ] REST API design, exception handling, dependency injection
- [ ] Concurrency: threads, locks, executors *(tie to stateful scheduler service)*
- [ ] Spring Security basics *(tie to Keycloak / OIDC work)*
- [ ] JVM memory model and garbage collection tuning
- [ ] Spring `@Transactional` proxy traps, isolation/propagation, HikariCP sizing

### Kubernetes & Infra (`Core`)
- [ ] Pods, Deployments, Services, Ingress, RBAC *(tie to fixing broken RBAC during Cisco CX migration)*
- [ ] Helm chart structure and templating
- [ ] StatefulSets and leader election patterns *(tie to DB-based leader election)*
- [ ] Multi-cluster architecture and failover *(tie to two-cluster HA + F5 CIS)*
- [ ] ConfigMaps, Secrets, and environment config management
- [ ] Resource requests/limits and autoscaling (HPA/VPA)

### System Design / HA (`Core`)
- [ ] CAP theorem trade-offs and distributed systems basics
- [ ] Load balancing concepts *(F5 CIS — exact problem solved)*
- [ ] Designing for partial failure *(lab network unreliability story)*

### Data, Observability & Applied AI (`Core`)
- [ ] PostgreSQL: MVCC/vacuuming, B-Tree vs. GIN indexes, `EXPLAIN ANALYZE`, pessimistic vs. optimistic locking
- [ ] Redis: event loop, RDB vs. AOF, eviction policies, distributed locks & fencing
- [ ] Observability: Prometheus scraping/cardinality, OpenTelemetry pipelines, Loki log indexing, alert fatigue reduction
- [ ] Applied AI Infra: FAISS vs. vector DB migration triggers, large API surface tool search, orchestrator routing, token compression evals
- [ ] Security: OWASP Top 10 fixes you shipped in production

---

## Part D: Verified Tokyo Backend Scenario Playbook (Sunday Rotation)

### 1. PayPay Kafka & Resilience Scenarios (Rehearse Out Loud)
- [ ] **Order Status Event Stream (`created -> completed -> fulfilled -> cancelled`):**
  - Does Kafka guarantee global ordering vs. per-partition ordering?
  - How do you guarantee same-order events hit the same partition (partition key = `order_id`, rebalancing caveats)?
  - How do you recover from out-of-order delivery (state machine version/sequence check, buffering/DLQ)?
  - Producer idempotency (`enable.idempotence=true`) vs. consumer idempotency (dedup table / unique constraint)?
- [ ] **Downstream Latency Isolation (`barcode` + `paymentMethod` + `recommendation`):**
  - When `recommendation` spikes latency, how do you protect checkout?
  - **Circuit Breaker** (closed / open / half-open; count vs. time-based) vs. **Feature Flag** (manual kill-switch / degradation) — when to use each?
  - **Thundering Herd / Cache Crash:** Request coalescing (singleflight), probabilistic early expiration, jittered TTLs, graceful DB fallback.
- [ ] **Redis & DB Internals:**
  - High-read / low-write DB-cache sync patterns (cache-aside, write-through, CDC/outbox).
  - What happens when Redis hits `maxmemory` (`noeviction` vs. `allkeys-lru`, OOM mitigation)?
  - SQL isolation levels (`READ COMMITTED`, `REPEATABLE READ`, `SERIALIZABLE`), index trade-offs, optimistic vs. pessimistic locking, `PUT` vs. `PATCH`.

### 2. Mercari OA Non-DSA Combo (1 Sunday Block in March)
- [ ] **SQL Practice:** 10 realistic queries covering `JOIN`s, `GROUP BY`/`HAVING`, window functions (`ROW_NUMBER`, `RANK`), and indexing (`EXPLAIN ANALYZE`).
- [ ] **HTTP & API Task:** Writing a clean paginated HTTP client request in Java (`HttpClient` + JSON parsing), status codes (409/422/429/503), idempotent methods, TLS/TCP basics.

### 3. SmartNews Domain Knowledge Scope (Reference Only — Don't Read Cover-to-Cover)
- [ ] **DDIA (Ch. 2, 3, 5–9):** Storage engines (LSM vs. B-Tree), replication lag, partitioning/hot keys, transactions/isolation, distributed consensus/clocks.
- [ ] **High Performance Browser Networking (Ch. 2–4):** TCP handshake/slow-start, TLS handshake, HTTP/1.1 vs. HTTP/2 multiplexing.
