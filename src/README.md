# State Pattern

**Type:** Behavioral

## 1. Purpose (Why use it)
Lets an object change its behavior when its internal state changes, as if it changed class.
Each state is its own class with its own behavior and transitions. Removes the repeated
`if/else` checks of "which state am I in?" spread across every method, and makes transitions
and rules explicit (a state machine). Common uses: order lifecycle, media player, document
workflow.

## 2. Implementation
- A State interface declaring the actions (e.g. `pay()`, `ship()`, ...).
- Concrete state classes, each implementing the actions its own way and deciding transitions.
- A Context object that holds the current state and delegates actions to it.
- States switch the context's state via `context.setState(new NextState())`.

## 3. Comparisons with every other pattern
- **vs Singleton:** Singleton controls count; State swaps behavior. Stateless state objects
  may be singletons.
- **vs Strategy (most important):** Same structure; in State the states switch one another
  (they know each other), while in Strategy an external client chooses among independent,
  unaware algorithms.
- **vs Observer:** Both behavioral. State = one object's behavior varies by its state;
  Observer = notify many objects of a change.
- **vs Adapter:** State (behavioral) varies behavior by state; Adapter (structural) translates
  an interface. No relation.
- **vs Builder:** No relation (behavioral vs creational).
- **vs Factory (Method & Abstract):** No core relation. State changes behavior; Factory
  creates objects. (A Factory may create the state objects.)