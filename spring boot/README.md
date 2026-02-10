# Spring Boot REST API Project

This is my Spring Boot assignment where I built six different REST APIs from scratch. It includes a library system, student registration, restaurant menus, e-commerce products, task management, and user profiles.

Basically, it's a bunch of endpoints that do different things. Each one works and can be tested right away! 

## What I Learned

Working on this project helped me understand:
- How REST APIs actually work
- GET, POST, PUT, DELETE - when to use each one
- HTTP status codes (200, 201, 404, etc.)
- How to structure API responses
- Search and filtering in queries
- Pagination for large datasets
- Error handling when things go wrong
- Spring Boot annotations and how they work

## How to Navigate This

- [Setup Instructions](#prerequisites--setup)
- [How the Project is Organized](#project-architecture)
- [Running It](#quick-start)
- [What Each API Does](#api-overview)
- [All the Endpoints](#detailed-endpoints)
- [Testing with curl](#copy--paste-your-way-to-testing-)
- [Features](#what-youll-learn-here-)
- [When Things Break](#error-handling--what-can-go-wrong)
- [Fixing Problems](#troubleshooting)
- [What Was Completed](#checklist-did-we-get-everything-)

## Prerequisites & Setup

You'll need:
- Java 17 or higher installed
- Maven (for building and running)
- A terminal/command prompt

Check if you have them:
```bash
java -version
mvn -version
```

If either command doesn't work, you need to install that tool.

## Project Architecture

### Design Pattern: MVC (Model-View-Controller)

This project uses the **MVC architecture** to separate concerns:

```
┌─────────────────────────────────────┐
│      HTTP Request/Response          │ (from client)
└──────────────┬──────────────────────┘
               │
        ┌──────▼──────┐
        │ Controller  │ (handles routing & HTTP)
        └──────┬──────┘
               │
        ┌──────▼──────┐
        │   Model     │ (data structure/business logic)
        └──────┬──────┘
               │
     ┌─────────▼─────────┐
     │   Data Storage    │ (mock in this project)
     └───────────────────┘
```

### Folder Structure

```
src/main/java/com/example/restapi/
├── RestApiApplication.java          # Main Spring Boot application
├── controller/                      # REST Controllers
│   ├── library/
│   │   └── BookController.java     # Question 1: Library Book Management
│   ├── student/
│   │   └── StudentController.java  # Question 2: Student Registration
│   ├── restaurant/
│   │   └── MenuController.java     # Question 3: Restaurant Menu
│   ├── ecommerce/
│   │   └── ProductController.java  # Question 4: E-Commerce Products
│   ├── task/
│   │   └── TaskController.java     # Question 5: Task Management
│   └── userprofile/
│       └── UserProfileController.java # Bonus: User Profile Management
└── model/                          # Data Models
    ├── library/
    │   └── Book.java
    ├── student/
    │   └── Student.java
    ├── restaurant/
    │   └── MenuItem.java
    ├── ecommerce/
    │   └── Product.java
    ├── task/
    │   └── Task.java
    └── userprofile/
        ├── UserProfile.java
        └── ApiResponse.java
```

## Quick Start 

**First-time setup (one-time only):**
```bash
# Navigate to project folder
cd "spring boot"

# Compile the project
mvn clean compile
```

**To run the application:**

Getting this running is super simple:

1. **Check Java**: Make sure you have Java 17 or higher installed
   ```bash
   java -version
   ```
2. **Start the app**: Run it with Maven
   ```bash
   mvn spring-boot:run
   ```
3. **You're live!**: The app opens on `http://localhost:8080` 

**Stop the app**: Press `Ctrl + C` in the terminal

## What Each API Does

| Name | Purpose | What You Can Do |
|------|---------|----------------|
| Books | Library system | Add books, search, delete |
| Students | Student info | Register, filter by major/GPA |
| Menu | Restaurant menu | Browse items, filter by category |
| Products | E-commerce store | Search products, check stock |
| Tasks | Task tracker | Create, update, mark complete |
| User Profiles | User management | Create users, activate/deactivate |

## Detailed Endpoints

## Testing Your APIs 
### Understanding Responses

**Success Response (200 OK):**
```json
{
  "id": 1,
  "title": "Example",
  "status": "active"
}
```

**Created Response (201 Created):**
Get this when you successfully POST a new resource. The response includes the created object.

**Not Found (404):**
```json
{
  "error": "Resource not found"
}
```

### Choose your testing method:
Want to see your APIs in action? You have a few options:
- **Postman**: Great GUI for testing (highly recommended for beginners!)
- **curl**: Command-line tool for the terminal ninjas 
- **Any HTTP Client**: Insomnia, Thunder Client, or your browser

Each question has its own path, so check the sections below to find what you need!

---

##  Question 1: Library Book Management API

Manage all your favorite books! Search by title, add new ones, or delete books you're done with.

### Base URL: `/api/books`

### Endpoints:

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| GET | `/api/books` | Get all books | 200 |
| GET | `/api/books/{id}` | Get book by ID | 200, 404 |
| GET | `/api/books/search?title={title}` | Search books by title | 200 |
| POST | `/api/books` | Add new book | 201 |
| DELETE | `/api/books/{id}` | Delete book by ID | 204, 404 |

### Sample Request/Response:

**GET /api/books**
```json
[
  {
    "id": 1,
    "title": "Clean Code",
    "author": "Robert Martin",
    "isbn": "978-0132350884",
    "publicationYear": 2008
  }
]
```

**POST /api/books**
```json
Request:
{
  "title": "New Book",
  "author": "Author Name",
  "isbn": "978-1234567890",
  "publicationYear": 2023
}

Response (201 Created):
{
  "id": 4,
  "title": "New Book",
  "author": "Author Name",
  "isbn": "978-1234567890",
  "publicationYear": 2023
}
```

---

##  Question 2: Student Registration API

A system for registering students and tracking their academic info. Filter by major, search by GPA, or get student details.

### Base URL: `/api/students`

### Endpoints:

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| GET | `/api/students` | Get all students | 200 |
| GET | `/api/students/{studentId}` | Get student by ID | 200, 404 |
| GET | `/api/students/major/{major}` | Get students by major | 200 |
| GET | `/api/students/filter?gpa={minGpa}` | Filter students by GPA | 200 |
| POST | `/api/students` | Register new student | 201 |
| PUT | `/api/students/{studentId}` | Update student info | 200, 404 |

### Sample Request/Response:

**GET /api/students/major/Computer Science**
```json
[
  {
    "studentId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@university.edu",
    "major": "Computer Science",
    "gpa": 3.8
  }
]
```

**GET /api/students/filter?gpa=3.5**
```json
[
  {
    "studentId": 1,
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@university.edu",
    "major": "Computer Science",
    "gpa": 3.8
  }
]
```

---

##  Question 3: Restaurant Menu API

Run a restaurant menu system where you can browse dishes, check availability, and search for your favorites by category.

### Base URL: `/api/menu`

### Endpoints:

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| GET | `/api/menu` | Get all menu items | 200 |
| GET | `/api/menu/{id}` | Get menu item by ID | 200, 404 |
| GET | `/api/menu/category/{category}` | Get items by category | 200 |
| GET | `/api/menu/available?available={true/false}` | Get available items | 200 |
| GET | `/api/menu/search?name={name}` | Search items by name | 200 |
| POST | `/api/menu` | Add new menu item | 201 |
| PUT | `/api/menu/{id}/availability` | Toggle availability | 200, 404 |
| DELETE | `/api/menu/{id}` | Remove menu item | 204, 404 |

### Sample Request/Response:

**GET /api/menu/category/Main Course**
```json
[
  {
    "id": 3,
    "name": "Grilled Salmon",
    "description": "Atlantic salmon with lemon butter sauce",
    "price": 18.99,
    "category": "Main Course",
    "available": true
  }
]
```

---

##  Question 4: E-Commerce Product API

Build an online store! Browse products with pagination, filter by price, search by keyword, and manage stock.

### Base URL: `/api/products`

### Endpoints:

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| GET | `/api/products?page={page}&limit={limit}` | Get all products with pagination | 200 |
| GET | `/api/products/{productId}` | Get product by ID | 200, 404 |
| GET | `/api/products/category/{category}` | Get products by category | 200 |
| GET | `/api/products/brand/{brand}` | Get products by brand | 200 |
| GET | `/api/products/search?keyword={keyword}` | Search products | 200 |
| GET | `/api/products/price-range?min={min}&max={max}` | Get products in price range | 200 |
| GET | `/api/products/in-stock` | Get in-stock products | 200 |
| POST | `/api/products` | Add new product | 201 |
| PUT | `/api/products/{productId}` | Update product | 200, 404 |
| PATCH | `/api/products/{productId}/stock?quantity={quantity}` | Update stock | 200, 404 |
| DELETE | `/api/products/{productId}` | Delete product | 204, 404 |

### Sample Request/Response:

**GET /api/products?page=0&limit=5**
```json
[
  {
    "productId": 1,
    "name": "Laptop Pro",
    "description": "High-performance laptop with 16GB RAM",
    "price": 1299.99,
    "category": "Electronics",
    "stockQuantity": 15,
    "brand": "TechBrand"
  }
]
```

---

## Question 5: Task Management API

Stay organized with a task system. Create tasks, set priorities, mark them complete, and filter by status.

### Base URL: `/api/tasks`

### Endpoints:

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| GET | `/api/tasks` | Get all tasks | 200 |
| GET | `/api/tasks/{taskId}` | Get task by ID | 200, 404 |
| GET | `/api/tasks/status?completed={true/false}` | Get tasks by status | 200 |
| GET | `/api/tasks/priority/{priority}` | Get tasks by priority | 200 |
| POST | `/api/tasks` | Create new task | 201 |
| PUT | `/api/tasks/{taskId}` | Update task | 200, 404 |
| PATCH | `/api/tasks/{taskId}/complete` | Mark task as completed | 200, 404 |
| DELETE | `/api/tasks/{taskId}` | Delete task | 204, 404 |

### Sample Request/Response:

**GET /api/tasks/status?completed=false**
```json
[
  {
    "taskId": 1,
    "title": "Complete project documentation",
    "description": "Write comprehensive documentation for the REST API project",
    "completed": false,
    "priority": "HIGH",
    "dueDate": "2024-02-10"
  }
]
```

---

##  Bonus: User Profile API

A bonus feature! Manage user profiles with activation/deactivation, search by username or country, and track user information.

### Base URL: `/api/userprofiles`

### Endpoints:

| Method | Endpoint | Description | Status Codes |
|--------|----------|-------------|--------------|
| GET | `/api/userprofiles` | Get all user profiles | 200 |
| GET | `/api/userprofiles/{userId}` | Get user profile by ID | 200, 404 |
| GET | `/api/userprofiles/search/username/{username}` | Search by username | 200 |
| GET | `/api/userprofiles/search/country/{country}` | Search by country | 200 |
| GET | `/api/userprofiles/search/age-range?min={min}&max={max}` | Search by age range | 200 |
| GET | `/api/userprofiles/active?active={true/false}` | Get active/inactive users | 200 |
| POST | `/api/userprofiles` | Create user profile | 201 |
| PUT | `/api/userprofiles/{userId}` | Update user profile | 200, 404 |
| PATCH | `/api/userprofiles/{userId}/activate` | Activate user | 200, 404 |
| PATCH | `/api/userprofiles/{userId}/deactivate` | Deactivate user | 200, 404 |
| DELETE | `/api/userprofiles/{userId}` | Delete user profile | 200, 404 |

### Sample Request/Response:

**GET /api/userprofiles**
```json
{
  "success": true,
  "message": "User profiles retrieved successfully",
  "data": [
    {
      "userId": 1,
      "username": "john_doe",
      "email": "john@example.com",
      "fullName": "John Doe",
      "age": 28,
      "country": "USA",
      "bio": "Software developer passionate about coding",
      "active": true
    }
  ]
}
```

---

## Features I Implemented

All the required endpoints work. Here's what's included:
- GET, POST, PUT, PATCH, DELETE methods
- HTTP status codes (200, 201, 204, 404)
- Sample data for testing
- Search and filtering on most endpoints
- Pagination for products
- Custom response formatting
- Proper error responses
- Clean, readable code

## How I Structured the Code

What makes an API good:
1. **Simple URLs**: Keep endpoints predictable like `/api/books`
2. **Right HTTP methods**: DELETE removes stuff, POST creates stuff, GET retrieves stuff
3. **Status codes**: Use 200, 201, 404, etc. correctly
4. **JSON format**: Make responses easy to parse
5. **Documentation**: Explain what each endpoint does
6. **Consistency**: Keep patterns the same across all endpoints

I tried to do all this stuff in my code. 

## Testing Commands

Just copy and paste. Make sure the app is running on `localhost:8080` first.

### Books API
```bash
curl -X GET http://localhost:8080/api/books
curl -X GET http://localhost:8080/api/books/1
curl -X GET "http://localhost:8080/api/books/search?title=clean"
curl -X POST http://localhost:8080/api/books -H "Content-Type: application/json" -d '{"title":"Test Book","author":"Test Author","isbn":"123-456","publicationYear":2023}'
curl -X DELETE http://localhost:8080/api/books/1
```

### Student API
```bash
curl -X GET http://localhost:8080/api/students
curl -X GET http://localhost:8080/api/students/major/Computer%20Science
curl -X GET "http://localhost:8080/api/students/filter?gpa=3.5"
```

### Menu API
```bash
curl -X GET http://localhost:8080/api/menu
curl -X GET http://localhost:8080/api/menu/category/Main%20Course
curl -X GET "http://localhost:8080/api/menu/available?available=true"
```

### Product API
```bash
curl -X GET http://localhost:8080/api/products
curl -X GET "http://localhost:8080/api/products?page=0&limit=5"
curl -X GET http://localhost:8080/api/products/category/Electronics
curl -X GET "http://localhost:8080/api/products/search?keyword=laptop"
```

### Task API
```bash
curl -X GET http://localhost:8080/api/tasks
curl -X GET "http://localhost:8080/api/tasks/status?completed=false"
curl -X GET http://localhost:8080/api/tasks/priority/HIGH
```

### User Profile API
```bash
curl -X GET http://localhost:8080/api/userprofiles
curl -X GET http://localhost:8080/api/userprofiles/search/country/USA
curl -X GET "http://localhost:8080/api/userprofiles/search/age-range?minAge=25&maxAge=30"
```

## When Errors Happen

**404 - Not found**
You asked for something that doesn't exist. Double-check the ID.
```bash
curl -X GET http://localhost:8080/api/books/999
```

**400 - Bad request**
You didn't send the right data or a required field is missing.
```bash
curl -X POST http://localhost:8080/api/books -H "Content-Type: application/json" -d '{}'
```

My code checks if resources exist before responding. If not found, it returns 404.

## Fixing Problems

**Port 8080 already in use?**
Something else is running on it. Either close it or use a different port:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

**Don't have Java 17?**
Check your version with `java -version`. If it's older, install JDK 17+.

**Maven not installed?**
Install it and make sure it's in your system PATH.

**Getting 404 for endpoints?**
Make sure you're using the right URL including the `/api/` part.

**Connection refused?**
The app's not running. Start it with `mvn spring-boot:run` and wait for it to load.




 


