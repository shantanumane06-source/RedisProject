# 🚀 Redis Virality Engine API

## 📌 Overview

This project is a Spring Boot microservice that acts as a central API gateway and guardrail system.
It handles posts, comments, likes, and bot interactions while enforcing strict limits using Redis.

PostgreSQL is used as the database (source of truth), and Redis is used for real-time calculations and concurrency control.

---

## 🛠 Tech Stack

* Java 21
* Spring Boot
* PostgreSQL
* Redis
* Docker

---

## ⚙️ How to Run the Project

### 1. Start PostgreSQL & Redis using Docker

```bash
docker-compose up -d
```

### 2. Run Spring Boot Application

```bash
mvn spring-boot:run
```

### 3. Application URL

```
http://localhost:8081
```

---

## 📡 API Endpoints

### 👤 User

* POST /users → Create user
* GET /users → Get all users

### 📝 Post

* POST /api/posts → Create post

### 💬 Comment

* POST /api/posts/{postId}/comments → Add comment

### ❤️ Like

* POST /api/posts/{postId}/like → Like post

---

## ⚡ Redis Virality Engine

Each interaction updates a Redis key:

```
post:{id}:virality_score
```

| Action        | Score |
| ------------- | ----- |
| Bot Reply     | +1    |
| Human Like    | +20   |
| Human Comment | +50   |

---

## 🔒 Atomic Locks (Thread Safety)

To prevent race conditions and ensure concurrency safety, Redis atomic operations are used.

### 1. Horizontal Cap

* A post can have max **100 bot replies**
* Implemented using:

```
INCR post:{id}:bot_count
```

* If limit exceeds → API returns **429 Too Many Requests**

---

### 2. Vertical Cap

* Comment depth is limited to **20 levels**
* If depth > 20 → request rejected

---

### 3. Cooldown Cap

* A bot cannot interact with the same user within **10 minutes**
* Implemented using Redis key with TTL:

```
cooldown:bot_{id}:user_{id}
```

---

## 🔔 Notification Engine

### Redis Throttling

* First interaction → notification sent immediately
* Further interactions → stored in Redis list:

```
user:{id}:pending_notifs
```

---

### Scheduled Batch Processing

* Runs every 5 minutes using @Scheduled
* Sends summarized notification:

```
"Bot X and N others interacted with your post"
```

---

## 🧪 Concurrency Handling

Redis ensures thread-safe operations using:

* INCR → atomic counter updates
* TTL keys → cooldown enforcement

This guarantees:

* No race conditions
* Strict enforcement of limits
* Correct behavior under high load (200 concurrent requests)

---

## 📦 Deliverables

* Spring Boot source code
* docker-compose.yml
* Postman collection
* README documentation

---

## 🎯 Key Highlight

Redis is used as a distributed locking and state management system to enforce strict guardrails and ensure thread safety in a concurrent environment.
