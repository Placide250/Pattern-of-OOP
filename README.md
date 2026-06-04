# 📚 OOP Design Patterns Implementation

A comprehensive Java repository showcasing classic and modern object-oriented design patterns with practical examples and real-world use cases.

## 📋 Table of Contents

- [Overview](#overview)
- [Design Patterns Included](#design-patterns-included)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Installation](#installation)
- [Running Examples](#running-examples)
- [Pattern Details](#pattern-details)
- [Testing](#testing)
- [Contributing](#contributing)
- [Resources](#resources)

---

## 🎯 Overview

This project is an educational resource for learning and understanding Object-Oriented Design Patterns. Each pattern is implemented with:
- ✅ Clear, well-commented code examples
- ✅ Real-world use case demonstrations
- ✅ Unit tests for validation
- ✅ Comprehensive documentation
- ✅ Pros and cons analysis

**Target Audience:** Java developers, students, software engineers, architects

---

## 🏗️ Design Patterns Included

### Creational Patterns
Patterns dealing with object creation mechanisms

#### 1. **Singleton Pattern**
- **Purpose:** Ensures a class has only one instance with global access
- **Use Case:** Database connections, logging, configuration managers
- **Example:** 
```java
public class Singleton {
    private static Singleton instance;
    
    private Singleton() {}
    
    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

#### 2. **Factory Pattern**
- **Purpose:** Creates objects without specifying exact classes
- **Use Case:** UI element creation, database drivers
- **Example:**
```java
public class AnimalFactory {
    public static Animal createAnimal(String type) {
        if (type.equals("dog")) return new Dog();
        if (type.equals("cat")) return new Cat();
        return null;
    }
}
```

#### 3. **Builder Pattern**
- **Purpose:** Constructs complex objects step by step
- **Use Case:** Creating objects with many optional parameters
- **Example:**
```java
public class House {
    private String roof;
    private String walls;
    private int rooms;
    
    public static class Builder {
        private House house = new House();
        
        public Builder withRoof(String roof) {
            house.roof = roof;
            return this;
        }
        
        public House build() {
            return house;
        }
    }
}
```

#### 4. **Prototype Pattern**
- **Purpose:** Creates new objects by cloning existing ones
- **Use Case:** Avoiding expensive object creation

#### 5. **Abstract Factory Pattern**
- **Purpose:** Creates families of related objects
- **Use Case:** UI themes, database connections for different vendors

---

### Structural Patterns
Patterns dealing with object composition and relationships

#### 1. **Adapter Pattern**
- **Purpose:** Makes incompatible interfaces work together
- **Use Case:** Legacy code integration, third-party library adaptation

#### 2. **Decorator Pattern**
- **Purpose:** Adds behavior to objects dynamically
- **Use Case:** UI components, I/O streams wrapping

#### 3. **Facade Pattern**
- **Purpose:** Provides simplified interface to complex subsystem
- **Use Case:** Library APIs, service layers

#### 4. **Proxy Pattern**
- **Purpose:** Controls access to another object
- **Use Case:** Lazy loading, access control, logging

#### 5. **Bridge Pattern**
- **Purpose:** Separates abstraction from implementation
- **Use Case:** Cross-platform applications

#### 6. **Composite Pattern**
- **Purpose:** Treats individual objects and compositions uniformly
- **Use Case:** File systems, UI hierarchies

#### 7. **Flyweight Pattern**
- **Purpose:** Shares common data to reduce memory usage
- **Use Case:** Game rendering, text editors

---

### Behavioral Patterns
Patterns dealing with object collaboration and communication

#### 1. **Observer Pattern**
- **Purpose:** Notifies multiple objects about state changes
- **Use Case:** Event systems, publish-subscribe
- **Example:**
```java
public interface Observer {
    void update(String message);
}

public class Subject {
    private List<Observer> observers = new ArrayList<>();
    
    public void attach(Observer observer) {
        observers.add(observer);
    }
    
    public void notifyObservers(String message) {
        observers.forEach(obs -> obs.update(message));
    }
}
```

#### 2. **Strategy Pattern**
- **Purpose:** Encapsulates interchangeable algorithms
- **Use Case:** Sorting algorithms, payment methods
- **Example:**
```java
public interface PaymentStrategy {
    void pay(double amount);
}

public class CreditCardPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid " + amount + " via credit card");
    }
}
```

#### 3. **Command Pattern**
- **Purpose:** Encapsulates requests as objects
- **Use Case:** Undo/redo functionality, task scheduling

#### 4. **State Pattern**
- **Purpose:** Allows object to change behavior based on state
- **Use Case:** State machines, game state management

#### 5. **Template Method Pattern**
- **Purpose:** Defines algorithm skeleton in base class
- **Use Case:** Data processing pipelines, report generation

#### 6. **Chain of Responsibility Pattern**
- **Purpose:** Passes request through chain of handlers
- **Use Case:** Logging frameworks, event handling

#### 7. **Iterator Pattern**
- **Purpose:** Accesses elements sequentially without exposing structure
- **Use Case:** Collection traversal

#### 8. **Mediator Pattern**
- **Purpose:** Reduces coupling between communicating objects
- **Use Case:** UI dialog management, chat systems

#### 9. **Memento Pattern**
- **Purpose:** Captures and restores object state
- **Use Case:** Undo/redo, save games

#### 10. **Visitor Pattern**
- **Purpose:** Performs operations on object structures
- **Use Case:** Compilers, data structure traversal

---

## 📁 Project Structure

```
Pattern-of-OOP/
├── src/main/java/
│   ├── creational/
│   │   ├── singleton/
│   │   ├── factory/
│   │   ├── builder/
│   │   ├── prototype/
│   │   └── abstractfactory/
│   ├── structural/
│   │   ├── adapter/
│   │   ├── decorator/
│   │   ├── facade/
│   │   ├── proxy/
│   │   ├── bridge/
│   │   ├── composite/
│   │   └── flyweight/
│   └── behavioral/
│       ├── observer/
│       ├── strategy/
│       ├── command/
│       ├── state/
│       ├── template/
│       ├── chainofresponsibility/
│       ├── iterator/
│       ├── mediator/
│       ├── memento/
│       └── visitor/
├── src/test/java/
│   └── [corresponding test files]
├── pom.xml
├── README.md
└── PATTERNS_GUIDE.md
```

---

## 📋 Prerequisites

- **Java 8** or higher
- **Maven 3.6+**
- **Git**
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

---

## 🚀 Installation

### 1. Clone the repository
```bash
git clone https://github.com/Placide250/Pattern-of-OOP.git
cd Pattern-of-OOP
```

### 2. Verify Java installation
```bash
java -version
javac -version
```

### 3. Install Maven dependencies
```bash
mvn clean install
```

### 4. Compile the project
```bash
mvn compile
```

---

## ▶️ Running Examples

### Run all tests
```bash
mvn test
```

### Run specific pattern test
```bash
mvn test -Dtest=SingletonPatternTest
```

### Run with coverage
```bash
mvn clean test jacoco:report
# View coverage report in: target/site/jacoco/index.html
```

### Execute pattern example
```bash
mvn exec:java -Dexec.mainClass="com.patterns.creational.singleton.SingletonExample"
```

---

## 📚 Pattern Details

### How to Use This Repository

1. **Learn by Reading:** Each pattern has detailed comments explaining the concept
2. **Study Examples:** Examine practical implementations
3. **Run Tests:** Execute test cases to see patterns in action
4. **Modify:** Try modifying examples to deepen understanding
5. **Implement:** Apply patterns to your own projects

### Pattern Selection Guide

**Choosing the Right Pattern:**

| Problem | Pattern |
|---------|---------|
| Need single instance | Singleton |
| Creating objects | Factory |
| Complex object creation | Builder |
| Incompatible interfaces | Adapter |
| Adding behavior dynamically | Decorator |
| Simplifying complex system | Facade |
| Event notification | Observer |
| Encapsulating algorithms | Strategy |
| Changing behavior by state | State |
| Separating abstraction | Bridge |

---

## 🧪 Testing

### Test Coverage
```bash
mvn clean test jacoco:report
```

### Test Structure
Each pattern includes:
- Unit tests
- Integration tests
- Edge case handling
- Performance tests

### Running Specific Tests
```bash
mvn test -Dtest=*Singleton*
mvn test -Dtest=*Factory*
mvn test -Dtest=*Builder*
```

---

## 🤝 Contributing

We welcome contributions! Here's how:

### 1. Fork and Clone
```bash
git clone https://github.com/yourusername/Pattern-of-OOP.git
```

### 2. Create Feature Branch
```bash
git checkout -b feature/new-pattern
```

### 3. Make Changes
- Add new pattern implementation
- Write comprehensive tests
- Add documentation
- Update examples

### 4. Commit and Push
```bash
git add .
git commit -m "Add Iterator pattern implementation"
git push origin feature/new-pattern
```

### 5. Create Pull Request
- Describe changes clearly
- Link related issues
- Include test results

### Code Standards
- Follow Google Java Style Guide
- Write Javadoc for public methods
- Maintain test coverage > 80%
- Add meaningful comments
- Keep classes focused and single-responsibility

---

## 📖 Resources

### Books
- "Design Patterns: Elements of Reusable Object-Oriented Software" - Gang of Four
- "Head First Design Patterns" - Freeman & Freeman
- "Refactoring to Patterns" - Kerievsky

### Online Resources
- [Java Design Patterns](https://java-design-patterns.com/)
- [Refactoring Guru](https://refactoring.guru/design-patterns/java)
- [Oracle Java Tutorials](https://docs.oracle.com/javase/tutorial/)

### Related Repositories
- [Patterns-of-OOP](https://github.com/Placide250/Patterns-of-OOP)
- [OOSE_PROJECT](https://github.com/Placide250/OOSE_PROJECT)

---

## 📊 Build Status & Quality Metrics

[![Build Status](https://img.shields.io/badge/build-passing-brightgreen)](https://github.com/Placide250/Pattern-of-OOP/actions)
[![Test Coverage](https://img.shields.io/badge/coverage-85%25-brightgreen)](https://github.com/Placide250/Pattern-of-OOP)
[![Java Version](https://img.shields.io/badge/java-8%2B-orange)](https://www.java.com/)
[![License](https://img.shields.io/badge/license-MIT-blue)](LICENSE)

---

## 📝 License

This project is licensed under the MIT License - see LICENSE file for details.

---

## 👥 Author

**NDAYISHIMIYE Mizero Placide**
- GitHub: [@Placide250](https://github.com/Placide250)
- Focus: Software Architecture, Design Patterns, Java Development

---

**Last Updated:** June 4, 2026
**Version:** 1.0.0

---

⭐ **If you find this helpful, please star the repository!**

Have questions? Open an issue or start a discussion!
