# Java Syntax & Idiom Cheat Sheet (From Live Practice)

Skim this for 60 seconds before each Mon/Wed/Thu DSA session.

> **Java reference sheets:** [Collections Guide](./java-collections-guide.md) · [Core & OOP Concepts](./java-oop-concepts.md) · [Spring Boot Notes](./java-spring-boot-notes.md)

| Gotcha | What I Wrote | Correct Java |
| :--- | :--- | :--- |
| **Generics with primitives** | `HashSet<char>` | `Set<Character>` / `List<Integer>` (always use wrapper types) |
| **Set vs. Map lookup** | `set.containsKey(x)` | `Set`: `.contains(x)` / `.remove(x)` · `Map`: `.containsKey(k)` / `.get(k)` |
| **Map list append** | `if (!map.containsKey(k)) ...` | `map.computeIfAbsent(k, key -> new ArrayList<>()).add(val);` |
| **Map values to List** | `map.forEach((k, v) -> ans.add(v))` | `return new ArrayList<>(map.values());` |
| **Math functions** | `max(a, b)` | `Math.max(a, b)` / `Math.min(a, b)` |
| **String vs. Array length** | `s.length` | `s.length()` / `s.isEmpty()` · Array: `arr.length` |
| **Switch fall-through** | `case '(' : x++;` | `case '(' -> x++;` (arrow syntax never falls through) |
| **Stack peek method** | `stack.top()` | `stack.peek()` on `ArrayDeque` |
| **Stack vs. Queue insert** | `stack.add(x)` | `stack.push(x)` (top of stack; `add()` appends to back) |
| **Empty check & diamond** | `stack.size() > 0 ? false : true` / `new ArrayDeque()` | `return stack.isEmpty();` / `new ArrayDeque<>()` |
| **2D grid dimensions** | Unsure of rows/cols syntax | `rows = grid.length; cols = grid[0].length;` (guard empty first) |
| **PriorityQueue size cap** | `new PriorityQueue<>(k, comp)` assuming max size `k` | `k` is only initial capacity; enforce cap manually with `poll()` when `size() > k` |
| **Comparator subtraction & sqrt** | `(a, b) -> b - a` / `int d = Math.sqrt(...)` | Use `Integer.compare(b, a)` (no overflow); compare squared `x*x + y*y` directly |
| **Heap add & type mismatch** | `maxHeap.add(dist, points[i])` / `int[][] point` | `maxHeap.add(new DistObj(dist, points[i]))` with 1D `int[] point` |
| **Comparator return type (C++ → Java)** | `return b[0] > a[0];` (`boolean`) | Must return `int` (`<0`, `0`, `>0`): `return Integer.compare(a[0], b[0]);` |
| **Array size brackets** | `new int[](2)` | `new int[2]` (square brackets, no parens) |
| **`List<int[]>` vs `List<List<Integer>>`** | `List<List<Integer>> ans` + `ans.add(temp)` | Match element type: `List<int[]> ans = new ArrayList<>();` |
| **List of `int[]` → `int[][]`** | `ans.toArrays()` | `ans.toArray(new int[0][])` (type token; plain `toArray()` returns `Object[]`) |
| **LinkedList traversal pointer** | `new ListNode(head.val, head.next)` | `ListNode temp = head;` (pointer only; no alloc, no NPE on `head == null`) |

## Graph Templates (C++ → Java)

- **Unweighted `0..n-1`** *(C++ `vector<vector<int>>`)*:
  ```java
  List<List<Integer>> adj = new ArrayList<>(n);
  for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
  adj.get(u).add(v); // add reverse for undirected
  ```
- **Weighted `0..n-1`** *(C++ `vector<vector<pair<int,int>>>`)*:
  ```java
  List<List<int[]>> adj = new ArrayList<>(n);
  for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
  adj.get(u).add(new int[]{v, weight});
  ```
- **Arbitrary / String / Sparse nodes** *(C++ `unordered_map<K, vector<V>>`)*:
  ```java
  Map<String, List<String>> adj = new HashMap<>();
  adj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
  // Iterate safely: adj.getOrDefault(node, Collections.emptyList())
  ```
- **2D Grid:** Skip graph construction—use `DIRS` directly on `grid[r][c]`.
- **Dense graph (`E ≈ V²`):** Use `boolean[][]` or `int[][]`.
