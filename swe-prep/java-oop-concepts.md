# Java Core & OOP Concepts (Living Interview Sheet)

> Short, practical notes on Java language mechanics and OOP concepts that trip you up in coding rounds and interviews. Add entries as they come up—don't try to fill everything at once.
>
> **Companion sheets:** [Java Collections Guide](./java-collections-guide.md) · [Java & Spring Boot Notes](./java-spring-boot-notes.md) · [Syntax Gotcha Log](./java-syntax-notes.md)

---

## 1. Autoboxing & Unboxing

- **Autoboxing:** Java automatically converts a primitive to its wrapper object (`int` → `Integer`, `char` → `Character`, `boolean` → `Boolean`). Happens when adding primitives to generics (`List<Integer>`, `Map<Character, Integer>`).
- **Unboxing:** Java automatically converts a wrapper object back to a primitive (`Integer` → `int`). Happens during arithmetic, comparisons, or assigning to a primitive variable.

```java
Integer x = 10;   // autoboxing: Integer.valueOf(10)
int y = x;        // unboxing: x.intValue()
```

### 4 Interview Traps to Know
1. **Overload ambiguity (`List.remove`):**
   - `list.remove(2)` calls `remove(int index)` — **no autoboxing** because `int` is an exact match.
   - `list.remove(Integer.valueOf(2))` calls `remove(Object o)` — removes the **value** `2`.
2. **`NullPointerException` on unboxing:**
   ```java
   Map<String, Integer> map = new HashMap<>();
   int v = map.get("missing"); // NPE! map.get returns null, Java calls null.intValue()
   // Fix: map.getOrDefault("missing", 0)
   ```
3. **`==` comparison trap (Integer cache `-128` to `127`):**
   ```java
   Integer a = 100, b = 100;   // a == b is TRUE  (cached)
   Integer c = 200, d = 200;   // c == d is FALSE (different objects!)
   // Fix: always use .equals() for wrapper objects
   ```
4. **Loop allocation overhead:** Using `Long sum = 0L` instead of primitive `long sum = 0L` inside a tight loop boxes a new object every iteration. Use primitives for math/counters.

---

## 2. OOP Pillars & Core Java (Fill as Practiced)

- **Encapsulation / Abstraction / Inheritance / Polymorphism:** `[TODO — tie to an LLD problem, e.g., payment/discount engine]`
- **Overloading vs. Overriding:** `[TODO — compile-time vs runtime dispatch]`
- **Abstract Class vs. Interface:** `[TODO — default methods, state, multiple inheritance]`
- **`equals()` & `hashCode()` Contract:** `[TODO — why overriding one without the other breaks HashMap/HashSet]`
- **Immutability (`final`, `String`, `record`):** `[TODO — String pool, defensive copies, thread safety]`
- **Pass-by-Value (Object References):** `[TODO — why reassigning a parameter doesn't mutate caller's reference]`
- **Checked vs. Unchecked Exceptions:** `[TODO]`
- **`static` vs. Instance Fields:** Never use `static` fields for per-call state inside instance methods (`this.n = ...` mutates class-wide state shared across all objects/threads — not thread-safe). Always use instance fields (`private int n;`) or pass parameters directly.
- **`Comparable` vs. `Comparator` (+ Lambdas):**
  - **`Comparable<T>`** = natural ordering *inside* the class (`compareTo(other)` — e.g., `String`, `Integer`).
  - **`Comparator<T>`** = external custom ordering (`compare(a, b)`). It's a **`@FunctionalInterface`** (single abstract method), so a lambda `(a, b) -> ...` replaces writing a whole separate class.
  - **One reliable sorting pattern for LeetCode:**
    - Arrays (`int[][]`, `String[]`, `Integer[]`): `Arrays.sort(arr, (a, b) -> ...)`
    - Lists (`List<T>`): `list.sort((a, b) -> ...)`
    - Compare `int` safely with `Integer.compare(a, b)`; compare `String`/objects with `a.compareTo(b)`; reverse by swapping `(b, a)`.
    - **Exception:** Primitive 1D arrays (`int[]`, `char[]`) only support natural ascending `Arrays.sort(arr)` (no custom comparator without boxing).
