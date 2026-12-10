🎬 BookMyShow – Movie Ticket Booking REST API

📌 Project Overview

BookMyShow is a backend REST API application developed using Java and Spring Boot.

The application provides APIs for movie management and movie ticket booking. It also validates seat availability and calculates the total booking amount.

---

🛠️ Technologies Used

- ☕ Java
- 🌱 Spring Boot
- 🔗 Spring Data JPA
- 🔄 Hibernate
- 🗄️ MySQL
- 🌐 REST API
- 🧪 Postman
- 💻 Eclipse

---

📂 Project Structure

com.project.bookmyshow
│
├── controller
├── dto
├── entity
├── exception
├── repository
├── service
└── BookmyshowApplication

The project follows a layered architecture:

Client / Postman
       ↓
   Controller
       ↓
     Service
       ↓
   Repository
       ↓
     MySQL

---

✨ Features

🎬 Movie Management

- Add a movie
- Get all movies
- Get movie by ID
- Update movie details
- Delete a movie

🎟️ Ticket Booking

- Book movie tickets
- Check available seats
- Validate ticket quantity
- Calculate total booking amount
- Update available seats after booking

---

🔗 API Endpoints

Method| Endpoint| Description
POST| "/movies"| Add a new movie
GET| "/movies"| Get all movies
GET| "/movies/{id}"| Get movie by ID
PUT| "/movies/{id}"| Update movie
DELETE| "/movies/{id}"| Delete movie
POST| "/bookings"| Book movie tickets

---

🧪 API Testing with Postman

All REST APIs were tested using Postman.

🎟️ Booking Request

{
  "customerName": "Siri",
  "movieId": 2,
  "tickets": 2
}

💰 Booking Result

For a movie with a price of ₹300:

300 × 2 tickets = ₹600

The application validates seat availability and updates the available seats after successful booking.

---

🗄️ Database

The application uses MySQL for storing movie and booking information.

Main tables:

- "movies"
- "bookings"

---

📸 Project Screenshots

Project Structure

Add your project structure screenshot here.

Postman – Ticket Booking

Add your successful booking screenshot here.

Postman – Get All Movies

Add your GET movies screenshot here.

---

📚 What I Learned

Through this project, I gained practical understanding of:

- REST API development
- Spring Boot application structure
- Layered architecture
- Controller → Service → Repository flow
- Spring Data JPA
- Hibernate
- MySQL database integration
- Business logic implementation
- API testing using Postman

---

🚀 Future Improvements

- User authentication and authorization
- Global exception handling
- Movie search and filtering
- Payment integration
- Frontend integration
