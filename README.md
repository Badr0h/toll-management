# Toll Management System (JavaFX MVP)

This project is a simple Model-View-Controller (MVC) desktop application for managing a toll system. It is built with JavaFX and demonstrates core Java concepts for educational purposes.

---

## 🎯 Main Objective

The primary goal of this application is to serve as a practical, readable example of fundamental Java concepts. It is intentionally kept simple to make the code easy to understand and learn from.

The key concepts demonstrated are:

- **Object-Oriented Programming (OOP)**: Inheritance, Polymorphism, and Encapsulation.
- **Upcasting & Downcasting**: Practical use of casting with a class hierarchy.
- **Java Collections**: Use of `List` to manage data collections.
- **Java Streams**: Functional-style data processing for filtering and aggregation.
- **Multithreading**: Use of a background thread to keep the UI responsive during database and file operations.
- **Java I/O**: Writing log data to a file.
- **MVC Architecture**: Separation of concerns between the data (Model), business logic (Service/DAO), and user interface (View/Controller).

---

## 🧩 Core Concepts Explained

### 1. OOP (Inheritance, Polymorphism, Encapsulation)

- **`Vehicle.java`** is an `abstract` class that defines the common properties and behaviors for all vehicles, such as `id`, `licensePlate`, and the `abstract` method `calculateFee()`.
- **`LightVehicle.java`** and **`HeavyVehicle.java`** are concrete subclasses that `extend` `Vehicle`. They provide their own implementations of the `calculateFee()` method, demonstrating **polymorphism**.
- The fields in the model classes are `private`, and access is provided through `public` getter methods, demonstrating **encapsulation**.

### 2. Upcasting & Downcasting

- **Upcasting**: In `VehicleDAO` and `VehicleService`, instances of `LightVehicle` and `HeavyVehicle` are stored in a `List<Vehicle>`. This is an example of upcasting, where a subclass object is treated as an object of its superclass.
- **Downcasting**: In `VehicleController`, `instanceof` is used to check the actual type of a `Vehicle` object from the list. This is necessary to determine the specific type for UI display purposes or to call subclass-specific methods (though not used in this simple example).

### 3. Java Collections

- **`List`**: The application uses `ArrayList` extensively to store collections of `Station`, `Vehicle`, and `Passage` objects. This is visible in the DAO and service layers, where data is fetched from the database and stored in lists.

### 4. Java Streams

- **`PassageService.java`** contains several methods that use the Streams API for data processing:
  - `getPassagesByStation()`: Uses `stream().filter()` to find all passages for a specific station.
  - `getTotalRevenue()`: Uses `stream().map()` to extract the fee from each passage and `reduce()` to calculate the sum.
  - `getTotalPassageCount()`: Uses `stream().count()` to get the total number of passages.

### 5. Threads

- In **`PassageService.java`**, an `ExecutorService` is used to run database and file I/O operations on a background thread. When a new passage is registered, the `submit()` method is called to execute the task asynchronously. This ensures the JavaFX application thread is not blocked, keeping the UI responsive.

### 6. Java I/O

- The **`LogUtil.java`** class demonstrates file writing using `FileWriter` and `BufferedWriter`. Each time a passage is successfully saved to the database, a log entry is appended to the `passages.log` file.

### 7. MVC Architecture

- **Model**: The classes in the `com.toll.management.model` package (`Vehicle`, `Station`, `Passage`) represent the application's data entities.
- **View**: The FXML files (`.fxml`) in the `resources` directory define the user interface.
- **Controller**: The classes in the `com.toll.management.controller` package (`MainController`, `StationController`, etc.) handle user input and update the view.
- **Service/DAO**: The `service` layer contains the business logic, and the `dao` layer handles all database interactions using JDBC, separating the business rules from the data access mechanism.

---

## 🔧 How to Run

1.  **Database Setup**:
    - Make sure you have PostgreSQL installed and running.
    - Create a new database named `toll_db`.
    - Run the SQL script in `src/main/sql/database.sql` to create the tables and insert sample data.

2.  **Configuration**:
    - Open the `config.properties` file in the root directory.
    - Update the `db.user` and `db.password` properties with your PostgreSQL credentials.

3.  **Build and Run**:
    - Open the project in your favorite IDE (e.g., IntelliJ IDEA, Eclipse).
    - Build the project using Maven to download the dependencies.
    - Run the `TollApplication.java` class to start the application.

---
