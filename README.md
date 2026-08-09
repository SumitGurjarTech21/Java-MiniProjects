# Java Mini Projects

A collection of small **Java console-based projects** created to practice and strengthen core Java programming concepts through practical implementations.

This repository contains simple utility-based applications covering areas such as **arithmetic operations, ATM transactions, BMI calculation, electricity billing, and income tax calculation**.

The projects are intentionally kept simple and focused on building a strong foundation in Java programming, control flow, methods, user input, and basic problem-solving.

---

## 📌 Projects Included

| Project                         | Description                                                             | Key Concepts                            |
| ------------------------------- | ----------------------------------------------------------------------- | --------------------------------------- |
| **ATM**                         | Basic ATM simulation with balance checking, deposit, and withdrawal     | `switch`, loops, conditions, user input |
| **BMI Calculator**              | Calculates BMI based on height and weight and provides a basic category | Methods, arithmetic, conditions         |
| **Calculator**                  | Performs basic arithmetic operations                                    | Methods, `switch`, loops                |
| **Electricity Bill Calculator** | Calculates electricity charges based on consumed units                  | Conditional logic, arithmetic           |
| **Income Tax Calculator**       | Calculates tax based on income brackets                                 | Conditional statements, arithmetic      |

---

## 🛠️ Tech Stack

* **Java**
* **Java Standard Library**
* `java.util.Scanner`
* Object-oriented programming fundamentals
* Command-line interface

No external libraries or frameworks are required.

---

## 📂 Project Structure

```text
Java-MiniProjects/
│
├── ATM.java
├── BMIcalculator.java
├── Calculator.java
├── Electricity.java
├── IncomeTaxCalculator.java
└── README.md
```

---

## 🔹 1. ATM

A basic command-line ATM simulation.

### Features

* Check current balance
* Deposit money
* Withdraw money
* Insufficient balance validation
* Continue/exit interaction

### Concepts Demonstrated

* `Scanner`
* `switch` statements
* `if-else`
* `do-while` loop
* Variables and state management
* User input handling

The current implementation starts with a zero balance and allows the user to deposit and withdraw funds during the session.

---

## 🔹 2. BMI Calculator

A console-based BMI calculator that accepts:

* Name
* Age
* Weight in kilograms
* Height in centimeters

It calculates BMI and categorizes the result into basic ranges such as underweight, normal, overweight, and obesity.

### Formula

```text
BMI = Weight (kg) / Height² (m)
```

### Concepts Demonstrated

* Methods
* Object creation
* Arithmetic operations
* Conditional statements
* User input
* Type conversion

The implementation encapsulates the calculation and classification logic inside a `calculateBMI()` method.

> **Note:** This implementation is intended for programming practice and educational purposes and should not be treated as a medical assessment.

---

## 🔹 3. Basic Calculator

A command-line calculator supporting four basic arithmetic operations:

* Addition `+`
* Subtraction `-`
* Multiplication `*`
* Division `/`

The calculator uses separate methods for each operation:

```text
add()
difference()
product()
division()
```

### Concepts Demonstrated

* Methods
* Objects
* `switch` statements
* `do-while` loops
* `Scanner`
* Arithmetic operations

The application allows users to perform multiple calculations during the same execution.

---

## 🔹 4. Electricity Bill Calculator

A simple utility that calculates an electricity bill based on the number of units consumed.

The current implementation applies:

```text
Units ≤ 100  → 8 per unit
Units > 100  → 10 per unit
```

### Concepts Demonstrated

* Conditional statements
* Arithmetic operations
* Floating-point input
* `Scanner`

The billing logic is intentionally simple and is designed as a Java programming exercise rather than a representation of any specific real-world electricity provider's tariff.

---

## 🔹 5. Income Tax Calculator

A command-line program that calculates tax based on predefined income brackets.

### Concepts Demonstrated

* `if-else-if` statements
* Arithmetic operations
* Variables
* User input
* Basic financial calculation logic

The current implementation uses fixed tax thresholds and rates defined directly in the source code.

> **Note:** The tax rules in this project are simplified programming examples and should not be used for actual tax filing or financial decisions.

---

## 🧠 Core Java Concepts Practiced

This repository focuses on fundamental Java programming concepts including:

### Input Handling

Using `Scanner` to receive values from the command line.

### Conditional Logic

Using:

* `if`
* `else if`
* `else`
* `switch`

to implement decision-making logic.

### Loops

Using `do-while` loops for repeated user interactions.

### Methods

Breaking functionality into reusable methods, particularly in the calculator and BMI calculator implementations.

### Objects

Creating class instances to access non-static methods.

### Arithmetic Operations

Applying mathematical formulas and calculations to solve practical problems.

---

## ⚙️ How to Run

### Prerequisites

Install **Java Development Kit (JDK)** on your system.

Verify the installation:

```bash
java --version
```

Check the Java compiler:

```bash
javac --version
```

---

## 🚀 Clone the Repository

```bash
git clone https://github.com/SumitGurjarTech21/Java-MiniProjects.git
```

Navigate into the project:

```bash
cd Java-MiniProjects
```

---

## ▶️ Compile and Run a Project

For example, to run the calculator:

### Compile

```bash
javac Calculator.java
```

### Run

```bash
java Calculator
```

The same approach can be used for the other programs:

```bash
javac ATM.java
java ATM
```

```bash
javac BMIcalculator.java
java BMIcalculator
```

```bash
javac Electricity.java
java Electricity
```

```bash
javac IncomeTaxCalculator.java
java IncomeTaxCalculator
```

---

## 🔄 General Program Flow

Most applications in this repository follow a simple console-based workflow:

```text
Start Program
     ↓
Read User Input
     ↓
Validate / Process Input
     ↓
Apply Business Logic
     ↓
Display Result
     ↓
Continue or Exit
```

This structure provides a practical introduction to how input-driven applications process data and produce results.

---

## 🎯 Learning Objectives

The main purpose of this repository is to build confidence with:

* Java syntax
* Variables and data types
* User input
* Operators
* Conditional statements
* Loops
* Methods
* Classes and objects
* Basic problem-solving
* Console application development

These projects serve as small building blocks for progressing toward larger Java applications and object-oriented software development.

---

## 📈 Future Improvements

The projects can be gradually improved with more robust engineering practices.

### Code Quality

* Improve naming consistency
* Add input validation
* Handle invalid input gracefully
* Separate business logic from user interaction
* Add reusable utility methods

### ATM

* PIN authentication
* Transaction history
* Multiple accounts
* Daily withdrawal limits
* Encapsulation using classes
* Exception handling

### Calculator

* Modulus operation
* Power and square-root operations
* Division-by-zero handling
* Better menu-driven architecture

### BMI Calculator

* Improved input validation
* More structured result output
* Unit conversion support
* Separation of calculation and presentation logic

### Billing & Tax Applications

* Configurable rates
* Better validation
* Multiple slabs
* External configuration
* More maintainable calculation logic

---

## 🧪 Testing & Reliability

As these projects evolve, testing can be introduced for important edge cases such as:

```text
Zero values
Negative values
Invalid input
Boundary values
Very large values
Division by zero
```

Adding validation and automated tests would make the applications more reliable and maintainable.

---

## 📚 Repository Purpose

This repository is primarily a **Java learning and practice repository**.

Each project focuses on solving a small real-world-style problem while reinforcing fundamental programming concepts.

The long-term goal is to progress from:

```text
Basic Java Programs
        ↓
Mini Projects
        ↓
Object-Oriented Design
        ↓
Data Structures & Algorithms
        ↓
Backend Development
        ↓
Production-Ready Applications
```

---

## 📄 License

This repository is intended for **educational and personal learning purposes**.

Feel free to explore the code, experiment with the implementations, and extend the projects.

---

## 👨‍💻 Author

**Sumit Gurjar**

GitHub: [@SumitGurjarTech21](https://github.com/SumitGurjarTech21)

---

⭐ If you find this repository useful for learning Java, consider giving it a star.
