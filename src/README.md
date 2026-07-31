# Factory Method & Abstract Factory Patterns

**Type:** Creational

## 1. Purpose (Why use them)
- **Factory Method:** Defines a method for creating an object but lets subclasses decide which
  type to instantiate. Removes scattered `if/else` creation logic and respects the Open/Closed
  Principle (add a type via a new subclass).
- **Abstract Factory:** Provides an interface for creating a whole family of related, consistent
  objects, and guarantees that objects from different families don't get mixed. Common uses: UI
  theme components, flight classes, game civilizations.

## 2. Implementation
### Factory Method
- A Product interface and concrete products.
- An abstract Creator with an abstract factory method (e.g. `createProduct()`).
- Concrete Creators (subclasses) that implement the factory method and decide the type.

### Abstract Factory
- Abstract Product interfaces (one per product kind).
- An Abstract Factory interface with a create method per product.
- Concrete Factories, each producing a consistent family of products.

## 3. Comparisons with every other pattern
- **vs Singleton:** Both creational. Factory decides TYPE/family; Singleton decides COUNT. A
  Factory is often a Singleton.
- **vs Strategy:** Factory (creational) chooses which object to create; Strategy (behavioral)
  chooses which algorithm to run. Often combined.
- **vs Observer:** No core relation (creation vs notification).
- **vs State:** No core relation. (A Factory may create the state objects.)
- **vs Adapter:** Factory creates objects; Adapter translates an existing interface. Can
  combine (create, then wrap).
- **vs Builder:** Factory = WHICH type/family to create; Builder = HOW to build one complex
  object step by step.
- **Factory Method vs Abstract Factory (most important):** Factory Method creates ONE object
  via inheritance (a subclass implements one method). Abstract Factory creates a FAMILY of
  related objects via composition (a factory object creates several products). An Abstract
  Factory typically uses several Factory Methods internally.