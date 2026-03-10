# 🌈 MoodBoard – Full Stack Mental Wellness App

MoodBoard is a full stack mental wellness web application that helps users track their daily moods, share thoughts with a community, and maintain a private journal — all in one place.

---

## ✨ Features

- 🔐 **JWT Authentication** – Secure user registration and login
- 😊 **Mood Check-ins** – Log your daily mood from 6 mood types (Happy, Sad, Anxious, Calm, Angry, Excited) with optional notes
- 🌍 **Community Posts** – Share thoughts anonymously with mood tags, like and comment on posts
- 📔 **Private Journal** – Full CRUD journal with search functionality
- 🎨 **Beautiful UI** – Consistent purple gradient theme across all pages

---

## 🛠️ Tech Stack

### Frontend
| Technology | Purpose |
|---|---|
| React.js | UI Framework |
| React Router | Client-side routing |
| Context API | State management / Auth |
| CSS | Styling with gradient UI |

### Backend
| Technology | Purpose |
|---|---|
| Java | Core programming language |
| Spring Boot | Backend framework |
| Spring Data JPA | Data access layer |
| Hibernate | ORM |
| Spring Security + JWT | Authentication & Authorization |
| Java Mail Sender | Email notifications |

### Database
| Technology | Purpose |
|---|---|
| MySQL | Relational database |

### Tools
| Tool | Purpose |
|---|---|
| Maven | Build & dependency management |
| Git & GitHub | Version control |
| Postman | API testing |
| VS Code | Frontend development |
| IntelliJ / Eclipse | Backend development |

---

## 🗄️ Database Schema

```
User       → id, username, email, password, createdAt
MoodEntry  → id, userId, moodType, note, createdAt
Post       → id, userId, content, moodTag, isAnonymous, likesCount, createdAt
Comment    → id, postId, userId, content, createdAt
Journal    → id, userId, title, content, moodTag, createdAt, updatedAt
```

---

## 🏗️ Architecture

```
Frontend (React.js)
        ↓  REST API calls
Backend (Spring Boot)
   ├── Controller Layer  →  REST Endpoints
   ├── Service Layer     →  Business Logic
   ├── Repository Layer  →  Spring Data JPA
        ↓
   MySQL Database
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Node.js 18+
- MySQL 8+
- Maven

---

### Backend Setup

1. Clone the repository
```bash
git clone https://github.com/keerthiD7/moodboard-backend.git
cd moodboard-backend
```

2. Configure MySQL database in `src/main/resources/application.properties`
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/moodboard
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

3. Run the backend
```bash
mvn spring-boot:run
```

Backend runs on: `http://localhost:8080`

---

### Frontend Setup

1. Clone the repository
```bash
git clone https://github.com/keerthiD7/moodboard.git
cd moodboard-frontend
```

2. Install dependencies
```bash
npm install
```

3. Start the app
```bash
npm start
```

Frontend runs on: `http://localhost:3000`

---

## 📡 API Endpoints

### Auth
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register new user |
| POST | `/api/auth/login` | Login and get JWT token |

### Mood
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/mood` | Log a mood entry |
| GET | `/api/mood` | Get all mood entries for user |

### Community Posts
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/posts` | Get all posts |
| POST | `/api/posts` | Create a new post |
| POST | `/api/posts/{id}/like` | Like a post |
| POST | `/api/posts/{id}/comments` | Add a comment |

### Journal
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/journal` | Get all journal entries |
| POST | `/api/journal` | Create journal entry |
| PUT | `/api/journal/{id}` | Update journal entry |
| DELETE | `/api/journal/{id}` | Delete journal entry |

---

## 📸 Pages

- **Login / Register** – JWT based authentication
- **Home** – Daily mood check-in with 6 mood types
- **Community** – Anonymous posts, likes, comments
- **Journal** – Private journal with search and CRUD

---

## 👩‍💻 Developer

**Nagakeerthi Darsi**
- GitHub: [github.com/keerthiD7](https://github.com/keerthiD7)
- LinkedIn: [linkedin.com/in/nagakeerthi-darsi](https://www.linkedin.com/in/nagakeerthi-darsi-5644b4285/)
- Email: keerthidarsi04@gmail.com

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
