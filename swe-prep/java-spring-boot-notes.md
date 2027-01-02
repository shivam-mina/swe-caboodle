# Java & Spring Boot — Core Interview Notes

> Aligned strictly with `Part C: Java & Spring Boot (Core)` in [hld-and-core-skills.md](./hld-and-core-skills.md). Tie every concept to your Rakuten production systems (stateful scheduler, Keycloak OIDC, PostgreSQL/Redis, K8s).
>
> **Companion sheets:** [Java Collections Guide](./java-collections-guide.md) · [Java Core & OOP Concepts](./java-oop-concepts.md) · [Syntax Gotcha Log](./java-syntax-notes.md)

---

## 1. REST API Design, Exception Handling & Dependency Injection
- **Constructor injection vs. field injection (`@Autowired`):** `[TODO — immutability, testability, circular dependency detection]`
- **Global exception handling (`@RestControllerAdvice` + `@ExceptionHandler`):** `[TODO — consistent error payload & HTTP status mapping: 400/401/403/404/409/422/429/503]`
- **Bean scopes & lifecycle:** `[TODO — singleton default = thread-safety trap with mutable instance fields]`
- **Idempotency & HTTP methods (`PUT` vs. `PATCH` vs. `POST`):** `[TODO]`

## 2. Concurrency: Threads, Locks & Executors
- *Production anchor: Rakuten stateful scheduler + hung lab network isolation*
- **`ExecutorService` / `ThreadPoolExecutor`:** `[TODO — core/max pool, bounded queue vs OOM, rejection policies]`
- **`synchronized` vs. `ReentrantLock` vs. `volatile` vs. `Atomic*`:** `[TODO — visibility vs atomicity, happens-before]`
- **`ConcurrentHashMap` & thread-safe collections:** `[TODO]`
- **Virtual threads (Java 21) vs. platform threads:** `[TODO — I/O-bound vs CPU-bound]`

## 3. Spring Security & Keycloak OIDC
- *Production anchor: Rakuten Cisco CX RBAC fix & Keycloak centralization*
- **Servlet filter chain flow:** `[TODO — SecurityFilterChain, BearerTokenAuthenticationFilter, JWT validation]`
- **Authentication vs. Authorization:** `[TODO — OIDC claims/roles → @PreAuthorize / endpoint matchers]`
- **Stateless APIs, CSRF & CORS basics:** `[TODO]`

## 4. JVM Memory Model & Garbage Collection
- **Stack vs. Heap vs. Metaspace:** `[TODO — where primitives, objects, references, class metadata live]`
- **GC generations & collectors (G1GC vs. ZGC):** `[TODO — STW pause impact on DB leader-election lease TTL!]`
- **OOM diagnosis:** `[TODO — heap dump, thread dump, memory leak patterns]`

## 5. Spring `@Transactional`, Isolation & HikariCP
- **Proxy self-invocation trap:** `[TODO — calling a `@Transactional` method inside the same class bypasses the Spring proxy]`
- **Rollback rules:** `[TODO — defaults to RuntimeException/Error only, NOT checked exceptions]`
- **Propagation (`REQUIRED` vs. `REQUIRES_NEW`):** `[TODO]`
- **Isolation levels (`READ COMMITTED`, `REPEATABLE READ`, `SERIALIZABLE`):** `[TODO]`
- **HikariCP sizing & connection leaks:** `[TODO — keeping HTTP/lab timeouts outside `@Transactional` so pool isn't exhausted]`
