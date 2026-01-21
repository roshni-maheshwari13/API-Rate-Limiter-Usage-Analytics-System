# API Rate Limiter & Usage Analytics System (RateGuard)

A backend-focused system built to control API traffic using rate limiting and provide real-time usage analytics.  
Designed to simulate real-world API behavior with plan-based access control (FREE / PRO).

---

## 🚀 Features

- JWT-based authentication
- API key generation & validation
- Redis-based rate limiting
- Plan-based request limits (FREE / PRO)
- Automatic request blocking after limit exceeds
- Real-time usage analytics
- Daily & last 7 days request statistics
- Centralized exception handling

---

## 🛠 Tech Stack

- **Language:** Java  
- **Framework:** Spring Boot  
- **Security:** Spring Security, JWT  
- **Rate Limiting:** Redis  
- **Database:** MySQL  
- **ORM:** JPA / Hibernate  
- **API Style:** REST APIs  
- **Tools:** Postman, Git  

---

## 🧠 System Flow

1. User logs in using email & password  
2. JWT token is generated  
3. User generates an API key  
4. Every API request requires:
   - `Authorization: Bearer <JWT>`
   - `x-api-key: <API_KEY>`
5. Redis tracks request count per API key
6. Requests are blocked when limit exceeds
7. All requests are stored in MySQL for analytics

---

## 📊 Rate Limiting Logic

| Plan | Requests | Time Window |
|-----|---------|-------------|
| FREE | 10 | 60 seconds |
| PRO | Higher limit | 60 seconds |

Blocked requests return:
```json
{
  "error": "Rate limit exceeded",
  "plan": "FREE",
  "message": "Upgrade to PRO for higher limits"
}


Analytics APIs
Summary Analytics
GET /analytics/summary

Daily Usage
GET /analytics/daily

Last 7 Days Usage
GET /analytics/last-7-days

Protected APIs Example
GET /test
Headers:
Authorization: Bearer <JWT_TOKEN>
x-api-key: <API_KEY>
