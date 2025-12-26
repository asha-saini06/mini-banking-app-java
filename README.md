## 🏦 Mini Banking Application (Java + JDBC + MySQL)

A **console-based Mini Banking Application** built using **Core Java, JDBC, and MySQL**.
This project demonstrates real-world backend concepts like database connectivity, authentication, balance management, and money transfer.

### ✨ Features

* Create a new bank account
* Secure login using username & password
* Check account balance
* Transfer money between users
* MySQL database integration using JDBC
* Credentials stored securely using `db.properties`

### 🛠️ Tech Stack

* **Java** (Core Java, JDBC)
* **MySQL**
* **MySQL Connector/J**

### 📂 Project Structure

```
mini-banking-app-java/
│
├── src/
│   └── banking/
│       ├── Bank.java              # Main class (console UI)
│       ├── BankManagement.java    # Business logic
│       └── Conn.java              # Database connection utility
│
├── sql/
│   ├── schema.sql                 # Database & table creation
│   └── sample_data.sql            # Optional test data
│
├── db.properties.example          # DB config template
├── .gitignore
└── README.md
```

### 🗄️ Database Setup

#### 1️⃣ Create Database & Table

Open **MySQL Workbench** and run:

```sql
CREATE DATABASE IF NOT EXISTS banking_app;
USE banking_app;

CREATE TABLE customer (
    id INT AUTO_INCREMENT PRIMARY KEY,
    cname VARCHAR(100) UNIQUE NOT NULL,
    pass_code INT NOT NULL,
    balance INT DEFAULT 0
);
```

(Or simply run `sql/schema.sql`)

#### 2️⃣ (Optional) Insert Sample Data

```sql
INSERT INTO customer (cname, pass_code, balance)
VALUES
('Shaurya', 1234, 5000),
('Dhairya', 1111, 3000);
```

### 🔐 Database Configuration

#### 1️⃣ Create `db.properties`

Copy the template:

```bash
cp db.properties.example db.properties
```

Edit `db.properties`:

```properties
db.url=jdbc:mysql://localhost:3306/banking_app
db.user=your_mysql_username
db.password=your_mysql_password
```

🚨 **Never commit `db.properties` to GitHub**
It is already added to `.gitignore`.

### ▶️ How to Run the Project

#### Compile

```bash
javac -d . src/banking/*.java
```

#### Run

```bash
java banking.Bank
```

### 📸 Sample Output

```
===== MINI BANK =====
1. Create Account
2. Login
3. Exit
Choose: 1

Enter username: Asha
Set password (numbers only): 1234
Account created successfully!
```

### 🧠 Concepts Demonstrated

* JDBC with `PreparedStatement`
* SQL injection prevention
* Layered architecture (UI → Logic → DB)
* Externalized configuration using properties file
* Basic transaction logic
* Exception handling in database operations

### ⚠️ Notes & Limitations

* Passwords are stored as integers (for learning purposes only)
* No password hashing (can be added later)
* No transaction rollback yet for transfers
* Console-based UI (no GUI)

### 🚀 Future Enhancements

* Password hashing (BCrypt / SHA-256)
* JDBC transactions with rollback
* DAO pattern implementation
* Connection pooling
* Account statements & history
* Spring Boot version
