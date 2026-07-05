# Java Reflection Guide

> **Foundation for Dynamic Proxies, Spring AOP, and Spring Framework**

---

## Quick Summary

**Reflection** is Java's ability to inspect and manipulate classes, methods, fields, and annotations **at runtime**. It enables frameworks like Spring and Hibernate to work with unknown classes dynamically.

---

## What is Reflection?

Reflection allows a Java program to:
- Inspect classes, methods, fields, constructors
- Read annotations
- Create objects dynamically
- Invoke methods dynamically
- Access private members

---

## Why Reflection Exists

### Compile Time vs Runtime

**Compile Time:**
```java
Student student = new Student();  // Compiler knows everything
student.study();
```

**Runtime:**
```java
// Program doesn't know which class to load
// Reflection allows these decisions during runtime
Class<?> clazz = Class.forName("org.example.Student");
Object student = clazz.getDeclaredConstructor().newInstance();
```

### Real-World Need
- IDEs (IntelliJ) scan projects without knowing their structure
- Spring Boot auto-discovers @Component, @Service, @Repository
- Frameworks need to work with code they've never seen before

---

## The Class Object

Every loaded class has exactly one **Class object** containing metadata:
- Class name & package
- Methods, fields, constructors
- Interfaces, superclass, annotations

**All Reflection starts with the Class object.**

### Ways to Get a Class Object

```java
Student.class                              // Direct
student.getClass()                         // From instance
Class.forName("org.example.Student")       // By name
```
All three return the same Class object.

---

## Core Reflection Operations

### Getting Methods
```java
Method method = Student.class.getDeclaredMethod("study");
method.invoke(student);
```

### Getting Fields
```java
Field field = Student.class.getDeclaredField("name");
field.setAccessible(true);
field.set(student, "John");
```

### Creating Objects Dynamically
```java
// Normal way
Student student = new Student();

// Reflection way (used by Spring IoC)
Student student = Student.class
    .getDeclaredConstructor()
    .newInstance();
```

---

## Dynamic Proxies (Built on Reflection)

When you call a proxy method, this happens internally:

```
proxy.save()
  ↓
JVM detects method was called
  ↓
JVM gets the Method object
  ↓
InvocationHandler.invoke(proxy, method, args)
  ↓
Handler adds logging/security/caching
  ↓
method.invoke(realObject, args)  ← Reflection executes it
  ↓
realObject.save() runs
```

**Key Point:** The JVM knows which method was called. The InvocationHandler just adds behavior around it.

---

## Reflection + Spring Framework

Spring uses Reflection to:
- Scan packages for @Component, @Service, etc.
- Create beans automatically
- Inject dependencies
- Manage bean lifecycle
- Create AOP proxies

**Without Reflection, Spring wouldn't exist.**

---

## Reflection Classes

| Class | Purpose |
|-------|---------|
| `Class` | Represents a class, holds metadata |
| `Method` | Represents a method, can invoke it |
| `Field` | Represents a field, can read/write it |
| `Constructor` | Represents a constructor, can instantiate |
| `Modifier` | Analyzes access modifiers |
| `Annotation` | Works with annotations |

---

## Advantages

✅ Runtime flexibility  
✅ Framework development  
✅ Dependency Injection  
✅ Dynamic object creation  
✅ Annotation processing  

---

## Disadvantages

❌ Slower than direct calls  
❌ Breaks encapsulation  
❌ Harder to debug  
❌ Less compile-time safety  
❌ Security implications  

**Use Reflection in frameworks, not everyday code.**

---

## Common Interview Questions

**Basic:**
- What is Reflection?
- What is a Class object?
- How do you get a Class object?

**Intermediate:**
- Difference between `getMethods()` and `getDeclaredMethods()`?
- How does `Method.invoke()` work?
- What is `setAccessible(true)`?

**Advanced:**
- Why does Spring use Reflection?
- How are beans created using Reflection?
- Why are Dynamic Proxies built on Reflection?
- Why is Reflection slower?

---

## Key Takeaways

1. Reflection enables runtime inspection and manipulation of classes
2. Every loaded class has a Class object with metadata
3. Dynamic Proxies are built on Reflection
4. Spring Framework relies on Reflection for IoC and AOP
5. The JVM determines which method was called; the InvocationHandler adds behavior
6. Use Reflection primarily in frameworks, not application code

---

## One-Liner

**Reflection gives Java the ability to inspect and manipulate classes at runtime, making frameworks like Spring, Hibernate, and Dynamic Proxies possible.**