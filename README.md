📌 Overview



The School Management System is a Java OOP project designed to simulate real-world staff management operations in a school environment.



The system manages different types of staff members:



👨‍🏫 Teachers — subject specialization with incentives

🗂️ Admin Staff — overtime-based salary calculation

🎓 Interns — fixed stipend with no tax

👔 Principal — senior role with extra allowance



The project demonstrates real-world Java architecture using:



Abstract Classes

Inheritance

Polymorphism

Encapsulation

Interfaces

Service Layer

Exception Handling



📁 Project Structure

src/main/java/com/day3proj2/

│

├── interfaces/

│   └── Displayable.java

│

├── models/

│   ├── Staff.java

│   ├── Teacher.java

│   ├── AdminStaff.java

│   ├── Principal.java

│   └── Intern.java

│

├── services/

│   └── StaffService.java

│

└── App.java



🧱 Models

1️⃣ Staff.java — Abstract Base Class



Parent class for all staff members.



Fields

Field	Type	Description

staffId	int	Unique staff ID

name	String	Staff name

Abstract Methods

calculateSalary()

displayDetails()



Implements the Displayable interface.



2️⃣ Teacher.java — Extends Staff



Represents teaching staff.



Additional Fields

Field	Type

subject	String

baseSalary	double

incentive	double

Salary Formula

Total Salary = baseSalary + incentive

Example

50000 + 5000 = 55000

3️⃣ AdminStaff.java — Extends Staff



Represents administrative staff.



Additional Fields

Field	Type

baseSalary	double

overtimeHours	int

hourlyRate	double

Salary Formula

Total Salary = baseSalary + (overtimeHours × hourlyRate)

Example

35000 + (10 × 200) = 37000

4️⃣ Principal.java — Extends Teacher



Represents the principal of the school.



Additional Field

Field	Type

allowance	double

Salary Formula

Total Salary = baseSalary + incentive + allowance



Uses:



super.calculateSalary()

Example

80000 + 10000 + 20000 = 110000

5️⃣ Intern.java — Extends Staff



Represents interns/trainees.



Additional Field

Field	Type

stipend	double

Salary Formula

Total Salary = stipend

Example

8000



No tax deduction.



⚙️ Service Layer

StaffService.java



Handles all staff operations using:



ArrayList<Staff>

Main Methods

➕ addStaff(Staff staff)



Adds any type of staff object.



service.addStaff(new Teacher(2, "Meena", "Maths", 50000, 5000));

📋 displayAllStaff()



Displays all staff details using polymorphism.



Each object calls its own:



displayDetails()

💰 calculateTotalPayout()



Calculates total salary payout for all staff.



🔁 OOP Concepts Used

Concept	Usage

Abstract Class	Staff

Inheritance	Teacher, AdminStaff, Intern extend Staff

Multilevel Inheritance	Principal extends Teacher

Polymorphism	Different salary/display logic

Encapsulation	Private fields + getters

Interface	Displayable

Service Layer	StaffService



🖥️ Sample Output

====== ADDING STAFF ======



Dr. Ramesh added successfully.

Meena added successfully.

Karthik added successfully.

Suresh added successfully.

Priya added successfully.



====== ALL STAFF DETAILS ======



========================================

Role        : Principal

Staff ID    : 1

Name        : Dr. Ramesh

Total Salary: 110000.0

========================================



====== SALARY SUMMARY ======



Total Staff Count  : 5

Total Salary Payout: Rs. 238000.0



========================================



