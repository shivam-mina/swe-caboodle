# 02 — Full Observability Stack from Scratch (Prometheus, OTel, Loki, Grafana)

## 1. Problem & Scale
- Users / services, log & metric volume, gap closed (RMI Network Division Award):
  - _TODO_

## 2. High-Level Architecture
- Core components (Prometheus, Alertmanager, OpenTelemetry, Loki, kube-state-metrics, Blackbox Exporter, Grafana):
  - _TODO_

## 3. Top 3 Engineering Trade-Offs
1. _TODO_
2. _TODO_
3. _TODO_

## 4. Failure Modes & Safeguards
- High-cardinality label explosions, scrape overhead, retention costs, alert fatigue:
  - _TODO_

## 5. Measurable Impact
- Concrete before/after numbers (MTTD/MTTR, log retention window, active users):
  - _TODO_

---

## Mandatory Interviewer Questions to Pre-Answer
1. **Cardinality & Cost:** How did you control high-cardinality label explosions, scrape overhead, and Loki/Prometheus retention costs?
2. **Alerting:** How did you structure Alertmanager rules to avoid alert fatigue?

## 6. Gaps to Tighten
<!-- Antigravity appends weak answers after Saturday Staff-level grilling -->
