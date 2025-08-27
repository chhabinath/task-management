# Task Management Application  

A **Spring Boot–based Task Management Application** designed to help users efficiently manage their daily tasks with a simple and intuitive interface. The application follows best practices in software design, ensuring scalability, maintainability, and clean code structure.  

This project demonstrates proficiency in **Java, Spring Boot, Thymeleaf, MVC architecture, and database integration**, making it a strong portfolio project for recruiters and hiring managers.  

---

## 🚀 Features
- User-friendly **task creation, update, and deletion**.  
- **Task categorization** (e.g., Pending, In-Progress, Completed).  
- **Persistent storage** using relational database.  
- **Responsive UI** with Thymeleaf templates and Bootstrap styling.  
- **Session management** to track logged-in users.  
- Clean **layered architecture** with separation of concerns.  

---

## 📂 Project Structure  

```
task-management/
│── .mvn/                     # Maven wrapper files
│── src/
│   ├── main/
│   │   ├── java/com/chhabinath/task\_management/
│   │   │   ├── controller/     # Handles HTTP requests and responses
│   │   │   ├── dto/            # Data Transfer Objects
│   │   │   ├── model/          # Entity classes (database models)
│   │   │   ├── repository/     # Data access layer (JPA Repositories)
│   │   │   ├── service/        # Business logic layer
│   │   │   └── TaskManagementApplication.java # Main Spring Boot application
│   │   └── resources/
│   │       ├── static/         # CSS, JS, images
│   │       ├── templates/      # Thymeleaf HTML templates
│   │       └── application.properties # Project configuration
│   └── test/                   # Unit and integration tests
│── mvnw, mvnw\.cmd              # Maven wrapper scripts
│── pom.xml                     # Maven dependencies and build file
│── README.md                   # Project documentation

```

---

## ⚙️ How to Run Locally  

### Prerequisites
- **Java 17+**  
- **Maven 3.8+**  
- A relational database (H2/MySQL/PostgreSQL — configurable in `application.properties`)  
- Git  

### Steps
1. Clone the repository:  
```
   git clone https://github.com/your-username/task-management.git
   cd task-management
```

2. Build the project:

   ```
   mvn clean install
   ```
3. Run the application:

   ```
   mvn spring-boot:run
   ```
4. Open in browser:

   ```
   http://localhost:8080
   ```

---

## 🛠️ Common Challenges & Fixes

| Challenge                             | Cause                                                    | Fix                                                                           |
| ------------------------------------- | -------------------------------------------------------- | ----------------------------------------------------------------------------- |
| **Line ending (LF ↔ CRLF) warnings**  | Git on Windows converts line endings                     | Configure Git: `git config --global core.autocrlf true`                       |
| **Database connection errors**        | Incorrect DB URL/credentials in `application.properties` | Verify DB config and ensure the DB service is running                         |
| **Port already in use**               | Another service is using port `8080`                     | Run on a different port: add `server.port=9090` in `application.properties`   |
| **Thymeleaf templates not rendering** | Incorrect template mapping                               | Ensure controllers return the correct template name without `.html` extension |

---

## 🎯 Why This Project Matters

This project highlights:

* Strong **backend development skills** with Spring Boot.
* Ability to design and implement a **modular architecture**.
* Real-world problem solving with clear documentation.
* A recruiter-friendly showcase of **Java + Spring + MVC + Database** expertise.

---

## 📌 Future Enhancements

* JWT-based authentication & role-based access control.
* REST APIs for mobile integration.
* Advanced task filters, search, and priority levels.
* Docker containerization for deployment.

---

## 👨‍💻 Author

**Chhabinath Sahoo**

* Full Stack Java Developer | Spring Boot | React | SQL | Cloud Enthusiast
* [LinkedIn](https://linkedin.com/in/chhabinath-sahoo) | [GitHub](https://github.com/chhabinath)

---
