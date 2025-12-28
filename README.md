# 🏘️ Gated Community Management System

A comprehensive **Dynamic Web Application** for complaint management in gated communities. Built with **Java Servlets**, **JSP**, **MySQL Database**, and **Apache Tomcat Server** with modern responsive frontend design.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![JSP](https://img.shields.io/badge/JSP-007396?style=for-the-badge&logo=java&logoColor=white)
![Servlets](https://img.shields.io/badge/Servlets-FF6B35?style=for-the-badge&logo=java&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Tomcat](https://img.shields.io/badge/Apache%20Tomcat-F8DC75?style=for-the-badge&logo=apache-tomcat&logoColor=black)
![HTML5](https://img.shields.io/badge/HTML5-E34F26?style=for-the-badge&logo=html5&logoColor=white)
![CSS3](https://img.shields.io/badge/CSS3-1572B6?style=for-the-badge&logo=css3&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black)

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Technology Stack](#technology-stack)
- [Project Structure](#project-structure)
- [Installation](#installation)
- [Database Setup](#database-setup)
- [Usage](#usage)
- [Screenshots](#screenshots)
- [API Endpoints](#api-endpoints)
- [Contributing](#contributing)
- [License](#license)

## 🎯 Overview

The **Gated Community Management System** is a full-stack **Dynamic Web Application** that streamlines complaint management for residential communities. Built using **Java Enterprise Edition (J2EE)** technologies, it runs on **Apache Tomcat Server** with **MySQL Database** backend, providing separate interfaces for residents and administrators to efficiently track and resolve community issues.

### 🏗️ Architecture
- **Frontend**: HTML5, CSS3, JavaScript, JSP (JavaServer Pages)
- **Backend**: Java Servlets, JDBC for database connectivity
- **Database**: MySQL 8.0+ with relational data modeling
- **Server**: Apache Tomcat 9.0+ (localhost deployment)
- **Pattern**: MVC (Model-View-Controller) architecture

### Key Highlights
- **Role-based Access Control**: Separate dashboards for users and administrators
- **Modern UI/UX**: Glassmorphism design with responsive layout
- **Real-time Updates**: Dynamic status tracking for complaints
- **Search & Filter**: Advanced search functionality for complaints
- **User Management**: Admin tools for managing community members

## ✨ Features

### 👤 User Features
- **User Registration & Authentication**
- **Submit Complaints** with detailed descriptions
- **Track Complaint Status** (Raised → In Progress → Resolved → Closed)
- **View Personal Complaint History**
- **Update/Cancel Complaints** (when applicable)
- **Responsive Dashboard** with complaint statistics

### 🛡️ Admin Features
- **Admin Dashboard** with comprehensive statistics
- **View All Complaints** across the community
- **Manage Complaint Status** and assignments
- **User Management** - Add, edit, or remove users
- **Advanced Search & Filtering** capabilities
- **Generate Reports** and analytics
- **Bulk Operations** for complaint management

### 🎨 UI/UX Features
- **Modern Glassmorphism Design**
- **Dark Mode Support** (auto-detection)
- **Responsive Layout** for all devices
- **Smooth Animations** and transitions
- **Interactive Elements** with hover effects
- **Status Badges** with color coding
- **Loading States** and skeleton screens

## 🛠️ Technology Stack

### Backend (Server-Side)
- **Java 8+** - Core programming language
- **Java Servlets** - HTTP request/response handling
- **JSP (JavaServer Pages)** - Dynamic web page generation
- **JDBC** - Database connectivity and operations
- **MySQL 8.0+** - Relational database management
- **Apache Tomcat 9.0+** - Web application server

### Frontend (Client-Side)
- **HTML5** - Semantic markup structure
- **CSS3** - Modern styling with Flexbox/Grid
- **JavaScript** - Client-side interactions and validation
- **Responsive Design** - Mobile-first approach
- **Glassmorphism UI** - Modern design aesthetics

### Development Environment
- **Eclipse IDE** - Integrated development environment
- **Dynamic Web Project** - J2EE project structure
- **Maven** - Dependency management (optional)
- **Git** - Version control system
- **MySQL Workbench** - Database administration

## 📁 Project Structure

```
gated-community-management/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── gated/
│       │           ├── dao/
│       │           │   ├── AdminDao.java
│       │           │   └── UserDao.java
│       │           ├── model/
│       │           │   ├── User.java
│       │           │   └── Complaint.java
│       │           ├── servlets/
│       │           │   ├── LoginServlet.java
│       │           │   ├── SignUpServlet.java
│       │           │   ├── ComplaintServlet.java
│       │           │   ├── AdminStatsServlet.java
│       │           │   ├── SearchComplaintsServlet.java
│       │           │   ├── UserManagementServlet.java
│       │           │   └── [other servlets...]
│       │           └── utils/
│       └── webapp/
│           ├── css/
│           │   └── style.css
│           ├── WEB-INF/
│           │   ├── web.xml
│           │   └── lib/
│           │       └── mysql-connector-java-8.0.28.jar
│           ├── index.html
│           ├── signup.jsp
│           ├── user.jsp
│           ├── admin.jsp
│           ├── AddComplaint.jsp
│           ├── AllComplaints.jsp
│           ├── ManageUsers.jsp
│           └── [other JSP files...]
├── build/
├── .settings/
├── .classpath
├── .project
└── README.md
```

## 🚀 Installation & Setup

### Prerequisites & System Requirements

Before setting up the project, ensure you have the following installed:

#### Required Software
1. **Java Development Kit (JDK) 8 or higher**
   - Download from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [OpenJDK](https://openjdk.org/)
   - Verify installation: `java -version` and `javac -version`

2. **Eclipse IDE for Enterprise Java Developers**
   - Download from [Eclipse Downloads](https://www.eclipse.org/downloads/)
   - Choose "Eclipse IDE for Enterprise Java and Web Developers"

3. **Apache Tomcat 9.0+**
   - Download from [Apache Tomcat](https://tomcat.apache.org/download-90.cgi)
   - Extract to a directory (e.g., `C:\apache-tomcat-9.0.xx`)

4. **MySQL Server 8.0+**
   - Download from [MySQL Downloads](https://dev.mysql.com/downloads/mysql/)
   - Install MySQL Server and MySQL Workbench

5. **MySQL Connector/J (JDBC Driver)**
   - Download from [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/)
   - The JAR file is already included in the project (`mysql-connector-java-8.0.28.jar`)

### Step-by-Step Setup Guide

#### 1. Clone the Repository
```bash
git clone https://github.com/sateesh246/Gated-community-.git
cd Gated-community-
```

#### 2. Database Setup

**Start MySQL Server** and create the database:

```sql
-- Connect to MySQL as root user
mysql -u root -p

-- Create database
CREATE DATABASE gated_community;
USE gated_community;

-- Create users table
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    userName VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('user', 'admin') DEFAULT 'user',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create complaints table
CREATE TABLE complaints (
    id INT AUTO_INCREMENT PRIMARY KEY,
    userName VARCHAR(50) NOT NULL,
    flatNo VARCHAR(10) NOT NULL,
    complaint TEXT NOT NULL,
    noOfDays INT DEFAULT 0,
    status ENUM('Raised', 'In Progress', 'Resolved', 'Closed') DEFAULT 'Raised',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (userName) REFERENCES users(userName) ON DELETE CASCADE
);

-- Insert default admin user
INSERT INTO users (userName, password, role) VALUES ('admin', 'admin123', 'admin');

-- Insert sample users for testing
INSERT INTO users (userName, password, role) VALUES 
('john_doe', 'password123', 'user'),
('jane_smith', 'password123', 'user'),
('mike_wilson', 'password123', 'user');

-- Insert sample complaints for testing
INSERT INTO complaints (userName, flatNo, complaint, noOfDays, status) VALUES 
('john_doe', 'A-101', 'Water leakage in bathroom ceiling', 2, 'Raised'),
('jane_smith', 'B-205', 'Elevator not working properly on 2nd floor', 5, 'In Progress'),
('mike_wilson', 'C-301', 'Parking area lighting is insufficient', 1, 'Raised');
```

#### 3. Configure Eclipse IDE

**Import Project:**
1. Open Eclipse IDE
2. Go to `File` → `Import`
3. Select `General` → `Existing Projects into Workspace`
4. Click `Next` and browse to your cloned project directory
5. Select the project and click `Finish`

**Configure Tomcat Server:**
1. In Eclipse, go to `Window` → `Preferences`
2. Navigate to `Server` → `Runtime Environments`
3. Click `Add` → Select `Apache Tomcat v9.0`
4. Browse to your Tomcat installation directory
5. Click `Finish`

**Add Server to Project:**
1. Right-click in the `Servers` tab (bottom panel)
2. Select `New` → `Server`
3. Choose `Tomcat v9.0 Server`
4. Add your project to the server
5. Click `Finish`

#### 4. Database Configuration

**Update Database Connection Details:**

In your DAO classes (`AdminDao.java`, `UserDao.java`), update the database connection parameters:

```java
// Database connection parameters
private static final String DB_URL = "jdbc:mysql://localhost:3306/gated_community";
private static final String DB_USER = "root";  // Your MySQL username
private static final String DB_PASSWORD = "your_password";  // Your MySQL password
```

#### 5. Deploy and Run

**Deploy the Application:**
1. Right-click on your project in Eclipse
2. Select `Run As` → `Run on Server`
3. Choose your configured Tomcat server
4. Click `Finish`

**Access the Application:**
- Open your web browser
- Navigate to: `http://localhost:8080/GatedCommunity`
- Default admin login: `admin` / `admin123`

### 🔧 Troubleshooting Common Issues

#### Port Conflicts
If port 8080 is already in use:
1. In Eclipse, double-click on your Tomcat server
2. Change the port number in the `Ports` section
3. Save and restart the server

#### Database Connection Issues
- Verify MySQL service is running
- Check database credentials in DAO classes
- Ensure MySQL Connector JAR is in `WEB-INF/lib/`
- Verify database and tables exist

#### ClassPath Issues
- Refresh the project: Right-click project → `Refresh`
- Clean and rebuild: `Project` → `Clean` → Select your project

#### Server Startup Issues
- Check Tomcat logs in Eclipse Console
- Verify Java Build Path includes all required libraries
- Ensure web.xml is properly configured

### 📁 Project Structure for Understanding

```
gated-community-management/
├── src/main/java/com/gated/
│   ├── dao/                    # Data Access Objects
│   │   ├── AdminDao.java       # Admin database operations
│   │   └── UserDao.java        # User database operations
│   ├── model/                  # Entity classes
│   │   ├── User.java           # User model
│   │   └── Complaint.java      # Complaint model
│   ├── servlets/               # HTTP request handlers
│   │   ├── LoginServlet.java   # Authentication
│   │   ├── ComplaintServlet.java # Complaint operations
│   │   └── [other servlets]    # Various functionalities
│   └── utils/                  # Utility classes
├── src/main/webapp/
│   ├── WEB-INF/
│   │   ├── web.xml            # Servlet configuration
│   │   └── lib/               # External libraries
│   ├── css/style.css          # Styling
│   ├── *.jsp                  # Dynamic web pages
│   └── index.html             # Entry point
└── README.md                  # This file
```

## 🗄️ Database Setup

### Create Database
```sql
CREATE DATABASE gated_community;
USE gated_community;
```

### Create Tables

#### Users Table
```sql
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    userName VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('user', 'admin') DEFAULT 'user',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

#### Complaints Table
```sql
CREATE TABLE complaints (
    id INT AUTO_INCREMENT PRIMARY KEY,
    userName VARCHAR(50) NOT NULL,
    flatNo VARCHAR(10) NOT NULL,
    complaint TEXT NOT NULL,
    noOfDays INT DEFAULT 0,
    status ENUM('Raised', 'In Progress', 'Resolved', 'Closed') DEFAULT 'Raised',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (userName) REFERENCES users(userName)
);
```

### Insert Sample Data
```sql
-- Insert admin user
INSERT INTO users (userName, password, role) VALUES ('admin', 'admin123', 'admin');

-- Insert sample users
INSERT INTO users (userName, password, role) VALUES 
('john_doe', 'password123', 'user'),
('jane_smith', 'password123', 'user');

-- Insert sample complaints
INSERT INTO complaints (userName, flatNo, complaint, noOfDays, status) VALUES 
('john_doe', 'A-101', 'Water leakage in bathroom', 2, 'Raised'),
('jane_smith', 'B-205', 'Elevator not working properly', 5, 'In Progress');
```

## 💻 Usage

### For Residents

1. **Registration**
   - Visit the signup page
   - Create account with username and password
   - Login with credentials

2. **Submit Complaints**
   - Navigate to "New Complaint"
   - Fill in flat number and complaint details
   - Submit for admin review

3. **Track Status**
   - View dashboard for complaint status
   - Monitor progress updates
   - Receive notifications on status changes

### For Administrators

1. **Admin Login**
   - Use admin credentials to access admin panel
   - View comprehensive dashboard

2. **Manage Complaints**
   - Review all submitted complaints
   - Update complaint status
   - Assign complaints to maintenance team
   - Close resolved complaints

3. **User Management**
   - Add new residents
   - Manage user accounts
   - View user statistics

## 📱 Screenshots

### User Dashboard
![User Dashboard](screenshots/user-dashboard.png)

### Admin Panel
![Admin Panel](screenshots/admin-panel.png)

### Complaint Form
![Complaint Form](screenshots/complaint-form.png)

### Mobile View
![Mobile View](screenshots/mobile-view.png)

## 🔗 API Endpoints

### Authentication
- `POST /login` - User login
- `POST /signup` - User registration
- `GET /logout` - User logout

### Complaints
- `GET /Allcomplaints` - Get all complaints (Admin)
- `POST /ComplaintServlet` - Submit new complaint
- `PUT /UpdateComplaintOnStatus` - Update complaint status
- `DELETE /DeleteServlet` - Delete complaint

### User Management
- `GET /ManageUsers` - Get all users (Admin)
- `POST /UserManagementServlet` - Manage users
- `GET /AdminStats` - Get admin statistics

### Search & Filter
- `GET /SearchComplaintsServlet` - Search complaints
- `GET /UserViewComplaint` - View user complaints

## 🤝 Contributing

We welcome contributions from the community! This project is perfect for learning and collaboration.

### How to Contribute

1. **Fork the Repository**
   ```bash
   git fork https://github.com/sateesh246/Gated-community-.git
   ```

2. **Create Feature Branch**
   ```bash
   git checkout -b feature/AmazingFeature
   ```

3. **Make Your Changes**
   - Add new features or fix bugs
   - Follow Java coding conventions
   - Test your changes thoroughly

4. **Commit Changes**
   ```bash
   git commit -m 'Add some AmazingFeature'
   ```

5. **Push to Branch**
   ```bash
   git push origin feature/AmazingFeature
   ```

6. **Open Pull Request**
   - Go to GitHub and create a pull request
   - Describe your changes clearly
   - Wait for review and feedback

### Development Guidelines
- Follow Java coding conventions
- Write meaningful commit messages
- Add comments for complex logic
- Test thoroughly before submitting
- Update documentation as needed

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Sateesh Velaga**
- 📧 Email: [velaga.sateesh1@gmail.com](mailto:velaga.sateesh1@gmail.com)
- 💼 LinkedIn: [Connect with me](https://linkedin.com/in/sateeshvelaga)
- 🐙 GitHub: [@sateeshvelaga](https://github.com/sateeshvelaga)

## 📚 Learning Outcomes

By studying and working with this project, you will learn:

### Backend Development
- ✅ **Java Servlets** - HTTP request/response handling
- ✅ **JSP (JavaServer Pages)** - Server-side rendering
- ✅ **JDBC** - Database connectivity and operations
- ✅ **Session Management** - User authentication and state
- ✅ **MVC Pattern** - Separation of concerns
- ✅ **DAO Pattern** - Data access abstraction

### Frontend Development
- ✅ **Responsive Design** - Mobile-first CSS approach
- ✅ **Modern CSS** - Flexbox, Grid, Animations
- ✅ **Form Handling** - Validation and submission
- ✅ **JavaScript** - DOM manipulation and events
- ✅ **UI/UX Design** - User-friendly interfaces

### Database Management
- ✅ **MySQL** - Relational database design
- ✅ **SQL Queries** - CRUD operations
- ✅ **Database Relationships** - Foreign keys and constraints
- ✅ **Data Modeling** - Entity relationship design

### Web Development Concepts
- ✅ **HTTP Protocol** - GET, POST, PUT, DELETE methods
- ✅ **Web Security** - Basic authentication and authorization
- ✅ **Server Deployment** - Tomcat configuration
- ✅ **Project Structure** - J2EE web application organization

## 🎓 Educational Purpose

This project is developed for **educational and learning purposes**. It demonstrates:
- **Full-stack web development** with Java technologies
- **MVC architecture** implementation
- **Database integration** with JDBC
- **Session management** and authentication
- **Responsive web design** principles
- **RESTful servlet** design patterns

Feel free to **clone, modify, and learn** from this project. It's perfect for:
- Computer Science students learning web development
- Java developers exploring J2EE technologies
- Anyone interested in complaint management systems
- Portfolio projects and academic assignments

## 🙏 Acknowledgments

- Thanks to the open-source community
- Inspired by modern web design trends
- Built with ❤️ for community management

## 📞 Support

If you have any questions or need help with setup, please:
- Open an issue on GitHub
- Contact via email
- Check the documentation

---

⭐ **Star this repository if you found it helpful!**