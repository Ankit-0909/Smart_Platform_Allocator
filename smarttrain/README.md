# Smart Train Platform Allocation System

A real-time railway platform management system that automatically assigns platforms to trains and smartly handles delays by cancelling lower-priority trains to give way to important ones (like Rajdhani, Vande Bharat).

### Problem It Solves
In Indian Railways, when a train gets delayed, the platform stays blocked by a less important train → chain delay, confusion, angry passengers.  
This system removes manual work and does everything automatically and instantly.

### Key Features
- Automatic platform allocation based on arrival time and priority
- Smart cancellation & re-allocation when a high-priority train is delayed
- Real-time live updates on dashboard using WebSocket (no refresh needed)
- Full audit log – every allocation/cancellation is recorded with reason and timestamp
- Role-based login (Admin & Manager)
- Clean and responsive UI

### Tech Stack
- Backend: Spring Boot (Java)
- Database: MySQL
- Frontend: Thymeleaf + HTML/CSS/JavaScript
- Real-time: Spring WebSocket + STOMP
- Security: Spring Security (BCrypt passwords)
- Build Tool: Maven

### How to Run (Super Easy)

1. Make sure MySQL is running on your system
2. Create a database named `smart_train_db`
3. Clone this repo
   ```bash
   git clone https://github.com/your-username/Smart_Platform_Allocator.git
