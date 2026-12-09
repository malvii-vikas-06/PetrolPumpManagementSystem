# Petrol Pump Management System

A simple **Java console-based application** for managing the daily
activities of a petrol pump. The project allows a manager to check fuel
stock, update fuel details, record customer sales, manage fuel
purchases, maintain employee records, track expenses, and view reports.

## 1. Project Overview

The Petrol Pump Management System is designed as a beginner-friendly
Java project. It uses basic object-oriented programming concepts and a
menu-driven interface.

The manager first logs in. After successful login, the main menu
provides options to manage the petrol pump.

## 2. Main Features

-   **Manager Login:** Allows access using a username and password.
-   **View Fuel Stock:** Displays available petrol and diesel stock,
    price per litre, and minimum stock limit.
-   **Update Fuel Details:** Updates fuel stock, selling price, or
    minimum stock limit.
-   **Record Fuel Sale:** Records a customer's fuel purchase, deducts
    the sold quantity from stock, and generates a bill.
-   **Fuel Purchase Management:** Records fuel purchased from suppliers,
    adds the quantity to stock, and calculates the purchase amount.
-   **Employee Management:** Adds employees, displays employee records,
    and searches employees by ID.
-   **Expense Management:** Records expenses and calculates the total
    expenses.
-   **Transaction History:** Displays previously recorded customer
    sales.
-   **Daily Sales Report:** Shows petrol and diesel sales separately,
    total sales, number of bills, purchase amount, expenses, and current
    stock.
-   **Low Stock Alert:** Displays a warning when fuel stock reaches or
    falls below the minimum stock limit.

## 3. Technologies Used

-   **Java:** Main programming language used to develop the application.
-   **Java Classes and Objects:** Used to represent the petrol pump,
    fuel, employees, and sales.
-   **Object-Oriented Programming (OOP):** Used to organize the program
    into separate classes.
-   **ArrayList:** Used to store sales, purchases, employees, and
    expenses while the program is running.
-   **Scanner:** Used to accept input from the manager through the
    console.
-   **Git and GitHub:** Used for version control and hosting the project
    source code.

## 4. Project File Structure

``` text
PetrolPumpManagementSystem/
│
├── Main.java
├── PetrolPump.java
├── Fuel.java
├── Petrol.java
├── Diesel.java
├── Employee.java
└── Sale.java
```

### Description of Each File

  -----------------------------------------------------------------------
  File                                Purpose
  ----------------------------------- -----------------------------------
  `Main.java`                         Starts the program, checks manager
                                      login, displays the menu, and calls
                                      the selected operations.

  `PetrolPump.java`                   Contains the main petrol pump
                                      operations, including stock, sales,
                                      purchases, employees, expenses, and
                                      reports.

  `Fuel.java`                         Parent class that stores common
                                      fuel details such as fuel type,
                                      stock, price, and minimum stock.

  `Petrol.java`                       Child class of `Fuel` that
                                      represents petrol and displays
                                      petrol information.

  `Diesel.java`                       Child class of `Fuel` that
                                      represents diesel and displays
                                      diesel information.

  `Employee.java`                     Stores and displays employee ID,
                                      name, and shift.

  `Sale.java`                         Stores customer sale details,
                                      calculates the bill amount, and
                                      displays the bill and transaction.
  -----------------------------------------------------------------------

## 5. How to Run the Project

### Requirements

-   Java Development Kit (JDK) installed.
-   Command Prompt or PowerShell, or an IDE such as Visual Studio Code,
    IntelliJ IDEA, or Eclipse.

### Steps Using Command Prompt or PowerShell

1.  Download or clone this repository.
2.  Open the project folder in Command Prompt or PowerShell.
3.  Compile all Java files:

``` bash
javac *.java
```

4.  Run the main class:

``` bash
java Main
```

The program will ask for the manager login details.

## 6. Manager Login

The current login details configured in `Main.java` are:

  Field      Value
  ---------- ---------
  Username   `admin`
  Password   `1234`

These are sample credentials for the project. They can be changed in the
login condition inside `Main.java`.

## 7. Main Menu

After successful login, the application displays the following menu:

``` text
--- PETROL PUMP MENU ---
1. View Fuel Stock
2. Update Fuel Stock
3. Record Fuel Sale
4. Add Fuel Purchase
5. Employee Management
6. Expense Management
7. Transaction History
8. Daily Sales Report
9. Exit
```

Select an option by entering its number.

## 8. Explanation of Important Terms

### Java Basics

-   **Class:** A blueprint used to create objects. For example, `Fuel`
    is a class that defines common fuel information.
-   **Object:** An instance of a class. For example, `petrol` and
    `diesel` are objects created from their respective classes.
-   **Method:** A block of code that performs a particular task. For
    example, `viewFuelStock()` displays the available fuel stock.
-   **Constructor:** A special part of a class that initializes an
    object when it is created. It has the same name as the class.
-   **Variable:** A named storage location used to hold data, such as
    fuel stock or price.
-   **Parameter:** A value received by a method or constructor. For
    example, `quantity` can be passed to a stock-related method.
-   **Return:** Sends a value back from a method or exits the current
    method.
-   **`void`:** Indicates that a method does not return a value.
-   **`this`:** Refers to the current object.
-   **`new`:** Creates a new object.
-   **`static`:** Belongs to the class rather than an individual object.
    The `main()` method is static so Java can start the program without
    first creating a `Main` object.

### Object-Oriented Programming Terms

-   **Encapsulation:** Keeping data and the methods that work on it
    together in a class. Private variables and public getter/setter
    methods are used in this project.
-   **Inheritance:** Allows one class to use the properties and methods
    of another class. `Petrol` and `Diesel` inherit from `Fuel` using
    `extends`.
-   **Parent Class:** The class whose features are inherited. In this
    project, `Fuel` is the parent class.
-   **Child Class:** The class that inherits from another class.
    `Petrol` and `Diesel` are child classes.
-   **`super()`:** Calls the parent class constructor. It is used in
    `Petrol` and `Diesel` to initialize the common fuel details.
-   **Getter:** A method that returns the value of a private variable,
    such as `getStock()`.
-   **Setter:** A method that changes the value of a variable, such as
    `setStock()`.

### Java Input and Control Statements

-   **`Scanner`:** A Java class used to accept input from the keyboard.
-   **`nextInt()`:** Reads an integer value.
-   **`nextDouble()`:** Reads a decimal number.
-   **`next()`:** Reads one word up to the next whitespace.
-   **`nextLine()`:** Reads a complete line of text.
-   **`if-else`:** Executes different code depending on whether a
    condition is true or false.
-   **`switch-case`:** Selects one operation from multiple choices. It
    is used for the main menu.
-   **`while` loop:** Repeats the menu until the manager selects Exit.
-   **`for-each` loop:** Goes through each item in a collection, such as
    displaying all employee or transaction records.
-   **`break`:** Exits a loop or a `switch` block.
-   **`return`:** Exits the current method and can optionally send a
    value back.

### Collection and Data Storage Terms

-   **ArrayList:** A resizable collection used to store multiple objects
    or values. This project uses ArrayLists for sales, purchases,
    employees, and expenses.
-   **`add()`:** Adds an item to an ArrayList.
-   **`size()`:** Returns the number of items in an ArrayList.
-   **`private`:** Restricts direct access to a variable or method from
    outside its class.
-   **`public`:** Allows access from other classes, subject to the class
    and member visibility rules.

### Project-Specific Terms

-   **Fuel Stock:** The quantity of petrol or diesel currently
    available.
-   **Minimum Stock:** The stock level used to trigger a low-stock
    warning.
-   **Fuel Rate:** The selling or purchase price for one litre of fuel,
    depending on the operation.
-   **Fuel Sale:** A customer's purchase of petrol or diesel.
-   **Bill Number:** A number assigned to each customer sale.
-   **Purchase Amount:** The cost of fuel bought from a supplier,
    calculated as quantity multiplied by purchase rate.
-   **Expense:** An operating cost entered by the manager.
-   **Transaction History:** A list of customer sales recorded during
    the current program session.
-   **Daily Sales Report:** A summary of the sales and other totals
    recorded during the current program session.

## 9. Important Calculations

### Customer Bill

``` text
Total Bill = Quantity Sold × Selling Price Per Litre
```

### Fuel Purchase Amount

``` text
Purchase Amount = Quantity Purchased × Purchase Rate Per Litre
```

### Total Sales

``` text
Total Sales = Sum of All Customer Bill Amounts
```

### Total Expenses

``` text
Total Expenses = Sum of All Recorded Expenses
```

### Available Stock After a Sale

``` text
Updated Stock = Previous Stock - Quantity Sold
```

### Available Stock After a Purchase

``` text
Updated Stock = Previous Stock + Quantity Purchased
```

## 10. Concepts Demonstrated in This Project

This project demonstrates the following Java concepts:

1.  Classes and objects.
2.  Constructors.
3.  Encapsulation using private variables and public methods.
4.  Inheritance using `extends`.
5.  Parent constructor calls using `super()`.
6.  Getter and setter methods.
7.  Conditional statements.
8.  `switch-case`.
9.  `while` and `for-each` loops.
10. ArrayList.
11. User input using Scanner.
12. Basic calculations and report generation.

## 11. Current Project Limitations

-   The application is console-based and does not have a graphical user
    interface.
-   Records are stored in ArrayLists in memory. They are not saved to a
    database or file.
-   Sales, purchases, employee records, and expenses are cleared when
    the program closes.
-   The daily report currently summarizes records from the current
    program session; it does not filter records by calendar date.
-   The manager login credentials are written directly in the source
    code and are intended only for this learning project.

## 12. Future Improvements

Possible improvements include:

-   Saving records in a database such as MySQL.
-   Adding date and time to sales and purchase records.
-   Generating printable bills and reports.
-   Adding a graphical user interface.
-   Adding separate login accounts for managers and employees.
-   Adding search, update, and delete options for stored records.

## 13. Author

**Project:** Petrol Pump Management System\
**Language:** Java\
**Project Type:** Console-Based Management System

------------------------------------------------------------------------

*This project is created for learning and demonstrating basic Java
programming and object-oriented programming concepts.*
