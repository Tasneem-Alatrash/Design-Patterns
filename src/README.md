# Strategy Pattern

**Type:** Behavioral

## 1. Purpose (Why use it)
Defines a set of interchangeable algorithms, each in its own class, and lets you swap them at
runtime without changing the code that uses them. Replaces large `if/else` chains that select
between behaviors and respects the Open/Closed Principle (add a new algorithm as a new class
without touching existing code). Common uses: payment methods, sorting strategies, compression.

## 2. Implementation
- A Strategy interface declaring the shared operation (e.g. `execute()` / `pay()`).
- Concrete strategy classes, each implementing the interface differently.
- A Context class that holds a reference to a Strategy and delegates the work to it.
- The strategy can be swapped at runtime via a setter.

## 3. Comparisons with every other pattern
- **vs Singleton:** No direct relation (creational vs behavioral).
- **vs Observer:** Both behavioral, both use interface + classes. Strategy swaps ONE
  algorithm chosen by the client; Observer NOTIFIES MANY listeners of a change.
- **vs State (most important):** Identical structure, different intent. In Strategy the
  external client picks the algorithm and strategies don't know each other; in State the
  states switch one another and know each other (state machine).
- **vs Adapter:** Strategy (behavioral) swaps an algorithm; Adapter (structural) translates an
  incompatible interface. No core overlap.
- **vs Builder:** Strategy is behavioral (how a task is performed); Builder is creational
  (how an object is built).
- **vs Factory (Method & Abstract):** Factory (creational) chooses WHICH object to create;
  Strategy (behavioral) chooses WHICH algorithm to run. They often combine: a Factory creates
  the right Strategy.