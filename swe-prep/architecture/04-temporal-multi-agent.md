# 04 — Self-Healing Multi-Agent Test Automation on Temporal.io

## 1. Problem & Scale
- Users / test suites, API surface size, latency & reliability constraints:
  - _TODO_

## 2. High-Level Architecture
- Core components (Natural-language input, multi-agent orchestrator, tool search, Temporal.io workflows, deterministic script compiler):
  - _TODO_

## 3. Top 3 Engineering Trade-Offs
1. _TODO_
2. _TODO_
3. _TODO_

## 4. Failure Modes & Safeguards
- Non-deterministic LLM failures, infinite retry/token loops, self-healing false positives:
  - _TODO_

## 5. Measurable Impact
- Concrete before/after numbers (script generation reuse rate, zero AI cost on repeat runs, authoring time saved):
  - _TODO_

---

## Mandatory Interviewer Questions to Pre-Answer
1. **Tool Search:** How does tool search select reliably from a large API surface?
2. **Orchestration & Temporal:** How does the orchestrator decide routing across agents, handle non-deterministic LLM failures, and cap retry/token loops inside Temporal workflows?

## 6. Gaps to Tighten
<!-- Antigravity appends weak answers after Saturday Staff-level grilling -->
