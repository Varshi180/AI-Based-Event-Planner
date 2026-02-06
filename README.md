# EventMate 🎉
### AI-Integrated Event Management Platform

EventMate is a comprehensive full-stack event management system built with Spring Boot that streamlines the entire event planning process from booking to completion. The platform combines modern web technologies with AI-powered recommendations to deliver an intelligent and user-friendly event management experience.

## 🚀 Features

### Customer Features
- **User Authentication & Authorization** - Secure login/registration with role-based access control
- **Event Booking System** - Intuitive multi-step booking process with real-time validation
- **AI-Powered Suggestions** - Intelligent event recommendations based on user preferences
- **Payment Integration** - Secure payment processing with transaction management
- **Event Timeline** - Visual timeline tracking for event progress and milestones
- **Review System** - Customer feedback and rating system for completed events
- **Profile Management** - User profile customization and account settings
- **Help Desk** - Real-time enquiry system with admin response tracking

### Admin Features
- **Admin Dashboard** - Comprehensive analytics and system overview
- **Event Management** - Approve, reject, and manage customer bookings
- **Venue Availability** - Dynamic venue scheduling and availability tracking
- **Payment Monitoring** - Transaction tracking and payment status management
- **Customer Reviews** - Review moderation and response system
- **Analytics Dashboard** - Data-driven insights and reporting
- **User Management** - Customer account oversight and support

### Technical Features
- **Responsive Design** - Mobile-first approach with modern CSS Grid/Flexbox
- **Dark Mode Toggle** - User preference-based theme switching
- **Real-time Notifications** - Automated email notifications for booking updates
- **RESTful APIs** - Clean API architecture for frontend-backend communication
- **Database Integration** - Robust MySQL integration with JPA/Hibernate
- **Security** - Spring Security implementation with BCrypt password hashing

## 🛠️ Technology Stack

### Backend
- **Java 17** - Core programming language
- **Spring Boot 3.2.5** - Application framework
- **Spring Security** - Authentication and authorization
- **Spring Data JPA** - Data persistence layer
- **Hibernate** - ORM framework
- **MySQL** - Primary database
- **Maven** - Dependency management

### Frontend
- **Thymeleaf** - Server-side templating engine
- **HTML5** - Markup language
- **CSS3** - Styling with Grid/Flexbox
- **JavaScript** - Client-side interactivity
- **Bootstrap** - UI component framework

### Integration & Tools
- **REST APIs** - Service communication
- **Email Services** - Automated notifications
- **Payment Gateway** - Secure transaction processing
- **Git** - Version control
- **IntelliJ IDEA** - Development environment

## 📁 Project Structure

```
eventplanner/
├── src/
│   ├── main/
│   │   ├── java/com/eventplanner/eventplanner/
│   │   │   ├── controller/          # REST Controllers
│   │   │   ├── service/             # Business Logic Layer
│   │   │   ├── model/               # Entity Classes
│   │   │   ├── repository/          # Data Access Layer
│   │   │   ├── config/              # Configuration Classes
│   │   │   └── util/                # Utility Classes
│   │   └── resources/
│   │       ├── templates/           # Thymeleaf Templates
│   │       ├── static/              # CSS, JS, Images
│   │       └── application.properties
│   └── test/                        # Unit Tests
├── target/                          # Compiled Classes
├── pom.xml                          # Maven Configuration
└── README.md
```

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher
- Git

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/eventmate.git
   cd eventmate
   ```

2. **Configure Database**
   ```sql
   CREATE DATABASE eventplanner;
   ```

3. **Update application.properties**
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/eventplanner
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

4. **Build and Run**
   ```bash
   ./mvnw clean install
   ./mvnw spring-boot:run
   ```

5. **Access the application**
   - Open your browser and navigate to `http://localhost:8080`
   - Register as a new user or use admin credentials

## 🎯 Key Functionalities

### Event Booking Workflow
1. **Customer Registration/Login** - Secure authentication system
2. **Event Selection** - Choose from various event packages
3. **Venue & Date Selection** - Real-time availability checking
4. **Booking Submission** - Form validation and data persistence
5. **Admin Approval** - Administrative review process
6. **Payment Processing** - Secure payment gateway integration
7. **Event Execution** - Timeline tracking and status updates
8. **Review & Feedback** - Post-event customer feedback

### AI Integration
- **Smart Recommendations** - AI-powered event suggestions based on user history
- **Dynamic Pricing** - Intelligent pricing based on demand and availability
- **Preference Learning** - System learns from user interactions
- **Automated Matching** - Venue and service recommendations

## 🔧 Configuration

### Database Configuration
The application uses MySQL with JPA/Hibernate for data persistence. Entity relationships are properly mapped with foreign keys and constraints.

### Security Configuration
Spring Security is configured with:
- Form-based authentication
- Role-based authorization (CUSTOMER, ADMIN)
- Password encryption using BCrypt
- Session management

### Email Configuration
Automated email notifications for:
- Registration confirmation
- Booking status updates
- Payment confirmations
- Event reminders

## 📊 Database Schema

### Core Entities
- **User** - Customer and admin user information
- **Event** - Event booking details and status
- **Venue** - Venue information and availability
- **Payment** - Transaction records and status
- **Review** - Customer feedback and ratings
- **Enquiry** - Help desk communication

## 🧪 Testing

Run the test suite:
```bash
./mvnw test
```

## 🚀 Deployment

### Local Deployment
```bash
./mvnw clean package
java -jar target/eventplanner-0.0.1-SNAPSHOT.jar
```

### Production Deployment
1. Configure production database
2. Update application-prod.properties
3. Build production JAR
4. Deploy to server (AWS, Heroku, etc.)

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Your Name**
- GitHub: [@yourusername](https://github.com/yourusername)
- LinkedIn: [Your LinkedIn](https://linkedin.com/in/yourprofile)
- Email: your.email@example.com

## 🙏 Acknowledgments

- Spring Boot community for excellent documentation
- Thymeleaf team for the powerful templating engine
- MySQL for reliable database management
- All contributors and testers

## 📸 Screenshots

### Home Page
![Home Page](screenshots/home.png)

### Customer Dashboard
![Customer Dashboard](screenshots/dashboard.png)

### Event Booking
![Event Booking](screenshots/booking.png)

### Admin Panel
![Admin Panel](screenshots/admin.png)

---

**EventMate** - Making event planning effortless with intelligent technology! 🎉