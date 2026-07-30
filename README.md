# Singleton Pattern

**Type:** Creational

## 1. Purpose (Why use it)
Guarantees a class has only one instance across the whole application, with a global
access point. Solves wasted resources (opening the same file/connection repeatedly) and
inconsistent shared state. Common uses: configuration, database connection, logger, cache.

## 2. Implementation
- Private constructor (prevents external `new`)
- A private static field holding the single instance
- A public static `getInstance()` that creates it once (lazy initialization) and returns
  the same instance afterwards
- Thread-safe options: enum-based singleton, or double-checked locking with `volatile`

## 3. Comparisons
- vs Strategy: No direct relation. Singleton (creational) controls instance count; Strategy (behavioral) swaps algorithms. The Strategy context could itself be a singleton.
- vs Observer: No direct relation. But a central Subject/event manager is often implemented as a Singleton.
- vs State: Singleton controls count (one instance of a class); State swaps an object's behavior. Stateless state objects are sometimes implemented as singletons.
- vs Adapter: No relation. Singleton controls count; Adapter translates an interface.
- vs Builder: Both creational. Singleton cares about the number of instances (one); Builder cares about the construction process of a complex object.
- vs Factory (Method & Abstract): Both creational. Singleton fixes the count; Factory fixes the type/family. A Factory is often itself implemented as a Singleton.
