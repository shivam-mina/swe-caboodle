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

## Part B: Hello Interview HLD Track (Single Source Only)

**Study Rule (90 min on Saturday):** Spend **25 min** sketching your own design using Hello Interview's Delivery Framework *before* opening their solution, **45 min** comparing bottlenecks and trade-offs, and **20 min** logging only the 3–4 gaps you missed.

### Step 0 — Read Once (First Saturday, 60 min)
- [ ] **System Design in a Hurry:** Delivery Framework (Requirements -> Core Entities -> API -> High-Level -> Deep Dives)
- [ ] **Key Technologies Refresh:** Redis, Kafka, Temporal

### Step 1 — 6 Core Backend & Platform Breakdowns (1 per weekend)
- [ ] **1. Rate Limiter** — Token bucket/sliding window, Redis atomicity, multi-node limits
- [ ] **2. Job Scheduler** — Directly reinforces your stateful scheduler & leader election story
- [ ] **3. Metrics Monitoring** — Directly reinforces your Prometheus/OTel/Loki observability story
- [ ] **4. Distributed Cache** — Consistent hashing, hot keys, eviction, thundering herd
- [ ] **5. Notification System** — Async queues, retries with backoff, rate-limited fan-out
- [ ] **6. Payment System** *(or Ticketmaster)* — Strong consistency, idempotency keys, double-spend/booking prevention (high-frequency for PayPay, Mercari, Money Forward)

### Step 2 — Applied AI Infra Edge (Your ¥9M–¥11M+ Differentiator)
- [ ] **Agentic System Design in a Hurry:** Agent Loop & Harness, Context Engineering, Permissions & Recovery
- [ ] **ChatGPT Breakdown** — Streaming, inference scaling, context/caching trade-offs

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
