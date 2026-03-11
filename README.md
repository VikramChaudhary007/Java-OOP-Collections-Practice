# Java-OOP-Collections-Practice


1. Library Management System (Java OOP)

# Description

This Java program demonstrates a **simple Library Management System** using **Object-Oriented Programming (OOP)** concepts.

The program creates two classes:

* **Book** – stores book information and manages issuing/returning books.
* **Member** – stores member details.

The main class **LibraryManagement** creates objects of these classes and performs operations like displaying details, issuing a book, and returning a book.

# Package

package Wednesday11;

# Classes

# Book

Represents a book in the library.

**Variables**

* `bookId` – unique ID of the book
* `title` – book title
* `author` – author of the book
* `isIssued` – shows whether the book is issued or not

**Methods**

* `issueBook()` – issues the book if it is available
* `returnBook()` – returns the book if it was issued
* `displayBook()` – displays book details

# Member

Represents a library member.

**Variables**

* `memberId` – unique ID of the member
* `name` – member name

**Methods**

* `displayMember()` – displays member details

# LibraryManagement

Main class that:

1. Creates a **Book object**
2. Creates a **Member object**
3. Displays book and member details
4. Issues a book
5. Returns the book

# Concepts Used

* Java Classes and Objects
* Constructors
* Methods
* Basic OOP Design

-------------------------------------------------------------------------------------------------------------------------------------------


2. Vehicle Inheritance Example (Java)

# Description

This is a simple Java program to demonstrate **Inheritance in Object-Oriented Programming (OOP)**.

A **Vehicle** class is created as the parent class.
Two child classes **Car** and **Bike** inherit properties and methods from the Vehicle class.

---

#  Classes

#  Vehicle (Parent Class)

Variables:

* brand
* speed

Methods:

* start()
* stop()



# Car (Child Class)

Extra Variable:

* doors

Method:

* showCarDetails()


# Bike (Child Class)

Extra Variable:

* hasHelmet

Method:

* showBikeDetails()


# Inheritance Structure

Vehicle
│
├── Car
└── Bike

This example demonstrates **Hierarchical Inheritance** in Java.



# Concepts Used

* Java Classes and Objects
* Inheritance
* Methods
* Basic OOP design

-------------------------------------------------------------------------------------------------------------------------------------------

3. Abstract Class Shape Example (Java)

# Description

This Java program demonstrates the concept of **Abstract Class** in Object-Oriented Programming (OOP).

An abstract class **Shape** is created with an abstract method `area()`.
Child classes **Circle** and **Rectangle** extend the `Shape` class and provide their own implementation of the `area()` method.

# Classes

# Shape (Abstract Class)

Method:

* `area()` – abstract method to calculate the area of a shape.

# Circle (Child Class)

Variable:

* radius

Method:

* Implements the `area()` method to calculate the area of a circle.

# Rectangle (Child Class)

Variables:

* length
* width

Method:

* Implements the `area()` method to calculate the area of a rectangle.

# Structure

Shape (Abstract Class)
│
├── Circle
└── Rectangle


# Concepts Used

* Abstract Class
* Method Overriding
* Inheritance
* Java Classes and Objects

-------------------------------------------------------------------------------------------------------------------------------------------

4. Payment Method Interface Example (Java)

# Description

This project demonstrates the use of a **Java Interface**.

An interface named **PaymentMethod** is created with a method `pay()`.
Different payment classes implement this interface and provide their own payment logic.


# Interface

# PaymentMethod

Method:

* `pay(double amount)` – used to perform a payment.


# Classes

# CreditCard

Implements the `PaymentMethod` interface and processes payment using a credit card.

# UPI

Implements the `PaymentMethod` interface and processes payment using UPI.

# Structure

PaymentMethod (Interface)
│
├── CreditCard
└── UPI

# Concepts Used

* Java Interface
* Implementation of Interface
* Method Overriding
* Polymorphism

-------------------------------------------------------------------------------------------------------------------------------------------

5. Find Top 3 Highest Marks (Java Collections)

# Description

This Java program demonstrates how to use **Collections (ArrayList)** to store student data and find the **top 3 highest marks**.

A `Student` class is created with `name` and `marks`.
Students are stored in an **ArrayList**, sorted by marks in **descending order**, and the top three students are displayed.

# Classes

# Student

Variables:

* name
* marks

Constructor:

* Initializes student name and marks.

# TopStudents

Main class that:

* Creates a list of students
* Sorts students by marks
* Prints the top 3 highest marks

# Logic Used

1. Store student objects in an **ArrayList**.
2. Sort the list using `sort()` method.
3. Arrange marks in **descending order**.
4. Print the first **3 students** from the sorted list.

# Concepts Used

* Java Collections (ArrayList)
* Custom Class (Student)
* Sorting using Comparator
* List traversal

-------------------------------------------------------------------------------------------------------------------------------------------

6. Remove Duplicates from List (Java Collections)

# Description

This program demonstrates how to remove **duplicate elements** from a List using **Set** in Java.

# Steps Used

1. Create a **List** with duplicate elements.
2. Convert the **List → Set** to automatically remove duplicates.
3. Convert the **Set → List** to get a new List without duplicates.

# Example

```java
Original List: [10, 20, 30, 20, 40, 10, 50]
List after removing duplicates: [40, 10, 50, 20, 30]
```

> Note: Order may change because **HashSet does not maintain order**.

# Concepts Used

* Java Collections (List, Set)
* HashSet to remove duplicates
* Type conversion between List and Set

-------------------------------------------------------------------------------------------------------------------------------------------

7. Sort Employee List by Salary (Java Collections)

# Description

This Java program demonstrates how to **sort a list of Employee objects by salary in descending order** using **Collections and lambda expressions**.

# Classes

# Employee

Variables:

* name
* salary

Constructor:

* Initializes employee name and salary.

# SortEmployees

Main class that:

1. Creates a list of Employee objects.
2. Sorts employees by salary in **descending order**.
3. Prints the sorted list.

# Logic Used

* Use `ArrayList` to store Employee objects.
* Use `List.sort()` with a **lambda expression** to compare salaries.
* Print the sorted list.

# Concepts Covered

* Java Collections (ArrayList)
* Custom Class (Employee)
* Sorting using lambda expression
* Comparator for descending order

-------------------------------------------------------------------------------------------------------------------------------------------

8. Group Students by Marks (Java Collections)

# Description

This Java program demonstrates how to **group students by their marks** using a **HashMap**.

Each student has a **name** and **marks**, and students with the same marks are grouped together.

# Package

package Wednesday11;

# Classes

# Student

* Variables:

  * `name` – name of the student
  * `marks` – marks of the student
* Constructor:

  * Initializes the student name and marks
* `toString()` method:

  * Overridden to print only the student name

# GroupStudentsByMarks

* Main class that:

  1. Creates a list of students
  2. Uses a `HashMap<Integer, List<Student>>` to group students by marks
  3. Prints each group with marks and student names

# Logic Used

1. Store students in an **ArrayList**.
2. Use a **HashMap**:

   * Key = marks
   * Value = list of students with that mark
3. `computeIfAbsent()` ensures each mark key has a list before adding students.
4. Convert the list of students to names for clean printing.

# Concepts Covered

* Java Collections (`ArrayList`, `HashMap`)
* Object-Oriented Programming (Custom Class)
* Grouping data by a key
* Iterating through a map







