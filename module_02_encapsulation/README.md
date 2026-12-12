# Student Management System – Encapsulation

## Overview
A console-based Java project designed to demonstrate encapsulation by protecting student data and controlling how object properties are accessed and modified.

## Concepts Practised
- Data hiding using `private`
- Public getter methods
- Constructor overloading
- Constructor chaining using `this()`
- Data validation
- Controlled data modification
- Maintaining object state integrity

## Features
- Create student objects
- Retrieve student details using getters
- Validate student email addresses
- Validate marks between 0 and 100
- Update email and marks through controlled methods
- Reject invalid updates without changing existing values

## Technologies
- Java
- Object-Oriented Programming

## Project Structure
```text
StudentManagement/
├── Student.java
├── Main.java
└── README.md
```

## How to Run
Compile:
`javac Student.java Main.java`

Run:
`java Main`

## Learning Objective
Understand how encapsulation protects internal object data, enforces validation, and maintains valid object states.

## Key Takeaway
An object's internal data should not be modified directly. Access and modification should happen through controlled methods.