#Customer-Rewards-App

A Spring Boot REST API that calculates customer reward points based on their purchase transactions.
The project uses Spring Boot, Spring Data JPA, and H2 Database for simplicity, with RESTful APIs for creating transactions and retrieving rewards.

Features :
1.Add one or multiple transactions for customers.
2.Calculate reward points per month and total.
3.REST API with JSON responses.
4.Exception handling with meaningful response messages.
5.H2 in-memory database for quick setup.

Technology Stack:
Java 17,
Spring Boot 3,
Spring Data JPA,
H2 Database (in-memory, for testing),
Maven (build tool),

Reward Points Logic:
1 point for every dollar spent over $50.
2 points for every dollar spent over $100.
Example:
Purchase of $120 = 90 points
(50–100 → 50 points, over 100 → 20 × 2 = 40 points, total 90).

API Endpoints:
1. Add Transactions
POST: /api/rewards/transactions
Request Body:
[
{ "customerId": "C001", "amount": 120, "date": "2025-08-01" },
  { "customerId": "C001", "amount": 75, "date": "2025-08-10" }
]
Response (201):
    {
      "id": 1,
      "customerId": "C001",
      "amount": 120,
      "date": "2025-08-01"
    },
    {
      "id": 2,
      "customerId": "C001",
      "amount": 75,
      "date": "2025-08-10"
    }
  ]

2.Get Rewards
GET: /api/rewards/{customerId}
Ex: GET /api/rewards/C001
Response (200):
{
    "customerId": "C001",
    "monthlyPoints": {
        "AUGUST": 115
    },
    "totalPoints": 115
}

H2 Database Console:
You can access the H2 web console at: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:rewardsdb
Username: srikanth
Password: 

------------------------------------------------
1. Test Data for POST /api/rewards/transactions:
   [
  { "customerId": "C001", "amount": 120, "date": "2025-08-01" },
  { "customerId": "C001", "amount": 75,  "date": "2025-08-10" },
  { "customerId": "C002", "amount": 200, "date": "2025-07-15" },
  { "customerId": "C002", "amount": 50,  "date": "2025-07-20" },
  { "customerId": "C003", "amount": 95,  "date": "2025-06-12" },
  { "customerId": "C003", "amount": 130, "date": "2025-06-18" }
]

2.Expected Reward Points Calculation:
C001
120 → 90 points
75 → 25 points
Total: 115 points (all in August)

C002
200 → 250 points
50 → 0 points
Total: 250 points (all in July)

C003
95 → 45 points
130 → 110 points
Total: 155 points (all in June)

3.Sample GET requests: 
After posting the data, you can test:

GET http://localhost:8080/api/rewards/C001
GET http://localhost:8080/api/rewards/C002
GET http://localhost:8080/api/rewards/C003
