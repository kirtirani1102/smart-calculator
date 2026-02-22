# 🧮 Smart Calculator

A full-stack **Smart Calculator** application built with **Spring Boot** on the backend and **HTML, CSS, JavaScript** on the frontend. It supports basic arithmetic and scientific operations via a clean RESTful API and a responsive, modern UI.

---

## 📌 Table of Contents

- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [API Reference](#-api-reference)
- [Getting Started](#-getting-started)
- [Screenshots](#-screenshots)
- [Future Enhancements](#-future-enhancements)
- [Author](#-author)

---

## ✨ Features

### 🔢 Basic Operations
| Operation | Endpoint |
|-----------|----------|
| Addition | `GET /api/add` |
| Subtraction | `GET /api/subtract` |
| Multiplication | `GET /api/multiply` |
| Division | `GET /api/divide` |

### 📐 Scientific Operations
| Operation | Endpoint |
|-----------|----------|
| Square Root | `GET /api/sqrt` |
| Power | `GET /api/power` |
| Sine | `GET /api/sin` |
| Cosine | `GET /api/cos` |
| Tangent | `GET /api/tan` |

### 🎨 Frontend
- Responsive grid layout
- Modern, clean UI design
- Interactive button feedback
- Real-time display panel

### ⚙️ Backend
- RESTful API with Spring Boot
- MVC architecture (Controller + Service layers)
- Exception handling (e.g., divide-by-zero)
- Modular package structure

---

## 🛠 Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java, Spring Boot |
| Frontend | HTML, CSS, JavaScript |
| Build Tool | Maven |
| Version Control | Git & GitHub |

---

## 📂 Project Structure

```
calculator/
├── src/
│   └── main/
│       ├── java/
│       │   └── com.example.calculator/
│       │       ├── controller/
│       │       │   └── CalculatorController.java
│       │       ├── service/
│       │       │   └── CalculatorService.java
│       │       └── CalculatorApplication.java
│       └── resources/
│           ├── static/
│           │   └── index.html
│           └── application.properties
└── pom.xml
```

---

## 🌐 API Reference

All endpoints accept query parameters and return a numeric result.

### Basic Operations

```http
GET /api/add?a=5&b=3
GET /api/subtract?a=10&b=4
GET /api/multiply?a=6&b=7
GET /api/divide?a=20&b=5
```

**Example Response:**
```json
8.0
```

### Scientific Operations

```http
GET /api/sqrt?value=16
GET /api/power?base=2&exponent=8
GET /api/sin?angle=90
GET /api/cos?angle=0
GET /api/tan?angle=45
```

> ⚠️ Dividing by zero returns a descriptive error message instead of crashing.

---

## 🚀 Getting Started

### Prerequisites

- Java 17+
- Maven 3.6+
- IntelliJ IDEA (or any Java IDE)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/your-username/smart-calculator.git
   cd smart-calculator
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```
   Or open `CalculatorApplication.java` in IntelliJ and click **Run**.

4. **Open in your browser**
   ```
   http://localhost:8080
   ```

---

## 📸 Screenshot

> <img width="629" height="762" alt="Screenshot 2026-02-23 005238" src="https://github.com/user-attachments/assets/fb122f2f-cf4c-4cf8-9f3d-b6c42e9bf03a" />


---

## 🔮 Future Enhancements

- [ ] Calculation history with database storage
- [ ] User authentication & personalized history
- [ ] Live currency conversion
- [ ] Dark / Light mode toggle
- [ ] Cloud deployment (Render / Railway)

---

## 👩‍💻 Author

**Kirti**

[![GitHub](https://img.shields.io/badge/GitHub-kirtirani1102-181717?style=flat&logo=github)](https://github.com/kirtirani1102)

---
