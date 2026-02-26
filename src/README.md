# Vehicle Rental Management System

### 1. Project Overview
This is a comprehensive Java-based Command-Line Interface (CLI) application designed to manage a vehicle rental service. The system is built using advanced Object-Oriented Programming (OOP) principles to handle vehicle inventory, customer rentals, and income tracking.
### 2. Key Features

* OOP Principles - Demonstrates inheritance, abstraction, encapsulation, and runtime polymorphism
* Role-Based Access - Includes separate menus for Admin (management) and Buyer (rentals).
* Dynamic Calculations - Automatically calculates rental costs based on specific vehicle attributes (e.g., seats, engine capacity).
* Input Validation - Handles invalid numeric entries using try-catch blocks to ensure system stability.
* Data Integrity - Ensures Vehicle IDs are unique and prevents renting unavailable vehicles
* Total Income Tracking - Keeps track of all successful rental transactions.


### 3. How to Compile and Run

1. Prerequisites
* Ensure you have Java Development Kit (JDK) installed.
* Java Development Kit (JDK) 8 or higher installed.
* A VSCode with java extension.


2. Compilation
* Open your terminal or command prompt in the project directory and run:
* Open your IntelliJ IDEA and VehicleRentalAPP file → src file →  open RentalApp.java
* Open your VSCode and VehicleRentalAPP file → src file →  open RentalApp.java

_Bash_

`javac *.java`

3. Execution
* Run the application using
* IntelliJ / VSCode Run the compiled application: “java RentalApp.java”

_Bash_

`java RentalApp`
### 4. Assumptions Made
* Admin Credentials - For this simulation, (**the username**) is **admin** and (**the password is admin**).

* Data Persistence - Since this version uses an ArrayList without external database integration, data is stored only for the duration of the current session.

* Input Format - It is assumed that currency and rate values are entered as numeric doubles without symbols.

* Unique IDs - Users are expected to enter unique string identifiers for each new vehicle added.

### 5. Usage Guide
1. [ ] Admin Functions 
- Login - Choose Option 1 from the main menu and enter the admin credentials.

- Add Vehicle - Navigate to "Add Vehicle", select the type (1. Car, 2. Van, 3. Bike), and provide the required details.

- Monitor Income - View the running total of all rental transactions via the "View Total Income" option.


1. [ ] Buyer Functions 
* Rent a Vehicle 
  * Select "Buyer" from the main menu.
  * Choose "Rent Vehicle" to see the available list.
  * Enter your Name, ID, and Contact details.
  * Enter the Vehicle ID and the number of days for rental.
* Return a Vehicle: Provide the Vehicle ID to update its status back to "Available"


### 6. Assumptions
* Vehicle IDs are unique strings (e.g., C01, B05).

* Rental days must be an integer greater than zero.

* The system uses a flat-file simulation for data storage within the current session.