# Student Management System

Spring Boot + Thymeleaf + MySQL based CRUD application for managing students.

---

## 🛠 Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA
* Thymeleaf
* MySQL
* Lombok

---

## ⚙️ Database Configuration

This project uses environment variables for database configuration
(to avoid exposing credentials in source code).

Make sure you set the following environment variables before running the project:

| Variable Name | Example Value                   |
| ------------- | ------------------------------- |
| DB_URL        | jdbc:mysql://localhost:3306/sms |
| DB_USERNAME   | root                            |
| DB_PASSWORD   | your_mysql_password             |

---

## 🖥 How to Set Environment Variables (Windows)

### Option 1: Temporary (CMD)

```
set DB_URL=jdbc:mysql://localhost:3306/sms
set DB_USERNAME=root
set DB_PASSWORD=your_mysql_password
```

Then run the project from the same terminal.

---

### Option 2: Permanent (Recommended)

1. Search **Environment Variables** in Windows
2. Click **Edit the system environment variables**
3. Click **Environment Variables**
4. Add new system variables:

   * DB_URL
   * DB_USERNAME
   * DB_PASSWORD
5. Restart IDE after setting them

---

## ▶️ Running the Project

1. Clone the repository

```
git clone https://github.com/your-username/student-management-system.git
```

2. Navigate to project folder

```
cd student-management-system
```

3. Run the application

```
mvn spring-boot:run
```

OR run directly from IntelliJ.

---

## 🌐 Application URL

After running successfully:

```
http://localhost:8080/students
```

---

## 🔒 Security Note

Database credentials are not stored in the repository.
Please configure your own local MySQL database before running.

---

## 👨‍💻 Author

Abhishek Singh
