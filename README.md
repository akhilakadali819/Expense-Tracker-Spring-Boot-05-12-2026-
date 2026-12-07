💰 Personal Expense Tracker
Full Stack Application using Spring Boot + React + MySQL
📌 Project Overview
The Personal Expense Tracker is a full-stack web application developed using Spring Boot, React.js and MySQL.

This application helps users manage their daily expenses by allowing them to add, view, update, delete and categorize their expenses.

The application provides REST APIs using Spring Boot, Spring Data JPA and Hibernate. React.js is used to develop the user interface and communicate with backend REST APIs.

🚀 Technologies Used
Backend
Java
Spring Boot
Spring Web
Spring Data JPA
Hibernate
RESTful APIs
Maven
Frontend
React.js
JavaScript
HTML5
CSS3
Axios
Bootstrap
Database
MySQL
Development Tools
Eclipse / IntelliJ IDEA
Visual Studio Code
MySQL Workbench
Postman
Git & GitHub
✨ Key Features
Add new expenses.
View all expenses.
View expense details using Expense ID.
Update existing expenses.
Delete expenses.
Search expenses based on category.
Maintain expense descriptions.
Track expenses based on payment modes.
Store merchant and location details.
Maintain expense dates and amounts.
📋 Expense Properties
Property	Data Type	Description
expenseId	Long	Unique Expense ID
title	String	Expense Title
description	String	Expense Description
amount	BigDecimal	Expense Amount
category	String	Expense Category
paymentMode	String	Payment Method
expenseDate	LocalDate	Expense Date
merchantName	String	Merchant Name
location	String	Expense Location
🔗 REST API Endpoints
Base URL: http://localhost:9999/expense

HTTP Method	Endpoint	Description
POST	/create	Create New Expense
GET	/getExpenses	Get All Expenses
GET	/getExpense/{expenseId}	Get Expense By ID
GET	/getExpense/cat/{category}	Get Expenses By Category
PUT	/update/{expenseId}	Update Expense
DELETE	/del/{expenseId}	Delete Expense
GET	/hello	Test API
📦 Sample JSON Request
POST – /expense/create

{
  "title": "Grocery Shopping",
  "description": "Monthly grocery purchase",
  "amount": 2500.00,
  "category": "Food",
  "paymentMode": "UPI",
  "expenseDate": "2026-12-05",
  "merchantName": "DMart",
  "location": "Hyderabad"
}
🏗️ Backend Architecture
The application follows a layered architecture.

React Frontend
      |
      | HTTP Requests (Axios)
      |
Spring Boot REST Controller
      |
      |
Service Layer
      |
      |
Repository Layer
      |
      |
Hibernate / JPA
      |
      |
MySQL Database
Backend Package Structure
com.vcube.expensetracker
       |
       |-- controller
       |      |-- ExpenseController.java
       |
       |-- service
       |      |-- ExpenseTrackerService.java
       |
       |-- repository
       |      |-- ExpenseTrackerRepository.java
       |
       |-- model
       |      |-- ExpenseTracker.java
       |
       |-- ExpenseTrackerApplication.java
⚙️ Backend Setup Instructions
Step 1: Clone the repository.

git clone <your-github-repository-url>
Step 2: Open the backend project in Eclipse or IntelliJ IDEA.

Step 3: Configure MySQL database properties in application.properties.

Step 4: Update the database name, username and password.

Step 5: Run the Spring Boot application.

Backend URL:

http://localhost:9999

⚛️ Frontend Setup Instructions
Step 1: Navigate to the React project directory.

Step 2: Install dependencies.

npm install
Step 3: Start the React application.

npm start
The React application will run at:

http://localhost:3000

Configure Axios to communicate with the Spring Boot backend running on port 9999. Enable CORS on the backend for the frontend origin.

🧪 API Testing
Use Postman to test all REST API operations.

Test the following:

Create Expense
Retrieve All Expenses
Retrieve Expense By ID
Retrieve Expenses By Category
Update Expense
Delete Expense
🎯 Learning Outcomes
By developing this project, developers can understand:

Spring Boot REST API development.
Layered architecture.
Dependency Injection.
Spring Data JPA and Hibernate.
CRUD operations.
MySQL database integration.
React.js frontend integration.
Axios API communication.
HTTP methods and status codes.
Full Stack Application Development.
🔮 Future Enhancements
User Registration and Login.
Spring Security with JWT Authentication.
Monthly and Yearly Expense Reports.
Expense Category-wise Analysis.
Dashboard with Charts.
Pagination and Sorting.
Search by Date Range.
Budget Management.
Export Expense Reports to PDF and Excel.
👨‍💻 Author
Srikanth – VCube Software Solutions

Java Full Stack Developer & Trainer

14 Years of IT Experience

Java | Spring Boot | Microservices | React | MySQL | Gen AI

⭐ If you find this project useful, don't forget to star the repository!

Happy Coding! 🚀
