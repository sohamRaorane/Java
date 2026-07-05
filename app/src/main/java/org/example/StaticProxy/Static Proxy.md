# Static Proxy - Working Explanation

## What Happens in a Static Proxy?

In the **Static Proxy Pattern**, the client never interacts directly with the real object. Instead, it communicates with a **proxy object** that implements the same interface as the real object. Since both the proxy and the real object implement the `UserService` interface, the client remains completely unaware of whether it is interacting with the actual implementation (`UserServiceImpl`) or the proxy (`UserServiceProxy`). This abstraction is achieved through **polymorphism**, allowing the client to depend only on the interface rather than a specific implementation.

When the client invokes:

```java
proxy.saveUser();
```

the method call first reaches the **UserServiceProxy** instead of the real object. The proxy acts as an intermediary whose responsibility is to execute additional operations, commonly known as **Cross-Cutting Concerns**, before and after the actual business logic.

Typical cross-cutting concerns include:

- Logging
- Authentication
- Authorization
- Transaction Management
- Validation
- Caching
- Performance Monitoring
- Retry Mechanism
- Security Checks

After performing these pre-processing tasks, the proxy delegates the actual business operation to the real object by calling:

```java
userService.saveUser();
```

The **UserServiceImpl** contains only the business logic, such as saving the user to the database. It has no knowledge of logging, transactions, authentication, or any infrastructural concerns. This keeps the class focused on a single responsibility.

Once the real object finishes executing its business logic, control returns back to the proxy. The proxy can then perform additional post-processing operations such as:

- Committing a transaction
- Logging execution details
- Measuring execution time
- Releasing resources
- Sending notifications

Finally, the proxy returns the result back to the client.

---

# Execution Flow

```text
                    Client
                       │
                       │ proxy.saveUser()
                       ▼
               UserServiceProxy
                       │
       ┌───────────────┼────────────────┐
       │               │                │
       ▼               ▼                ▼
   Logging      Authentication   Transaction Begin
                       │
                       ▼
           userService.saveUser()
                       │
                       ▼
              UserServiceImpl
             (Business Logic)
                       │
                       ▼
             Saving User to Database
                       │
                       ▼
               UserServiceProxy
                       │
       ┌───────────────┼────────────────┐
       │               │                │
       ▼               ▼                ▼
 Transaction Commit  Logging End  Execution Time
                       │
                       ▼
                    Client
```

---

# Responsibilities

## Client

- Calls the service methods.
- Knows only about the `UserService` interface.
- Is unaware whether it is interacting with a proxy or the real object.

---

## Proxy (`UserServiceProxy`)

The proxy is responsible for handling all **cross-cutting concerns**.

Examples include:

- Logging
- Authentication
- Authorization
- Validation
- Transaction Management
- Performance Monitoring
- Security
- Retry Logic

After completing these operations, it delegates the request to the real object.

---

## Real Object (`UserServiceImpl`)

The real object contains **only business logic**.

Example:

```java
@Override
public void saveUser() {
    System.out.println("Saving User to Database");
}
```

It does not know anything about:

- Logging
- Security
- Transactions
- Monitoring
- Validation

This follows the **Single Responsibility Principle (SRP)**.

---

# Advantages of Static Proxy

- Separates business logic from infrastructural concerns.
- Follows the Single Responsibility Principle (SRP).
- Allows additional behavior to be added without modifying the original class.
- Client code remains unchanged because it depends only on the interface.
- Improves maintainability by keeping business classes clean.

---

# Limitations of Static Proxy

Although Static Proxy provides a clean separation of concerns, it introduces a major maintenance problem.

Suppose there are:

- 100 interfaces
- Each interface contains 10 methods

Then we would need:

- 100 Proxy Classes
- Nearly 1000 Proxy Methods

Most of these proxy methods contain almost identical code.

Example:

```java
@Override
public void save() {

    log();

    authenticate();

    beginTransaction();

    userService.save();

    commit();

}
```

Every proxy method repeats the same sequence of operations, with only the delegated method changing.

This leads to:

- Large amounts of boilerplate code
- Difficult maintenance
- Poor scalability
- Code duplication

---

# Why JDK Dynamic Proxy Was Introduced

To eliminate the need for manually writing hundreds of proxy classes, Java introduced **JDK Dynamic Proxies**.

Instead of developers writing proxy classes manually, the **JVM generates the proxy class automatically at runtime**.

Rather than hardcoding individual method calls like:

```java
userService.saveUser();
```

the generated proxy delegates every intercepted method through Reflection:

```java
method.invoke(realObject, args);
```

This single line works for **every method** of the interface, making the proxy completely generic.

---

# Static Proxy vs Dynamic Proxy

| Static Proxy | Dynamic Proxy |
|--------------|---------------|
| Proxy class is written manually by the developer. | Proxy class is generated automatically by the JVM at runtime. |
| One proxy class is required for every interface. | A single `InvocationHandler` can handle every interface method. |
| Large amount of repetitive boilerplate code. | Minimal code with maximum reusability. |
| Difficult to maintain for large applications. | Easy to maintain and highly scalable. |
| No Reflection is required. | Uses Java Reflection (`Method.invoke()`). |
| Suitable for small projects. | Used extensively by frameworks like Spring. |

---

# Key Takeaways

- A Static Proxy sits between the client and the real object.
- The client interacts only with the interface, making it unaware of whether it is using a proxy or the actual implementation.
- The proxy handles **cross-cutting concerns** such as logging, transactions, authentication, and validation.
- The real object focuses solely on business logic.
- Static Proxy promotes clean architecture and follows the **Single Responsibility Principle (SRP)**.
- The major drawback of Static Proxy is excessive code duplication, as every interface requires its own proxy implementation.
- This limitation led to the introduction of **JDK Dynamic Proxies**, where the JVM automatically generates proxy classes at runtime using Reflection.

---

# One-Line Summary

> **A Static Proxy is a manually written intermediary class that implements the same interface as the real object, intercepts method calls to perform additional operations such as logging or transaction management, delegates the actual business logic to the real object, and finally returns the result to the client. Its primary limitation is code duplication, which is solved by JDK Dynamic Proxies.**