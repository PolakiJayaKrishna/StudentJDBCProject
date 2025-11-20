📌 Student JDBC Project

A simple Java JDBC-based CRUD application to manage student records using a MySQL database.

✨ Features

Add new students

View all students

Search student by ID

Search student by Registration Number (RegNo)

Update marks

Update department

Delete student

Check if a student exists by RegNo

Find students by department

🛠 Tech Stack

Java (JDK 24)

JDBC

MySQL

IntelliJ IDEA

📂 Project Structure
src/
 ├── Main.java
 ├── Student.java
 ├── StudentDAO.java
 └── StudentDAOImpl.java

🗄️ Database Table
CREATE TABLE students (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100),
  regNo BIGINT UNIQUE,
  section VARCHAR(10),
  department VARCHAR(50),
  marks INT
);

🚀 How to Run

Update DB credentials in Main.java

Run Main.java

Choose from the menu to manage student records
