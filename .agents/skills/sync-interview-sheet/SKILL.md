---
name: sync-interview-sheet
description: Sync local Career OS 2027 Git tracking files (swe-prep/, japanese/, weekly-reviews/) to the "Interview prep" Google Sheet using the gsheets CLI. Use whenever the user asks to sync, update, or reconcile the Excel/Google Sheet with local Git progress (typically during Sunday weekly review or on demand).
---

# Sync Interview Prep Google Sheet

Sync summary progress from this repository (the daily source of truth in Git) to the **Interview prep** Google Sheet without breaking formulas, formatting, or mismatched row numbering.

## Target Spreadsheet
- **Title:** `Interview prep`
- **Spreadsheet ID:** `1U4z1PCtnKcQplN-BOAGrZt63tcbhgbfXR0PucFcT0e8`
- **URL:** `https://docs.google.com/spreadsheets/d/1U4z1PCtnKcQplN-BOAGrZt63tcbhgbfXR0PucFcT0e8/edit`
- **Account:** Check via `gsheets` CLI (follow the `gsheets` skill for auth/permission grants if prompted).

## Hard Safety Rules
1. **Never overwrite `Dashboard`:** Every KPI row on `Dashboard` is formula-driven (`COUNTIF` / `COUNTIFS` / `INDEX/MATCH`). Updating the source tabs updates `Dashboard` automatically.
2. **Never match `DSA_75` by the `#` column:** Sheet row numbers differ from `swe-prep/dsa-tracker.md` (e.g., `Valid Parentheses` is `#18` in the Sheet vs. `#19` in Git; `Number of Islands` is `#61` in the Sheet vs. `#57` in Git). **Always match by exact problem title or LeetCode number.**
3. **Never silently overwrite swapped/missing rows:** If a problem in Git is not present in `DSA_75` (for example, Tokyo patch swaps like `LC 1004`, `LC 124`, `LC 2672`), flag it in the diff report and ask before modifying the Sheet's problem list.
4. **Never run destructive commands** (`clear`, `delete-rows`, `delete-cols`, `delete-sheet`, `delete`). Write only narrow cell ranges or targeted `gsheets mutate batch` ops (`data`, never `values`).
5. **Preview diff before mutating** unless the user explicitly says "apply directly" or "no preview."

## Source-of-Truth Mapping (Git → Google Sheet)

| Local Repo File | Sheet Tab | Range & Columns | Status Mapping & Rules |
| :--- | :--- | :--- | :--- |
| [dsa-tracker.md](file:///Users/shivammina/Desktop/alexios/swe-prep/dsa-tracker.md) + `swe-prep/java-solutions/src/main/java/dsa/*.java` | `DSA_75` | `A2:J76` — `A:#` · `B:Pattern` · `C:Week` · `D:Problem` · `E:Difficulty` · `F:Status` · `G:Session A Date` · `H:Recode B Date` · `I:Big-O` · `J:Core Logic` | Git `Todo` → `Not Started` · Git `Attempted` / `Recode Due` → `Completed` *(counted by Dashboard formula)* · Git `Mastered` → `Mastered`. Fill `G` from the `.java` header comment date (if present), `H` from `Recode-B Date`, and `I` from the `.java` `Time: ... \| Space: ...` comment. Do **not** overwrite existing `Completed`/`Mastered` rows with `Not Started`, and preserve `J:Core Logic` unless explicitly asked. |
| [hld-and-core-skills.md](file:///Users/shivammina/Desktop/alexios/swe-prep/hld-and-core-skills.md) + `swe-prep/architecture/*.md` | `HLD_Architecture` | Sec A (4 Rakuten 1-Pagers): `A6:G9` (Status in `F`) · Sec B (6 Classic HLDs): `A13:G18` (Status in `F`) · Sec C (AI Infra Qs): `A22:D25` (Status in `C`) | Unchecked `[ ]` → `Not Started` · Partial / draft in progress → `In Progress` · Checked `[x]` → `Done` *(counted by Dashboard formula)*. Only update status (`F` or `C`) and leave prompt text untouched. |
| [hld-and-core-skills.md](file:///Users/shivammina/Desktop/alexios/swe-prep/hld-and-core-skills.md) (Part C) | `Skills` | `A9:E65` — `A:Category` · `B:Topic` · `C:Priority Tier` · `D:Status` · `E:Notes` | Match by normalized topic text in column `B`. Checked `[x]` → `Done` *(Dashboard counts `C="Core"` and `D="Done"`)* · In progress → `In Progress` · Unchecked → `Not Started`. Never touch column `C` (`Priority Tier`). |
| [n3-log.md](file:///Users/shivammina/Desktop/alexios/japanese/n3-log.md) | `Japanese_N3` | Stages: `A6:E9` (Status in `E`) · Weekly Log: `A13:H40` (`Week \| Stage \| SRS Days (/7) \| New Cards/Day \| Bunpro Grammar Pts \| Teppei Episodes \| Sun Reading 45m (Y/N) \| Notes / Friction`) | Update matching `YYYY-WXX` row only when local log has non-empty metrics. |
| [applications.md](file:///Users/shivammina/Desktop/alexios/swe-prep/applications.md) | `Applications` | `A5:H20` — `A:Company` · `B:Role Focus` · `C:Priority Tier` · `D:Channel` · `E:Target Comp` · `F:Applied Date` · `G:Stage` · `H:Next Action / Notes` | Match by `Company`. Valid `Stage` values counted by Dashboard: `Target`, `Applied`, `OA / Screen`, `Technical`, `Onsite`, `Offer`. |
| `weekly-reviews/YYYY-WXX.md` | `Weekly_Reviews` | `A5:J20` — `A:Week` · `B:Sunday Date` · `C:Moneytree Checked (Y/N)` · `D:Auto-Save ¥55k-64k Done?` · `E:DSA Mastered (This Wk)` · `F:Arch / HLD Progress` · `G:JP SRS Days (/7)` · `H:Sun JP Reading (Y/N)` · `I:Health Floor Met?` · `J:Energy Avg` | Match by `Week` (`YYYY-WXX`). Only write fields explicitly recorded in the review file; never invent finance/health numbers. |

## Step-by-Step Workflow

### 1. Read Local State
Read the relevant repo files (in parallel):
- `swe-prep/dsa-tracker.md`
- Headers of `swe-prep/java-solutions/src/main/java/dsa/*.java` (for accepted date + Big-O)
- `swe-prep/hld-and-core-skills.md`
- `japanese/n3-log.md`
- `swe-prep/applications.md`
- Latest file in `weekly-reviews/`

### 2. Read Current Sheet State
Read only the needed tabs with `gsheets readonly read`:
```bash
gsheets readonly read 1U4z1PCtnKcQplN-BOAGrZt63tcbhgbfXR0PucFcT0e8 'DSA_75!A1:J76'
gsheets readonly read 1U4z1PCtnKcQplN-BOAGrZt63tcbhgbfXR0PucFcT0e8 'HLD_Architecture!A1:G26'
gsheets readonly read 1U4z1PCtnKcQplN-BOAGrZt63tcbhgbfXR0PucFcT0e8 'Skills!A8:E65'
gsheets readonly read 1U4z1PCtnKcQplN-BOAGrZt63tcbhgbfXR0PucFcT0e8 'Japanese_N3!A5:H25'
gsheets readonly read 1U4z1PCtnKcQplN-BOAGrZt63tcbhgbfXR0PucFcT0e8 'Applications!A4:H20'
gsheets readonly read 1U4z1PCtnKcQplN-BOAGrZt63tcbhgbfXR0PucFcT0e8 'Weekly_Reviews!A4:J20'
```

*(Skip tabs the user didn't ask to sync if they specify a single tab like "sync only DSA_75".)*

### 3. Build & Show Diff Preview
Compute only cells whose values actually differ from the Sheet. Display a concise markdown table:

| Tab | Row / Range | Item | Current (Sheet) | Proposed (Git) |
| :--- | :--- | :--- | :--- | :--- |

Also list:
- **Skipped / Already in Sync:** count of matching rows.
- **Unmatched / Ambiguous Items:** any problem or skill present in Git that didn't cleanly match a Sheet row (e.g., swapped Tokyo problems).
- **Protected Sheet Rows:** any Sheet `Completed`/`Mastered`/`Done` rows that are still `Todo` in Git (never downgrade silently — ask the user which side is authoritative!).

Wait for confirmation before running Step 4 unless the user already requested immediate execution.

### 4. Apply Targeted Writes
Write a temporary batch JSON file under `/tmp/sync-interview-sheet.json` using **only** `write` ops with narrow cell ranges and the `data` key (never `values`):

```json
[
  {"op": "write", "range": "DSA_75!F5:I5", "data": [["Completed", "2026-12-20", "2026-12-22", "Time: O(N*K log K) | Space: O(N*K)"]]}
]
```

Run:
```bash
gsheets mutate batch 1U4z1PCtnKcQplN-BOAGrZt63tcbhgbfXR0PucFcT0e8 -f /tmp/sync-interview-sheet.json
```

*(If `gsheets mutate` fails with a security policy message naming `gsheets.write(...)`, follow the `gsheets` skill's `ask_custom_permission` flow once, then retry.)*

### 5. Verify Dashboard & Report
Re-read `Dashboard!B5:F13`:
```bash
gsheets readonly read 1U4z1PCtnKcQplN-BOAGrZt63tcbhgbfXR0PucFcT0e8 'Dashboard!B5:F13'
```
Confirm zero formula errors (`#REF!`, `#VALUE!`, `#NAME?`, `#N/A`), report the updated KPI counts briefly, and delete `/tmp/sync-interview-sheet.json`.
