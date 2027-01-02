# Java Collections & Syntax — One-Page LeetCode Guide

> The 20% of Java you use in 95% of coding interviews. No obscure APIs—just daily syntax, exact method names, and C++ equivalents.
>
> **Companion log:** [java-syntax-notes.md](./java-syntax-notes.md) (your personal mistakes from live sessions)

---

## 0. Fast C++ → Java Map

| C++ | Java | Watch Out |
| :--- | :--- | :--- |
| `vector<int>` | `List<Integer> list = new ArrayList<>();` | No primitive generics (`Integer`, not `int`) |
| `unordered_map<K,V>` | `Map<K, V> map = new HashMap<>();` | Use `.get()`, `.put()`, `.containsKey()` |
| `unordered_set<T>` | `Set<T> set = new HashSet<>();` | Use `.contains()`, NOT `.containsKey()` |
| `map<K,V>` / `set<T>` | `TreeMap<K, V>` / `TreeSet<T>` | `O(log n)` ordered BST |
| `stack<T>` | `Deque<T> st = new ArrayDeque<>();` | Use `push`/`pop`/`peek` (skip legacy `Stack`) |
| `queue<T>` | `Deque<T> q = new ArrayDeque<>();` | Use `offer`/`poll`/`peek` |
| `priority_queue<int>` (max!) | `PriorityQueue<Integer>` (MIN by default!) | Reverse comparator for max-heap |
| `pair<int,int>` | `int[]{a, b}` or `record Pair(int a, int b) {}` | No built-in `Pair` in standard JDK |
| `string` (mutable) | `String` (immutable) + `StringBuilder` | Always use `StringBuilder` in loops |
| `s == t` | `s.equals(t)` | `==` compares references on objects & `Integer` > 127 |
| `INT_MAX` / `INT_MIN` | `Integer.MAX_VALUE` / `Integer.MIN_VALUE` | Use `long` (`0L`) for large sums |

---

## 1. `List` (`ArrayList`)

```java
List<Integer> list = new ArrayList<>();
List<Integer> copy = new ArrayList<>(list);          // shallow copy (use for backtracking!)
List<Integer> fixed = List.of(1, 2, 3);              // IMMUTABLE — cannot add/set/remove!
List<Integer> mutable = new ArrayList<>(List.of(1, 2, 3));

list.add(x);                  // append O(1) amortized
list.add(idx, x);             // insert at index O(n)
int val = list.get(idx);      // read O(1)
list.set(idx, newVal);        // overwrite O(1)
list.remove(list.size() - 1); // pop last O(1) (no pop() on List)
list.remove(idx);             // remove by INDEX O(n)
list.remove(Integer.valueOf(x)); // remove by VALUE O(n) — gotcha on List<Integer>!
list.size();                  // length
list.isEmpty();               // preferred over size() == 0
list.contains(x);             // linear scan O(n)

// Sorting & reversing
Collections.sort(list);                           // ascending
Collections.sort(list, Collections.reverseOrder()); // descending
list.sort((a, b) -> Integer.compare(a, b));       // custom
Collections.reverse(list);
Collections.swap(list, i, j);

// Backtracking snapshot
ans.add(new ArrayList<>(path));
```

---

## 2. `Map` (`HashMap`, `LinkedHashMap`)

```java
Map<String, Integer> map = new HashMap<>();          // O(1) avg, unordered
Map<String, Integer> ord = new LinkedHashMap<>();    // preserves insertion order

map.put(k, v);                     // insert / overwrite
int v = map.get(k);                // returns null if missing (NPE on unbox!)
int v = map.getOrDefault(k, 0);    // safe default
map.containsKey(k);                // O(1)
map.remove(k);                     // removes & returns value (or null)
map.size();
map.isEmpty();

// 1) Frequency counter (pick one)
freq.put(x, freq.getOrDefault(x, 0) + 1);
freq.merge(x, 1, Integer::sum);

// 2) Grouping: Map<K, List<V>>
groups.computeIfAbsent(key, k -> new ArrayList<>()).add(val);

// 3) Iterating
for (Map.Entry<String, Integer> e : map.entrySet()) {
    String k = e.getKey();
    int val = e.getValue();
}
for (String k : map.keySet()) { ... }
for (int val : map.values()) { ... }

// 4) Values to List (e.g., Group Anagrams)
return new ArrayList<>(groups.values());
```

---

## 3. `Set` (`HashSet`, `LinkedHashSet`)

```java
Set<Integer> set = new HashSet<>();                  // O(1) avg
Set<Integer> ord = new LinkedHashSet<>();            // insertion order
Set<Integer> fixed = Set.of(1, 2, 3);                // IMMUTABLE

set.add(x);        // returns true if x was NOT already present (great for dup check!)
set.remove(x);     // returns true if removed
set.contains(x);   // O(1) — NOT containsKey()!
set.size();
set.isEmpty();
set.clear();
```

---

## 4. Stack & Queue (`ArrayDeque`)

> **Always use `ArrayDeque`**, not `Stack` or `LinkedList`. Note: `ArrayDeque` throws `NullPointerException` if you try to insert `null`.

```java
// LIFO Stack (think: vertical stack — operate on TOP)
Deque<Character> stack = new ArrayDeque<>();
stack.push(x);       // add to TOP (do NOT use add() — add() goes to back!)
stack.pop();         // remove & return TOP (throws if empty)
stack.peek();        // view TOP without removing (returns null if empty)
stack.isEmpty();
stack.size();

// FIFO Queue (BFS — add at BACK, remove from FRONT)
Deque<int[]> queue = new ArrayDeque<>();
queue.offer(item);   // add to BACK
queue.poll();        // remove & return FRONT (returns null if empty)
queue.peek();        // view FRONT without removing (returns null if empty)
queue.isEmpty();
queue.size();

// Both-ends Deque (Monotonic queue / Sliding Window Max)
dq.offerFirst(x);  dq.offerLast(x);
dq.pollFirst();    dq.pollLast();
dq.peekFirst();    dq.peekLast();
```

---

## 5. Heaps (`PriorityQueue`)

> **Java `PriorityQueue` is a MIN-heap by default** (smallest element comes out first).
> The `k` in `new PriorityQueue<>(k, comp)` is only **initial capacity**, NOT a max size cap—you must `poll()` manually when `pq.size() > k`.

```java
// Min-Heap (default)
PriorityQueue<Integer> minHeap = new PriorityQueue<>();

// Max-Heap (safe — never overflows!)
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
// or: new PriorityQueue<>((a, b) -> Integer.compare(b, a));

// Heap of pairs int[]{dist, node} — min by dist
PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
pq.offer(new int[]{0, start});

// Heap of pairs int[]{dist, node} — max by dist (e.g., K Closest)
PriorityQueue<int[]> maxDist = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

// Custom tie-break: freq ascending, then word descending
PriorityQueue<String> custom = new PriorityQueue<>((a, b) -> {
    int cmp = Integer.compare(freq.get(a), freq.get(b));
    return cmp != 0 ? cmp : b.compareTo(a);
});

// Core methods
pq.offer(x);     // insert O(log n)
pq.poll();       // remove & return top O(log n) — null if empty
pq.peek();       // view top O(1) — null if empty
pq.size();
pq.isEmpty();

// Fixed-size Top-K template (keep K largest → use MIN-heap!)
for (int x : nums) {
    minHeap.offer(x);
    if (minHeap.size() > k) {
        minHeap.poll();
    }
}
```

**Comparator rule:** Use `Integer.compare(a, b)` / `Long.compare(a, b)` — never `a - b` (overflows on `Integer.MIN_VALUE`).

---

## 6. Ordered Map & Set (`TreeMap` / `TreeSet`) — `O(log n)`

Use when you need sorted order, range queries, or nearest smaller/larger key.

```java
TreeMap<Integer, Integer> tm = new TreeMap<>();
tm.put(k, v);  tm.get(k);  tm.remove(k);
tm.firstKey();         // smallest key
tm.lastKey();          // largest key
tm.floorKey(x);        // greatest key <= x (or null)
tm.ceilingKey(x);      // smallest key >= x (or null)
tm.lowerKey(x);        // greatest key < x  (or null)
tm.higherKey(x);       // smallest key > x  (or null)

TreeSet<Integer> ts = new TreeSet<>();
ts.add(x);  ts.remove(x);  ts.contains(x);
ts.first();    ts.last();
ts.floor(x);   ts.ceiling(x);   // <= x , >= x
ts.lower(x);   ts.higher(x);    // <  x , >  x
```

---

## 7. Arrays, Strings & `StringBuilder`

### Arrays
```java
int[] a = new int[n];                        // zero-filled
int[] b = new int[]{1, 2, 3};
int rows = grid.length, cols = grid[0].length; // guard grid.length == 0 first!

Arrays.fill(dp, -1);                         // 1D fill (for 2D, loop over rows)
Arrays.sort(a);                              // ascending
Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0])); // 2D sort
int[] slice = Arrays.copyOfRange(a, l, r);   // [l, r) half-open
Arrays.equals(a, b);                         // compare contents, NOT ==
Arrays.binarySearch(a, target);              // index if found, else -(insertionPoint) - 1

// Sort primitives descending: box to Integer[] OR sort ascending & reverse
Integer[] boxed = Arrays.stream(a).boxed().toArray(Integer[]::new);
Arrays.sort(boxed, Collections.reverseOrder());
```

### `String` & `StringBuilder`
```java
int len = s.length();          // () on String, NO () on array!
s.isEmpty();
char c = s.charAt(i);
char[] ch = s.toCharArray();
String sorted = new String(ch);
String sub = s.substring(l, r); // [l, r) half-open
s.equals(t);                    // content equality (NEVER ==)
s.compareTo(t);                 // lexicographical
String[] parts = s.trim().split("\\s+");
String joined = String.join(",", list);

// Character helpers
Character.isLetterOrDigit(c);
Character.isDigit(c);
Character.isLetter(c);
Character.toLowerCase(c);
int idx = c - 'a';              // 0..25 frequency array index

// Mutable string builder (ALWAYS use in loops)
StringBuilder sb = new StringBuilder();
sb.append('a').append("bc");
sb.deleteCharAt(sb.length() - 1);
sb.reverse();
String out = sb.toString();
```

---

## 8. Graphs & 2D Grids

### Graph Construction Templates
```java
// 1) Unweighted, nodes 0..n-1 (edges = int[][])
List<List<Integer>> adj = new ArrayList<>(n);
for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
for (int[] e : edges) {
    adj.get(e[0]).add(e[1]);
    adj.get(e[1]).add(e[0]); // omit for directed
}

// 2) Weighted, nodes 0..n-1 (edges = [u, v, w])
List<List<int[]>> wAdj = new ArrayList<>(n);
for (int i = 0; i < n; i++) wAdj.add(new ArrayList<>());
for (int[] e : edges) {
    wAdj.get(e[0]).add(new int[]{e[1], e[2]});
}
// Iterate: for (int[] nb : wAdj.get(u)) { int v = nb[0], w = nb[1]; }

// 3) Arbitrary / String / Sparse nodes
Map<String, List<String>> sAdj = new HashMap<>();
sAdj.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
// Iterate safely: for (String nb : sAdj.getOrDefault(node, Collections.emptyList())) { ... }

// 4) Dense graph (E ≈ V²)
boolean[][] matrix = new boolean[n][n]; // or int[][] for weights
```

### 2D Grid Directions
```java
// 4-directional (up, down, left, right)
private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
// 8-directional: add {1, 1}, {1, -1}, {-1, 1}, {-1, -1}

for (int[] d : DIRS) {
    int nr = r + d[0], nc = c + d[1];
    if (nr < 0 || nc < 0 || nr >= rows || nc >= cols) continue;
    // visit grid[nr][nc]
}
```

### Common Boilerplate (Topological / Visited)
```java
int[] indegree = new int[n];
boolean[] visited = new boolean[n];
int[] dist = new int[n];
Arrays.fill(dist, Integer.MAX_VALUE);
```

---

## 9. Conversions & Math Shortcuts

```java
// List<Integer> -> int[]
int[] arr = list.stream().mapToInt(Integer::intValue).toArray();

// List<int[]> -> int[][]
int[][] res = list.toArray(new int[0][]);

// List<String> -> String[]
String[] strs = list.toArray(new String[0]);

// String <-> int
int num = Integer.parseInt("42");
String s = String.valueOf(42);

// Math (remember the Math. prefix!)
Math.max(a, b);  Math.min(a, b);  Math.abs(a);
long ceilDiv = (a + b - 1) / b;   // positive integers only (use long to avoid overflow)
int mid = lo + (hi - lo) / 2;     // overflow-safe binary search mid
```

---

## 10. Big-O Quick Reference

| Structure | Lookup / Get | Insert | Remove | Ordered? |
| :--- | :---: | :---: | :---: | :---: |
| `ArrayList` | `O(1)` by idx | `O(1)` end / `O(n)` mid | `O(1)` end / `O(n)` mid | Insertion |
| `HashMap` / `HashSet` | `O(1)` avg | `O(1)` avg | `O(1)` avg | No |
| `LinkedHashMap` / `Set` | `O(1)` avg | `O(1)` avg | `O(1)` avg | Insertion |
| `ArrayDeque` | `O(1)` ends | `O(1)` ends | `O(1)` ends | FIFO / LIFO |
| `PriorityQueue` | `O(1)` peek | `O(log n)` | `O(log n)` poll | Min/Max top |
| `TreeMap` / `TreeSet` | `O(log n)` | `O(log n)` | `O(log n)` | Sorted |
