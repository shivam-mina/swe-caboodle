# Java DSA Tracker (75 Core Problems)

**Cadence (Starting Jan 18, 2027):** Mon / Wed / Thu evenings (25–30 min).  
**Status Flow:** `Todo` → `Attempted` → `Recode Due` (+2 days) → `Mastered`

## 1. Arrays & Hashing (9)
| # | Problem | Difficulty | Status | Recode-B Date | Notes |
| :---: | :--- | :---: | :---: | :---: | :--- |
| 1 | Contains Duplicate | Easy | Attempted | — | Completed 2026-07-26 (synced from Google Sheet) |
| 2 | Valid Anagram | Easy | Attempted | — | Completed 2026-07-26 (synced from Google Sheet) |
| 3 | Two Sum | Easy | Attempted | — | Completed 2026-07-26 (synced from Google Sheet) |
| 4 | Group Anagrams | Medium | Recode Due | 2026-12-22 | Session A accepted (`O(N*K log K)`); practice `computeIfAbsent` + `map.values()` from memory |
| 5 | Top K Frequent Elements | Medium | Todo | — | |
| 6 | Encode and Decode Strings | Medium | Todo | — | |
| 7 | Product of Array Except Self | Medium | Todo | — | 2027-01-02: deduced zero cases + left/right split (recursive TLE); walked through prefix/suffix loops + O(1) extra-space idea — code & submit next session |
| 8 | Valid Sudoku | Medium | Todo | — | |
| 9 | Longest Consecutive Sequence | Medium | Todo | — | |

## 2. Two Pointers & Sliding Window (9)
| # | Problem | Difficulty | Status | Recode-B Date | Notes |
| :---: | :--- | :---: | :---: | :---: | :--- |
| 10 | Valid Palindrome | Easy | Todo | — | |
| 11 | Two Sum II | Medium | Todo | — | |
| 12 | 3Sum | Medium | Todo | — | |
| 13 | Container With Most Water | Medium | Todo | — | |
| 14 | Best Time to Buy and Sell Stock | Easy | Todo | — | |
| 15 | Longest Substring Without Repeating Characters | Medium | Recode Due | 2026-12-22 | Session A accepted (`O(N)`); clean up `i <= j` / single-loop `j` in Recode-B |
| 16 | 1004. Max Consecutive Ones III | Medium | Todo | — | Sliding window zero-count <= k (PayPay Feb 2026) |
| 17 | Permutation in String | Medium | Todo | — | |
| 18 | Minimum Window Substring | Hard | Todo | — | |

## 3. Stack & Binary Search (10)
| # | Problem | Difficulty | Status | Recode-B Date | Notes |
| :---: | :--- | :---: | :---: | :---: | :--- |
| 19 | Valid Parentheses | Easy | Recode Due | 2026-12-23 | Session A accepted (`O(N)`); syntax notes logged (`peek`, `push`, `->`), think corner cases first |
| 20 | Min Stack | Medium | Todo | — | |
| 21 | Evaluate Reverse Polish Notation | Medium | Todo | — | |
| 22 | Daily Temperatures | Medium | Todo | — | Monotonic stack |
| 23 | Car Fleet | Medium | Todo | — | |
| 24 | Binary Search | Easy | Todo | — | |
| 25 | Search a 2D Matrix | Medium | Todo | — | |
| 26 | Koko Eating Bananas | Medium | Todo | — | |
| 27 | Find Minimum in Rotated Sorted Array | Medium | Todo | — | |
| 28 | Search in Rotated Sorted Array | Medium | Todo | — | |

## 4. Linked List (8)
| # | Problem | Difficulty | Status | Recode-B Date | Notes |
| :---: | :--- | :---: | :---: | :---: | :--- |
| 29 | Reverse Linked List | Easy | Todo | — | |
| 30 | Merge Two Sorted Lists | Easy | Todo | — | |
| 31 | Linked List Cycle | Easy | Todo | — | |
| 32 | Reorder List | Medium | Todo | — | |
| 33 | Remove Nth Node From End of List | Medium | Attempted | 2027-01-04 | Solo accepted (`O(N)` 2-pass / `O(1)`); Recode-B: `temp = head` (no copy), null guard, dummy node (collapse 3 branches), and 1-pass `fast`/`slow` follow-up |
| 34 | Copy List with Random Pointer | Medium | Todo | — | |
| 35 | Add Two Numbers | Medium | Todo | — | |
| 36 | LRU Cache | Medium | Todo | — | High-frequency backend classic |

## 5. Trees & Tries (14)
| # | Problem | Difficulty | Status | Recode-B Date | Notes |
| :---: | :--- | :---: | :---: | :---: | :--- |
| 37 | Invert Binary Tree | Easy | Todo | — | |
| 38 | Maximum Depth of Binary Tree | Easy | Todo | — | |
| 39 | Diameter of Binary Tree | Easy | Todo | — | |
| 40 | Balanced Binary Tree | Easy | Todo | — | |
| 41 | Same Tree | Easy | Todo | — | |
| 42 | 124. Binary Tree Maximum Path Sum | Hard | Todo | — | Solve downward-only first, then any-direction DFS (PayPay Feb 2026) |
| 43 | Lowest Common Ancestor of a BST | Medium | Todo | — | |
| 44 | Binary Tree Level Order Traversal | Medium | Todo | — | |
| 45 | Binary Tree Right Side View | Medium | Todo | — | |
| 46 | Validate Binary Search Tree | Medium | Recode Due | 2027-01-04 | Previously solved (May 16), checked solution (2027-01-02); `long` bounds handle `Integer.MIN/MAX_VALUE` — Recode-B cold + mention inorder follow-up |
| 47 | Kth Smallest Element in a BST | Medium | Todo | — | |
| 48 | Construct Binary Tree from Preorder & Inorder | Medium | Todo | — | |
| 49 | Implement Trie (Prefix Tree) | Medium | Todo | — | |
| 50 | Design Add and Search Words Data Structure | Medium | Todo | — | |

## 6. Heaps / Priority Queue (6)
| # | Problem | Difficulty | Status | Recode-B Date | Notes |
| :---: | :--- | :---: | :---: | :---: | :--- |
| 51 | Kth Largest Element in a Stream | Easy | Todo | — | |
| 52 | Last Stone Weight | Easy | Todo | — | |
| 53 | K Closest Points to Origin | Medium | Attempted | 2026-12-29 | Max-heap size `k` (`O(N log K)` / `O(K)`); Recode-B: `Integer.compare`, squared dist, `private static class` |
| 54 | Kth Largest Element in an Array | Medium | Todo | — | |
| 55 | Task Scheduler | Medium | Todo | — | |
| 56 | Find Median from Data Stream | Hard | Todo | — | |

## 7. Graphs (11)
| # | Problem | Difficulty | Status | Recode-B Date | Notes |
| :---: | :--- | :---: | :---: | :---: | :--- |
| 57 | Number of Islands | Medium | Attempted | 2026-12-23 | 4-dir DFS; use `'#'` instead of `0` (`'\0'`) and merge helper |
| 58 | Max Area of Island | Medium | Todo | — | |
| 59 | Clone Graph | Medium | Todo | — | |
| 60 | Pacific Atlantic Water Flow | Medium | Todo | — | |
| 61 | Surrounded Regions | Medium | Todo | — | |
| 62 | Rotting Oranges | Medium | Todo | — | |
| 63 | Course Schedule | Medium | Todo | — | Topological sort |
| 64 | Course Schedule II | Medium | Todo | — | |
| 65 | Redundant Connection | Medium | Todo | — | Union-Find |
| 66 | Network Delay Time | Medium | Todo | — | Dijkstra |
| 67 | Cheapest Flights Within K Stops | Medium | Todo | — | |

## 8. Intervals, Greedy & Core DP (8)
| # | Problem | Difficulty | Status | Recode-B Date | Notes |
| :---: | :--- | :---: | :---: | :---: | :--- |
| 68 | Insert Interval | Medium | Todo | — | |
| 69 | Merge Intervals | Medium | Recode Due | 2027-01-04 | Session A time-boxed (2027-01-02, ~67 min); got sort+sweep logic in 6 min, slowed by syntax (`Comparator` int, `new int[2]`, `toArray`) & nested `i++` loop — Recode-B cold with single-loop `curr` pattern |
| 70 | Non-overlapping Intervals | Medium | Todo | — | |
| 71 | Jump Game | Medium | Attempted | 2026-12-29 | Backward greedy `goal = i` (not `goal--`); simplify loop to `i >= 0` + `return goal == 0` |
| 72 | Climbing Stairs | Easy | Todo | — | |
| 73 | 2672. Number of Adjacent Elements With the Same Color | Medium | Todo | — | O(1) incremental neighbor delta update per query (PayPay Japan) |
| 74 | Coin Change | Medium | Todo | — | |
| 75 | Word Break | Medium | Todo | — | |

## 9. Verified Tokyo Non-LC Coding & LLD Formats (March Weekends)
| Format | Source Company | Exact Drill to Run in Java + JUnit | Status |
| :--- | :--- | :--- | :---: |
| **Complex Business-Rules OOP (3 Sub-Questions)** | Money Forward (2026) | Build an invoice/billing or discount rule engine with messy edge cases, then extend it across 3 progressive requirements without breaking tests | Todo |
| **Library LLD + Monitoring Metrics** | PayPay (Sep 2026) | Design a weighted random-generator library with clean interfaces, thread safety, and define the exact Prometheus metrics/alerts you'd ship with it | Todo |
| **CLI Large-Data Aggregator + Memory Bound** | Woven by Toyota (2025–26) | Parse and group a streaming log/event dataset in O(n) with null/malformed guards, then cap memory with a bounded ring buffer / time window | Todo |
| **200-Line Buggy Java Code Review** | Indeed / Mercari | Have Antigravity generate a 200-line Spring/Java service with 6–8 hidden concurrency, SQL, null, and HTTP bugs; review it in 30 min | Todo |
| **Proof-of-Correctness Rule (Every Live DSA)** | PayPay (Sep 2026) | After coding any Medium/Hard, spend 3 min explaining *why* the invariant holds (prepare for 15-min pushback) | Todo |
