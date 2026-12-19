# 03 — Internal RAG Chat & 99% Token-Reduction Log Analyzer

## 1. Problem & Scale
- Users / services, log sizes, LLM cost & latency constraints:
  - _TODO_

## 2. High-Level Architecture
- Core components (RAG pipeline, FAISS index, Robot Framework log analyzer):
  - _TODO_

## 3. Top 3 Engineering Trade-Offs
1. _TODO_
2. _TODO_
3. _TODO_

## 4. Failure Modes & Safeguards
- Hallucination guardrails, retrieval misses, losing root-cause signal during log compression:
  - _TODO_

## 5. Measurable Impact
- Concrete before/after numbers (up to 99% token reduction, support deflection, debug speed):
  - _TODO_

---

## Mandatory Interviewer Questions to Pre-Answer
1. **FAISS vs. Vector DB:** Why FAISS now, and when would you migrate to a dedicated vector DB? (Scale, metadata filtering, multi-node HA, ops overhead.)
2. **99% Token Savings:** How does the log analyzer achieve up to 99% token savings without dropping root-cause signal?

## 6. Gaps to Tighten
<!-- Antigravity appends weak answers after Saturday Staff-level grilling -->
