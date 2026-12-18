# Java OOP Practice 🚀

![Java](https://img.shields.io/badge/Java-17%2B-orange)
![Topics](https://img.shields.io/badge/Topics-23%20modules-blue)
![Status](https://img.shields.io/badge/Practice-Daily-brightgreen)
![License](https://img.shields.io/badge/License-See%20LICENSE-lightgrey)

## 📌 About

This repository is my **daily Java practice** focused on **Object-Oriented Programming (OOP)** and the core Java concepts used in real projects and interviews.

Every topic is written as small, runnable `.java` programs with comments, so anyone can open a file, read it, run it and understand one concept at a time. The code goes from the basics (class and object) up to industry topics such as design patterns, SOLID principles, streams and JVM memory.

**Who is this for?**
- Beginners learning Java and OOP step by step
- Students preparing for university exams and campus interviews
- Anyone who wants quick, working examples for a single Java topic

---

## 📂 Project Structure

```
java-oop-practice/
├── README.md
├── LICENSE
├── .gitignore
└── src/
    ├── 01_Class_Object/
    ├── 02_Encapsulation/
    ├── 03_Inheritance/
    ├── 04_Polymorphism/
    ├── 05_Abstraction/
    ├── 06_Constructors/
    ├── 07_Packages/
    ├── 08_Exception_Handling/
    ├── 09_File_Handling/
    ├── 10_Collections/
    ├── 11_Multithreading/
    ├── 12_Strings/
    ├── 13_Wrapper_Classes/
    ├── 14_Enums/
    ├── 15_Generics/
    ├── 16_Functional_Interfaces/
    ├── 17_Optional_And_Advanced_Streams/
    ├── 18_Reflection/
    ├── 19_Date_And_Time_API/
    ├── 20_SOLID_Principles/
    ├── 21_Design_Patterns/
    ├── 22_JVM_And_Memory/
    └── 23_ExamQuestions/
```

---

## 🗺️ Learning Path

Follow the folders in number order. Each module builds on the one before it.

```
Core OOP (01-06)  →  Code organisation (07)  →  Error handling & I/O (08-09)
      →  Collections & Threads (10-11)  →  Core Java APIs (12-19)
      →  Design & internals (20-22)  →  Exam practice (23)
```

---

## 📚 Module Guide

### 🔹 Part 1: The Four Pillars of OOP

| # | Folder | What you will find inside |
|---|--------|---------------------------|
| 01 | `01_Class_Object` | Class basics, object creation, fields and methods, references and memory, `this`, `static`, initialization blocks, `final`, `Object` class methods (`toString`, `equals`, `hashCode`), nested classes, special classes (POJO, DTO, record, immutable), object relationships (association, aggregation, composition), object lifecycle and garbage collection, real-world examples, practice problems |
| 02 | `02_Encapsulation` | Data hiding, getters and setters, validation, immutable classes, defensive copying, POJO and JavaBean style, real-world examples (bank account, ATM card), practice problems |
| 03 | `03_Inheritance` | `extends`, IS-A relationship, types of inheritance, `super` keyword, constructors in inheritance, `final` with inheritance, composition vs inheritance, real-world hierarchies, practice problems |
| 04 | `04_Polymorphism` | Method overloading, method overriding, upcasting and downcasting, dynamic method dispatch, static and field hiding, polymorphism with interfaces, real-world examples, practice problems |
| 05 | `05_Abstraction` | Abstract classes, interfaces (default, static, private methods), abstract class vs interface, abstraction in practice (service, repository, payment gateway), practice problems |

### 🔹 Part 2: Building Blocks

| # | Folder | What you will find inside |
|---|--------|---------------------------|
| 06 | `06_Constructors` | Default, parameterized and copy constructors, overloading, constructor chaining (`this()` and `super()`), private constructors, initialization order, constructor injection, static factory methods, real-world examples, practice problems |
| 07 | `07_Packages` | Package basics and naming, `import` (single, wildcard, static), access modifiers (`public`, default, `protected`, `private`), sub-packages, name conflicts, JAR concepts, real-world package structure, practice problems |

### 🔹 Part 3: Robust Programs

| # | Folder | What you will find inside |
|---|--------|---------------------------|
| 08 | `08_Exception_Handling` | `try`/`catch`/`finally`, checked and unchecked exceptions, `throw` vs `throws`, custom exceptions, exception propagation, best practices (try-with-resources, multi-catch, chaining, logging), practice problems (ATM, bank, login validation) |
| 09 | `09_File_Handling` | `File` class, writing and reading files, byte and character streams, buffered streams, NIO (`Path`, `Files`), CSV handling, object serialization, file management, file watching and locking, practice problems |

### 🔹 Part 4: Collections and Concurrency

| # | Folder | What you will find inside |
|---|--------|---------------------------|
| 10 | `10_Collections` | Collection framework basics, `List` (`ArrayList`, `LinkedList`, `Vector`, `Stack`), `Queue` (`PriorityQueue`, `Deque`), `Set` (`HashSet`, `LinkedHashSet`, `TreeSet`), `Map` (`HashMap`, `LinkedHashMap`, `TreeMap`, `Hashtable`), sorting with `Comparable` and `Comparator`, utility classes, concurrent collections, practice problems |
| 11 | `11_Multithreading` | Creating threads (`Thread` and `Runnable`), thread tasks, synchronization, thread communication, even-odd thread programs |

### 🔹 Part 5: Core Java APIs

| # | Folder | What you will find inside |
|---|--------|---------------------------|
| 12 | `12_Strings` | `String`, `StringBuilder`, `StringBuffer`, immutability, string pool, common string methods |
| 13 | `13_Wrapper_Classes` | `Integer`, `Double` and other wrappers, autoboxing and unboxing, caching and comparison pitfalls |
| 14 | `14_Enums` | Enums with fields, methods and constructors, `switch` with enums, `EnumMap` and `EnumSet` |
| 15 | `15_Generics` | Generic classes and methods, bounded types, wildcards, type erasure |
| 16 | `16_Functional_Interfaces` | `Predicate`, `Function`, `Supplier`, `BiFunction`, `UnaryOperator`, and how they combine with lambdas |
| 17 | `17_Optional_And_Advanced_Streams` | `Optional`, `Collectors`, `groupingBy`, `flatMap`, `reduce`, sorting with streams |
| 18 | `18_Reflection` | `Class` object, inspecting fields, methods and constructors, dynamic invocation |
| 19 | `19_Date_And_Time_API` | `LocalDate`, `LocalDateTime`, `Duration`, `Period`, formatting and parsing |

### 🔹 Part 6: Design and Internals

| # | Folder | What you will find inside |
|---|--------|---------------------------|
| 20 | `20_SOLID_Principles` | The five SOLID principles, each with a "bad design" and a "good design" example |
| 21 | `21_Design_Patterns` | Singleton, Factory, Builder, Prototype, Observer, Strategy and more |
| 22 | `22_JVM_And_Memory` | JVM architecture, class loader, stack vs heap, garbage collection basics |

### 🔹 Part 7: Exam Practice

| # | Folder | What you will find inside |
|---|--------|---------------------------|
| 23 | `23_ExamQuestions` | `PUT` (practice test programs) and `PYQ` (previous year questions) |

---

## 🧭 How Each Module Is Organised

Inside a module, topics are grouped in numbered sub-folders, and the programs inside are numbered in learning order:

```
01_Class_Object/
├── 01_Class_Basics/
│   ├── 01_StudentDemo.java
│   ├── 02_ClassAnatomyDemo.java
│   └── 03_ClassVsObjectDemo.java
├── 02_Object_Creation/
│   └── ...
└── 16_Practice_Problems/
```

Most modules end with a **Real_World_Examples** folder (bank, library, shopping cart and so on) and a **Practice_Problems** folder.

---

## ▶️ How to Run a Program

**Requirements:** JDK 17 or newer.

```bash
# 1. Clone the repository
git clone https://github.com/hariomkumarcse/java-oop-practice.git
cd java-oop-practice/src

# 2. Go to a topic folder
cd 01_Class_Object/01_Class_Basics

# 3. Compile and run
javac 02_ClassAnatomyDemo.java
java ClassAnatomyDemo
```

**Why the class name is different from the file name:** the files are numbered (`02_ClassAnatomyDemo.java`), but Java class names cannot start with a digit. So the main class inside is not `public`, and you run it by its class name (`ClassAnatomyDemo`).

**Note:** many files define small helper classes with the same names (such as `Student`). Compile one file at a time, or compile into separate output folders, to avoid clashes.

---

## 🧱 Coding Conventions Used

| Item | Convention | Example |
|------|-----------|---------|
| Class | PascalCase, noun | `StudentRecord` |
| Method | camelCase, verb | `calculateTotal()` |
| Variable | camelCase | `studentName` |
| Constant | UPPER_SNAKE_CASE | `MAX_SIZE` |
| Package | lowercase | `com.example.student` |
| File | `NN_ConceptNameDemo.java` | `03_ClassVsObjectDemo.java` |

---

## 🔗 Related Repository

Lambda expressions, method references, records, sealed classes, text blocks, switch expressions, `var`, annotations and the Stream API basics are covered in a separate repository:

👉 [java-functional-programming](https://github.com/hariomkumarcse/java-functional-programming)

---

## 🎯 What You Will Learn

- Think in objects and design clean, reusable classes
- Apply the four OOP pillars and the SOLID principles
- Handle errors, files and data collections safely
- Write multithreaded programs
- Use the modern Java APIs expected in industry (Streams, Optional, Date and Time)
- Answer common Java interview and exam questions with working code

---

## 🤝 Contributing

This is a personal practice repository, but suggestions are welcome. If you find a mistake or have a better example, open an issue or a pull request.

---

## 👤 Author

**Hariom Kumar**
GitHub: [@hariomkumarcse](https://github.com/hariomkumarcse)

⭐ If this repository helps you, give it a star.

---

## 📄 License

This project is licensed under the terms in the [LICENSE](LICENSE) file.