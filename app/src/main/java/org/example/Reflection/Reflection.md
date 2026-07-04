# Java Reflection - Complete Notes

> **Phase 0 - Foundation for Dynamic Proxies, Spring AOP, and Spring Framework**

---

# Table of Contents

1. Introduction
2. Why Reflection was Introduced
3. Compile Time vs Runtime
4. What is Reflection?
5. Why Reflection is Needed
6. Real-Life Applications
7. What Reflection Can Do
8. The Class Object
9. Ways to Obtain a Class Object
10. Reflection API
11. Working with Methods
12. Working with Fields
13. Working with Constructors
14. Creating Objects Dynamically
15. Invoking Methods Dynamically
16. Reflection and Dynamic Proxies
17. Reflection and Spring Framework
18. Advantages
19. Disadvantages
20. Interview Questions
21. Key Takeaways

---

# 1. Introduction

Reflection is one of the most powerful features of Java.

It allows a Java program to inspect and manipulate its own classes, methods, fields, constructors, and annotations **during runtime**.

Normally, Java programs know everything at compile time.

Reflection removes this limitation.

---

# 2. Why Reflection was Introduced

Imagine building an IDE like IntelliJ IDEA.

When IntelliJ opens a project, it immediately knows:

- All classes
- All methods
- All constructors
- All annotations

How?

The IDE has never seen your project before.

Similarly, Spring Boot automatically discovers:

- @Component
- @Service
- @Repository
- @Controller

It creates objects automatically.

All of this is possible because of Reflection.

---

# 3. Compile Time vs Runtime

## Compile Time

Everything is already known.

Example:

```java# Java Reflection - Complete Notes

> **Phase 0 - Foundation for Dynamic Proxies, Spring AOP, and Spring Framework**

---

# Table of Contents

1. Introduction
2. Why Reflection was Introduced
3. Compile Time vs Runtime
4. What is Reflection?
5. Why Reflection is Needed
6. Real-Life Applications
7. What Reflection Can Do
8. The Class Object
9. Ways to Obtain a Class Object
10. Reflection API
11. Working with Methods
12. Working with Fields
13. Working with Constructors
14. Creating Objects Dynamically
15. Invoking Methods Dynamically
16. Reflection and Dynamic Proxies
17. Reflection and Spring Framework
18. Advantages
19. Disadvantages
20. Interview Questions
21. Key Takeaways

---

# 1. Introduction

Reflection is one of the most powerful features of Java.

It allows a Java program to inspect and manipulate its own classes, methods, fields, constructors, and annotations **during runtime**.

Normally, Java programs know everything at compile time.

Reflection removes this limitation.

---

# 2. Why Reflection was Introduced

Imagine building an IDE like IntelliJ IDEA.

When IntelliJ opens a project, it immediately knows:

- All classes
- All methods
- All constructors
- All annotations

How?

The IDE has never seen your project before.

Similarly, Spring Boot automatically discovers:

- @Component
- @Service
- @Repository
- @Controller

It creates objects automatically.

All of this is possible because of Reflection.

---

# 3. Compile Time vs Runtime

## Compile Time

Everything is already known.

Example:

```java
Student student = new Student();
student.study();
```

The compiler already knows:

- Student class
- study() method

---

## Runtime

The program may not know:

- Which class to load
- Which method to call
- Which constructor to invoke

Reflection allows these decisions to be made while the application is running.

---

# 4. What is Reflection?

Reflection is the ability of a Java program to:

- Inspect classes
- Inspect methods
- Inspect fields
- Inspect constructors
- Read annotations
- Create objects dynamically
- Invoke methods dynamically
- Access private members

during runtime.

---

# 5. Why Reflection is Needed

Without Reflection:

Java can only work with classes known at compile time.

With Reflection:

Java can work with unknown classes during runtime.

This enables:

- Framework development
- Dependency Injection
- Dynamic Proxies
- Object Mapping
- Plugin Systems

---

# 6. Real-Life Applications

Reflection is heavily used by:

- Spring Framework
- Spring Boot
- Hibernate
- JPA
- Jackson
- Mockito
- JUnit
- Tomcat
- IntelliJ IDEA
- Eclipse IDE

---

# 7. What Reflection Can Do

Reflection allows Java to:

- Load classes dynamically
- Read class metadata
- Inspect methods
- Invoke methods
- Inspect fields
- Modify fields
- Discover constructors
- Create objects
- Read annotations
- Access private members
- Build dynamic proxies

---

# 8. The Class Object

Whenever the JVM loads a class, it automatically creates exactly one Class object for that class.

The Class object contains metadata about the class.

It stores information such as:

- Class name
- Package name
- Methods
- Fields
- Constructors
- Interfaces
- Superclass
- Annotations

Every Reflection operation starts from the Class object.

---

# 9. Ways to Obtain a Class Object

```java
Student.class
```

```java
student.getClass()
```

```java
Class.forName("com.example.Student")
```

All three return the same Class object.

---

# 10. Important Reflection Classes

- Class
- Method
- Field
- Constructor
- Modifier
- Annotation

---

# 11. Working with Methods

Reflection allows us to:

- List methods
- Find a specific method
- Read method information
- Invoke methods dynamically

Example:

```java
Method method = Student.class.getDeclaredMethod("study");
```

---

# 12. Working with Fields

Reflection allows us to:

- Read fields
- Modify fields
- Access private fields

Example:

```java
Field field = Student.class.getDeclaredField("name");
```

---

# 13. Working with Constructors

Reflection can inspect constructors.

Example:

```java
Constructor<Student> constructor =
Student.class.getDeclaredConstructor();
```

---

# 14. Creating Objects Dynamically

Normally:

```java
Student student = new Student();
```

Using Reflection:

```java
Student student =
Student.class
.getDeclaredConstructor()
.newInstance();
```

Spring IoC uses this capability to create beans.

---

# 15. Invoking Methods Dynamically

Normally:

```java
student.study();
```

Reflection:

```java
Method method =
Student.class.getDeclaredMethod("study");

method.invoke(student);
```

The program does not need to know the method during compilation.

---

# 16. Reflection and Dynamic Proxies

Dynamic Proxies are built on top of Reflection.

Execution Flow:

```
User

↓

proxy.save()

↓

JVM detects that save() was called

↓

JVM obtains the Method object representing save()

↓

InvocationHandler.invoke(proxy, method, args)

↓

Logging / Security / Transactions / Validation

↓

method.invoke(realObject, args)

↓

realObject.save()

↓

Return result
```

## Important Clarification

The **InvocationHandler does NOT decide which method was called.**

The **JVM already knows** which interface method the user invoked.

It passes the corresponding `Method` object to the `InvocationHandler`.

The responsibilities are:

### JVM

- Detects which method was called.
- Creates (or retrieves) the corresponding `Method` object.
- Invokes the `InvocationHandler`.

### InvocationHandler

- Receives the `Method` object.
- Performs additional logic such as:
    - Logging
    - Security
    - Transactions
    - Validation
    - Caching
- Delegates the call to the real object using Reflection.

### Reflection

```java
method.invoke(realObject, args);
```

This executes the exact method represented by the `Method` object on the real object.

Equivalent to:

```java
realObject.save();
```

or

```java
realObject.delete();
```

depending on which method the JVM passed.

---

# 17. Reflection and Spring Framework

Spring uses Reflection to:

- Scan packages
- Discover annotations
- Create beans
- Inject dependencies
- Read metadata
- Invoke lifecycle methods
- Create AOP proxies

Without Reflection, Spring Framework would not exist in its current form.

---

# 18. Advantages

- Runtime flexibility
- Framework development
- Dynamic loading
- Dependency Injection
- Generic programming
- Dynamic proxies
- Annotation processing

---

# 19. Disadvantages

- Slower than direct method calls
- Breaks encapsulation
- Harder to debug
- Less compile-time safety
- Potential security concerns

Reflection should be used primarily by frameworks rather than everyday business logic.

---

# 20. Interview Questions

### Basic

- What is Reflection?
- Why was Reflection introduced?
- What is a Class object?
- What is runtime inspection?
- What is Class.forName()?

### Intermediate

- Difference between Student.class and student.getClass()?
- Difference between getMethods() and getDeclaredMethods()?
- Difference between getFields() and getDeclaredFields()?
- How does Method.invoke() work?
- Can Reflection access private members?
- What is setAccessible(true)?

### Advanced

- Why does Spring use Reflection?
- How are beans created using Reflection?
- Why are Dynamic Proxies built using Reflection?
- Why is Reflection slower than direct method calls?
- What are the security implications of Reflection?
- How does Reflection help in annotation processing?
- How does Reflection enable Dependency Injection?

---

# 21. Key Takeaways

- Reflection allows Java programs to inspect and manipulate themselves during runtime.
- Every loaded class has a corresponding Class object.
- Reflection enables dynamic object creation and method invocation.
- Dynamic Proxies are built on top of Reflection.
- Spring Framework relies heavily on Reflection for IoC, Dependency Injection, and AOP.
- The JVM determines which interface method was invoked.
- The InvocationHandler adds extra behavior around that method.
- Reflection executes the actual method using `method.invoke(realObject, args)`.

---

# One-Line Summary

> **Reflection gives Java the ability to inspect and manipulate classes at runtime, making modern frameworks like Spring, Hibernate, and Dynamic Proxies possible.**
Student student = new Student();
student.study();
```

The compiler already knows:

- Student class
- study() method

---

## Runtime

The program may not know:

- Which class to load
- Which method to call
- Which constructor to invoke

Reflection allows these decisions to be made while the application is running.

---

# 4. What is Reflection?

Reflection is the ability of a Java program to:

- Inspect classes
- Inspect methods
- Inspect fields
- Inspect constructors
- Read annotations
- Create objects dynamically
- Invoke methods dynamically
- Access private members

during runtime.

---

# 5. Why Reflection is Needed

Without Reflection:

Java can only work with classes known at compile time.

With Reflection:

Java can work with unknown classes during runtime.

This enables:

- Framework development
- Dependency Injection
- Dynamic Proxies
- Object Mapping
- Plugin Systems

---

# 6. Real-Life Applications

Reflection is heavily used by:

- Spring Framework
- Spring Boot
- Hibernate
- JPA
- Jackson
- Mockito
- JUnit
- Tomcat
- IntelliJ IDEA
- Eclipse IDE

---

# 7. What Reflection Can Do

Reflection allows Java to:

- Load classes dynamically
- Read class metadata
- Inspect methods
- Invoke methods
- Inspect fields
- Modify fields
- Discover constructors
- Create objects
- Read annotations
- Access private members
- Build dynamic proxies

---

# 8. The Class Object

Whenever the JVM loads a class, it automatically creates exactly one Class object for that class.

The Class object contains metadata about the class.

It stores information such as:

- Class name
- Package name
- Methods
- Fields
- Constructors
- Interfaces
- Superclass
- Annotations

Every Reflection operation starts from the Class object.

---

# 9. Ways to Obtain a Class Object

```java
Student.class
```

```java
student.getClass()
```

```java
Class.forName("com.example.Student")
```

All three return the same Class object.

---

# 10. Important Reflection Classes

- Class
- Method
- Field
- Constructor
- Modifier
- Annotation

---

# 11. Working with Methods

Reflection allows us to:

- List methods
- Find a specific method
- Read method information
- Invoke methods dynamically

Example:

```java
Method method = Student.class.getDeclaredMethod("study");
```

---

# 12. Working with Fields

Reflection allows us to:

- Read fields
- Modify fields
- Access private fields

Example:

```java
Field field = Student.class.getDeclaredField("name");
```

---

# 13. Working with Constructors

Reflection can inspect constructors.

Example:

```java
Constructor<Student> constructor =
Student.class.getDeclaredConstructor();
```

---

# 14. Creating Objects Dynamically

Normally:

```java
Student student = new Student();
```

Using Reflection:

```java
Student student =
Student.class
.getDeclaredConstructor()
.newInstance();
```

Spring IoC uses this capability to create beans.

---

# 15. Invoking Methods Dynamically

Normally:

```java
student.study();
```

Reflection:

```java
Method method =
Student.class.getDeclaredMethod("study");

method.invoke(student);
```

The program does not need to know the method during compilation.

---

# 16. Reflection and Dynamic Proxies

Dynamic Proxies are built on top of Reflection.

Execution Flow:

```
User

↓

proxy.save()

↓

JVM detects that save() was called

↓

JVM obtains the Method object representing save()

↓

InvocationHandler.invoke(proxy, method, args)

↓

Logging / Security / Transactions / Validation

↓

method.invoke(realObject, args)

↓

realObject.save()

↓

Return result
```

## Important Clarification

The **InvocationHandler does NOT decide which method was called.**

The **JVM already knows** which interface method the user invoked.

It passes the corresponding `Method` object to the `InvocationHandler`.

The responsibilities are:

### JVM

- Detects which method was called.
- Creates (or retrieves) the corresponding `Method` object.
- Invokes the `InvocationHandler`.

### InvocationHandler

- Receives the `Method` object.
- Performs additional logic such as:
    - Logging
    - Security
    - Transactions
    - Validation
    - Caching
- Delegates the call to the real object using Reflection.

### Reflection

```java
method.invoke(realObject, args);
```

This executes the exact method represented by the `Method` object on the real object.

Equivalent to:

```java
realObject.save();
```

or

```java
realObject.delete();
```

depending on which method the JVM passed.

---

# 17. Reflection and Spring Framework

Spring uses Reflection to:

- Scan packages
- Discover annotations
- Create beans
- Inject dependencies
- Read metadata
- Invoke lifecycle methods
- Create AOP proxies

Without Reflection, Spring Framework would not exist in its current form.

---

# 18. Advantages

- Runtime flexibility
- Framework development
- Dynamic loading
- Dependency Injection
- Generic programming
- Dynamic proxies
- Annotation processing

---

# 19. Disadvantages

- Slower than direct method calls
- Breaks encapsulation
- Harder to debug
- Less compile-time safety
- Potential security concerns

Reflection should be used primarily by frameworks rather than everyday business logic.

---

# 20. Interview Questions

### Basic

- What is Reflection?
- Why was Reflection introduced?
- What is a Class object?
- What is runtime inspection?
- What is Class.forName()?

### Intermediate

- Difference between Student.class and student.getClass()?
- Difference between getMethods() and getDeclaredMethods()?
- Difference between getFields() and getDeclaredFields()?
- How does Method.invoke() work?
- Can Reflection access private members?
- What is setAccessible(true)?

### Advanced

- Why does Spring use Reflection?
- How are beans created using Reflection?
- Why are Dynamic Proxies built using Reflection?
- Why is Reflection slower than direct method calls?
- What are the security implications of Reflection?
- How does Reflection help in annotation processing?
- How does Reflection enable Dependency Injection?

---

# 21. Key Takeaways

- Reflection allows Java programs to inspect and manipulate themselves during runtime.
- Every loaded class has a corresponding Class object.
- Reflection enables dynamic object creation and method invocation.
- Dynamic Proxies are built on top of Reflection.
- Spring Framework relies heavily on Reflection for IoC, Dependency Injection, and AOP.
- The JVM determines which interface method was invoked.
- The InvocationHandler adds extra behavior around that method.
- Reflection executes the actual method using `method.invoke(realObject, args)`.

---

# One-Line Summary

> **Reflection gives Java the ability to inspect and manipulate classes at runtime, making modern frameworks like Spring, Hibernate, and Dynamic Proxies possible.**