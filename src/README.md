# Builder Pattern

**Type:** Creational

## 1. Purpose (Why use it)
Builds a complex object step by step through readable methods (method chaining), instead of a
long, confusing constructor. Handles objects with many properties (many of them optional),
keeps construction code readable, allows an immutable result, and supports smart default
values. Common uses: HTTP requests, user profiles, emails.

## 2. Implementation
- The product class with a private constructor that takes a Builder.
- A static nested Builder class holding the same fields (with defaults for optional ones).
- Each optional field has a method that sets it and returns `this` (for chaining).
- A `build()` method that returns the finished product.

## 3. Comparisons with every other pattern
- **vs Singleton:** Both creational. Singleton cares about COUNT; Builder cares about the
  CONSTRUCTION process.
- **vs Strategy:** Builder is creational (how to build); Strategy is behavioral (which
  algorithm).
- **vs Observer:** No relation (creational vs behavioral notification).
- **vs State:** No relation (creational vs behavioral).
- **vs Adapter:** Builder constructs a new object; Adapter translates an existing interface.
- **vs Factory Method (most important):** Builder focuses on HOW an object is built (step by
  step, usually one type with different configurations); Factory Method focuses on WHICH type
  is created (one object, decided by a subclass).
- **vs Abstract Factory:** Builder builds ONE complex object gradually; Abstract Factory
  creates a FAMILY of related objects at once. A Builder is sometimes used inside an Abstract
  Factory to build a complex product.