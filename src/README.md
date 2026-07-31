# Adapter Pattern

**Type:** Structural

## 1. Purpose (Why use it)
Acts as a translator between two incompatible interfaces so they can work together without
modifying either one. Solves integrating a third-party library or legacy code whose interface
differs from what your code expects (different method names, data formats, or units). Common
uses: external API integration, unifying legacy code.

## 2. Implementation
- Target: the interface your code expects.
- Adaptee: the existing class/library with the incompatible interface.
- Adapter: implements the Target and holds a reference to the Adaptee, translating each call
  (method names, parameters, data conversion) to the Adaptee.

## 3. Comparisons with every other pattern
- **vs Singleton:** No relation. Adapter translates an interface; Singleton controls count.
- **vs Strategy:** Adapter (structural) translates an interface; Strategy (behavioral) swaps
  an algorithm.
- **vs Observer:** No relation. Adapter is an interface translator; Observer is
  publish/subscribe.
- **vs State:** No relation. Adapter translates an interface; State varies behavior by state.
- **vs Builder:** Adapter translates an existing interface; Builder constructs a new object
  step by step. (A built object could later be wrapped by an Adapter.)
- **vs Factory (Method & Abstract):** Adapter adapts an existing object's interface; Factory
  creates objects. Can combine (create, then wrap).
- **(For reference) vs Decorator/Facade/Proxy:** Adapter changes the interface; Decorator keeps
  it and adds behavior; Facade simplifies a complex subsystem; Proxy controls access with the
  same interface.