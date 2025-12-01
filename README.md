# MyXpense - Personal Expense Manager

A simple and basic web application for managing personal expenses. Users can add daily expenses under different categories, view today's total amount, get monthly reports, and view expense history.

## Features

- ✅ Add daily expenses with amount, category, description, and date
- ✅ View today's total expenses
- ✅ View complete expense history
- ✅ Generate monthly reports with detailed breakdown
- ✅ Simple and clean user interface using Bootstrap CSS framework

## Technology Stack

- **Backend**: Java Servlets, JSP
- **Database**: MySQL
- **Frontend**: JSP with Bootstrap 5 (via CDN)
- **Build Tool**: Maven

## Prerequisites

- Java JDK 8 or higher
- Maven 3.6+
- MySQL Server 8.0+
- MySQL Workbench
- Apache Tomcat 9.0+ or compatible servlet container

## Setup Instructions

### 1. Database Setup

1. Open MySQL Workbench
2. Execute the SQL script located at `src/main/resources/database.sql`
   - This will create the database `myxpense` with required tables and default categories
   - Default categories: Food, Transport, Shopping, Bills, Entertainment, Healthcare, Education, Other

### 2. Database Configuration

Update the database connection settings in `src/main/java/com/myxpense/util/DBConnection.java`:

```java
private static final String DB_URL = "jdbc:mysql://localhost:3306/myxpense?useSSL=false&serverTimezone=UTC";
private static final String DB_USER = "root";        // Change to your MySQL username
private static final String DB_PASSWORD = "root";    // Change to your MySQL password
```

### 3. Build the Project

Run the following command in the project root directory:

```bash
mvn clean install
```

This will compile the project and create a WAR file in the `target` directory.

### 4. Deploy to Tomcat

1. Copy the generated WAR file (`target/MyXpense.war`) to Tomcat's `webapps` directory
2. Start Tomcat server
3. Access the application at: `http://localhost:8080/MyXpense`

Or if running from an IDE:
- Configure Tomcat server in your IDE
- Deploy the project as a WAR file
- Run the server

### 5. Access the Application

- **Dashboard**: `http://localhost:8080/MyXpense/dashboard`
- **History**: `http://localhost:8080/MyXpense/viewExpenses`
- **Reports**: `http://localhost:8080/MyXpense/reports`

## Project Structure

```
MyXpense/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/myxpense/
│   │   │       ├── model/          # Data models (Expense, Category)
│   │   │       ├── dao/            # Data Access Objects
│   │   │       ├── servlet/        # Servlet controllers
│   │   │       └── util/           # Utility classes (DBConnection)
│   │   ├── resources/
│   │   │   └── database.sql        # Database schema
│   │   └── webapp/
│   │       ├── WEB-INF/
│   │       │   └── web.xml         # Web application configuration
│   │       ├── dashboard.jsp       # Main dashboard page
│   │       ├── history.jsp         # Expense history page
│   │       ├── reports.jsp         # Monthly reports page
│   │       └── index.jsp           # Redirects to dashboard
│   └── test/
├── pom.xml                         # Maven configuration
└── README.md                       # This file
```

## Usage

### Adding an Expense

1. Go to the Dashboard
2. Fill in the expense form:
   - Enter the amount
   - Select a category
   - Add a description (optional)
   - Select the date (defaults to today)
3. Click "Add Expense"

### Viewing Today's Total

The dashboard displays today's total expenses at the top of the page.

### Viewing History

Click on "History" in the navigation menu to view all expenses sorted by date.

### Viewing Monthly Reports

1. Click on "Reports" in the navigation menu
2. Select the year and month
3. Click "View Report" to see the monthly breakdown

## Notes

- The application uses MySQL Workbench for database management
- All styling is done via Bootstrap CSS framework (loaded from CDN)
- The application is kept simple and basic as requested
- Default currency symbol is set to ₹ (Rupee), but can be changed in JSP files

## Troubleshooting

**Connection Error**: 
- Verify MySQL server is running
- Check database credentials in `DBConnection.java`
- Ensure the `myxpense` database exists

**404 Error**:
- Verify the WAR file is properly deployed
- Check Tomcat server logs for errors

**Page Not Loading**:
- Ensure all dependencies are downloaded (`mvn clean install`)
- Check that JSTL libraries are included in the project

