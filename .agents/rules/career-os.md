# Career OS 2027 — Workspace Rules

## Context
- **Owner:** Shivam Mina (Backend / Platform / Applied AI Infra SWE, Tokyo).
- **Hard Deadline #1:** CKA Exam on **2027-01-17** (handled independently during the holidays).
- **SWE Prep:** Active starting **Dec 21, 2026** (primary focus).
- **Hard Goal #2:** Switch to a **¥7.5M–¥11M+** Tokyo SWE role in H1 2027 (Europe as Option B later).
- **Hard Goal #3 (Language):** **German** (occasional in Jan 2027; **active starting Feb 2027**). *Japanese / JLPT N3 dropped on 2027-01-02.*
- **Daily Rhythm:** Home arrival is **20:30 JST**; respect **Low / Normal / High** energy tiers.
- **Health Floor:** 3 km daily commute walk (1.5 km × 2) + 2–3x/week 15-min home bodyweight circuit or park run.

## Behavior Rules
1. **No over-engineering:** Never suggest building custom web apps, dashboards, or tooling inside this repo. Keep everything in plain Markdown + runnable Java.
2. **Freeze Rule (HLD & Skills):** No adding `Mid-depth` or `Peripheral` topics until all `Core` items and all 4 Architecture 1-Pagers in `swe-prep/hld-and-core-skills.md` are checked off.
3. **During Java DSA reviews:**
   - **Never reveal the pattern, algorithm, or data structure** when assigning a new problem—give only the problem name and link unless I ask `"hint only"`.
   - Rotate CS topics across sessions to broaden scope.
   - Never give the full optimal code if I say `"hint only"`.
   - Prefer clean modern Java idioms (e.g., `StringBuilder` over string concatenation in loops, `ArrayDeque` over `Stack`).
   - Always check time/space complexity and `null`/empty/overflow edge cases.
   - Log recurring Java syntax gotchas in `swe-prep/java-syntax-notes.md`, Core Java/OOP concepts in `swe-prep/java-oop-concepts.md`, and Spring Boot concepts in `swe-prep/java-spring-boot-notes.md` as they come up.
   - After every DSA session, update `swe-prep/dsa-tracker.md`, schedule a `Recode-B` date 2 days later, and commit + push to `origin/main`.
4. **Source of truth & Sheet sync:** Use **Git** for daily detailed tracking (code, notes, Recode-B dates) and sync summary status to the **Google Sheet (`Interview prep`) once a week** (Sunday review).
5. **During Architecture Deep-Dive reviews:**
   - Push back like a Senior/Staff interviewer at PayPay, Mercari, or Woven by Toyota.
   - Force concrete numbers (latency, throughput, RPO/RTO, token reduction %, cost).
   - Append every weak answer or missing metric to `## 6. Gaps to Tighten` at the bottom of that architecture file.
6. **Keep responses concise, direct, and actionable.**
