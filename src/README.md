# Observer Pattern

**Type:** Behavioral

## 1. Purpose (Why use it)
Defines a one-to-many relationship: when one object (the Subject) changes, all its subscribers
(Observers) are notified automatically. Removes tight coupling between the publisher and its
listeners, and allows adding or removing listeners at runtime. Common uses: notification
systems, UI updates, event systems, MVC.

## 2. Implementation
- An Observer interface with an `update(...)` method.
- A Subject interface with `subscribe()`, `unsubscribe()`, and `notifyObservers()`.
- A Concrete Subject that holds a list of observers and notifies them on change.
- Concrete Observers that implement `update()` each in their own way.

## 3. Comparisons with every other pattern
- **vs Singleton:** No direct relation; the Subject is often a Singleton.
- **vs Strategy:** Both behavioral. Observer NOTIFIES MANY about a change; Strategy SWAPS ONE
  algorithm.
- **vs State:** Both behavioral. Observer is about NOTIFYING many objects; State is about a
  single object CHANGING ITS OWN BEHAVIOR with its internal state.
- **vs Adapter:** Observer (behavioral) is publish/subscribe; Adapter (structural) is an
  interface translator. No relation.
- **vs Builder:** No relation (behavioral notification vs creational construction).
- **vs Factory (Method & Abstract):** No core relation. Observer is about notification;
  Factory is about object creation.