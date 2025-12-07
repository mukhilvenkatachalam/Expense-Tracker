# 📊 Expense Tracker — Full Stack Web Application

```
A simple and interactive Expense Tracker built using Spring Boot, HTML, CSS, and JavaScript.
The application allows users to add expenses, view all entries, calculate monthly totals, delete expenses, and visualize spending through beautiful charts.

This project is perfect for beginners exploring full-stack development, REST APIs, and frontend integration with Spring Boot.

```

# 🚀 Features

```
🔹 Expense Management

- Add expense (title, category, amount, date)
- View all expenses in a clean responsive list
- Delete expense with one click

🔹 Monthly Insights

- Pick any month and instantly get the total spending
- Visual spending analysis using Chart.js bar chart

🔹 Backend (Spring Boot)

- Clean Controller → Service → Repository architecture
- JPA-based data storage using MySQL
- API integration using JavaScript fetch()

🔹 Frontend (HTML/CSS/JavaScript)

- Simple, responsive interface
- Dynamic DOM updates
- Automatic chart updates

```

# 🛠️ Tech Stack

```
- Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Maven
- Frontend
- HTML
- CSS
- JavaScript
- Chart.js

```

# 📂 Project Structure

```
ExpenseTracker/
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── README.md
│
├── src/
│   ├── main/
│   │   ├── java/com/example/ExpenseTracker/
│   │   │    ├── ExpenseTrackerApplication.java
│   │   │    ├── Controller/
│   │   │    │     └── ExpenseController.java
│   │   │    ├── Service/
│   │   │    │     └── ExpenseService.java
│   │   │    ├── Repository/
│   │   │    │     └── ExpenseRepository.java
│   │   │    └── Model/
│   │   │          └── Expense.java
│   │   │
│   │   └── resources/
│   │        ├── application.properties
│   │        └── static/
│   │              └── index.html
│   │
│   └── test/ (optional)
│
└── .gitignore
```

# ⚙️ How to Run the Project


1️⃣ Clone the Repository
```
git clone https://github.com/your-username/ExpenseTracker.git
cd ExpenseTracker
```

2️⃣ Configure Database
Create a MySQL database:
```
CREATE DATABASE expensetracker;
```
Update *src/main/resources/application.properties*:
```
spring.datasource.url=jdbc:mysql://localhost:3306/expensetracker
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

3️⃣ Run the Backend
For Windows:
```
mvnw.cmd spring-boot:run
```
For Mac/Linux:
```
./mvnw spring-boot:run
```

4️⃣ Open the UI
Visit:
```
👉 http://localhost:8080/index.html
```

---

#📡 API Endpoints
```
| Method | Endpoint                                         | Description             |
| ------ | ------------------------------------------------ | ----------------------- |
| GET    | `/api/expenses`                                  | Get all expenses        |
| POST   | `/api/expenses`                                  | Add new expense         |
| DELETE | `/api/expenses/{id}`                             | Delete expense by ID    |
| GET    | `/api/expenses/monthly-total?month=MM&year=YYYY` | Calculate monthly total |
```

#❤️ Author
```
MUKHIL V
CSE Student | Java Developer | Spring Boot Enthusiast
```
