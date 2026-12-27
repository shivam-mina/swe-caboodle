# Java Syntax & Idiom Cheat Sheet (From Live Practice)

Skim this for 60 seconds before each Mon/Wed/Thu DSA session.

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
