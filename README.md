# AuthShield – Secure Payment Authentication API  
A backend project built with **Java | Spring Boot | Spring Security | H2 Database | REST APIs**, simulating a secure payment authentication workflow.

This project demonstrates:
- User registration & password encryption  
- Simple authentication flow  
- Transaction processing  
- Basic fraud detection rule  
- Layered backend architecture (Controller → Service → Repository → Entity)  
- H2 in-memory database  
- Swagger API documentation (in progress)

---

## 🚀 Features Implemented

### ✅ User Module
- `/api/users/register`  
- Password encryption using Spring Security  
- Validations & custom exceptions  

### ✅ Authentication Module
- `/api/auth/login`  
- Basic authentication flow (security config still evolving)  

### ✅ Transactions Module
- `/api/transaction/pay`  
- `/api/transaction/history`  
- Transaction flagging for suspicious payments (e.g., amount > 10000)

### 🛢 Database
- H2 in-memory DB  
- Auto-schema creation with JPA

### 📘 API Documentation
- Swagger UI integrated  
- Final configuration in progress  

---

## 📦 Tech Stack

- **Java 17**
- **Spring Boot 3**
- **Spring Web**
- **Spring Security**
- **Spring Data JPA**
- **H2 Database**
- **OpenAPI/Swagger (springdoc-openapi)**  
- **Maven**

---

## 📂 Project Structure


```
src/
└── main/
├── java/com/authshield/AuthShield/
│ ├── controller/
│ ├── service/
│ ├── repository/
│ ├── model/
│ ├── security/
│ └── AuthShieldApplication.java
└── resources/
├── application.properties
 pom.xml
 README.md
```

---

## ▶️ How to Run

### 1️⃣ Install Java 17  
(Required for Spring Boot 3)

### 2️⃣ Install Maven  
Check:
```
mvn -v
```
### 3️⃣ Run the project  
```
mvn clean spring-boot:run
```


### 4️⃣ Open H2 DB console  

http://localhost:8080/h2-console  

JDBC URL:
```
jdbc:h2:mem:testdb
```

### 5️⃣ Swagger UI  
(If enabled)  

```
http://localhost:8080/swagger-ui.html
```

---

## 🛠 TODO / In Progress

- Complete Swagger configuration  
- Add JWT-based authentication  
- Add transaction categories  
- Add unit tests  
- Deploy to cloud (Render / Railway)  

---

## 🤝 Contributions
This is an **in-progress** backend learning project.  
Feel free to open issues or suggestions.

---

## 📄 License
MIT License  
