# Quiz-App

# 📝 Quiz App (Spring Boot + H2)

A simple **Quiz Application** built with **Spring Boot**, **Spring Data JPA**, and **H2 in-memory database**.  
It allows you to:
- Create quizzes with questions
- Fetch quizzes (without revealing correct answers)
- Submit answers and get a score

---

## 🚀 Getting Started

### 1. Clone & Run
```bash
git clone https://github.com/yourusername/quiz-app.git
cd quiz-app
mvn spring-boot:run


2. H2 Database

Access in browser:
👉 http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:quizdb

Username: sa

Password: (leave empty)

📌 API Endpoints
1️⃣ Create a Quiz

POST /api/quizzes

{
  "title": "Java Basics",
  "questions": [
    {
      "text": "What is JVM?",
      "correctAnswer": "Java Virtual Machine",
      "options": ["Java Very Much", "Java Virtual Machine", "Just Virtual Module"]
    },
    {
      "text": "Which keyword is used to inherit a class?",
      "correctAnswer": "extends",
      "options": ["super", "this", "extends", "import"]
    }
  ]
}


Response

{
  "id": 1,
  "title": "Java Basics",
  "questions": [
    {
      "id": 1,
      "text": "What is JVM?",
      "correctAnswer": "Java Virtual Machine",
      "options": ["Java Very Much", "Java Virtual Machine", "Just Virtual Module"]
    },
    {
      "id": 2,
      "text": "Which keyword is used to inherit a class?",
      "correctAnswer": "extends",
      "options": ["super", "this", "extends", "import"]
    }
  ]
}


2️⃣ Get a Quiz (without answers)

GET /api/quizzes/{id}

Response

{
  "id": 1,
  "title": "Java Basics",
  "questions": [
    {
      "id": 1,
      "text": "What is JVM?",
      "options": ["Java Very Much", "Java Virtual Machine", "Just Virtual Module"]
    },
    {
      "id": 2,
      "text": "Which keyword is used to inherit a class?",
      "options": ["super", "this", "extends", "import"]
    }
  ]
}


3️⃣ Submit Answers & Get Score

POST /api/quizzes/submit

Request Body

{
  "quizId": 1,
  "answers": {
    "1": "Java Virtual Machine",
    "2": "extends"
  }
}

Response

{
  "totalQuestions": 2,
  "correctAnswers": 2,
  "scorePercentage": 100.0
}


