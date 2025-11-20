# Student JDBC Project

A simple Java JDBC-based CRUD application to manage student records using MySQL.

---

## ✨ Features
- Add new student  
- View all students  
- Search student by ID  
- Search student by RegNo  
- Update marks  
- Update department  
- Delete student  
- Check if student exists by RegNo  
- Find students by department  

---

## 🛠 Tech Stack
- Java (JDK 24)
- JDBC
- MySQL
- IntelliJ IDEA

---

## 📂 Project Structure
src/
├── Main.java
├── Student.java
├── StudentDAO.java
└── StudentDAOImpl.java 


---

## 🗄 Database Table
```sql
CREATE TABLE students (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100),
  regNo BIGINT UNIQUE,
  section VARCHAR(10),
  department VARCHAR(50),
  marks INT
);
