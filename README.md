Customer Relationship Management (CRM) System

Overview

The Customer Relationship Management (CRM) System is a Java-based desktop application designed to help businesses efficiently manage customer information, orders, products, employees, payments, suppliers, and other business operations.

The system aims to improve business organization, streamline operations, and enhance customer relationship management.

Features

- Customer Management: Add, update, view, and manage customer records.
- Employee Management: Manage employee information.
- Product Management: Maintain product records.
- Order Management: Handle customer orders and order items.
- Payment Management: Track customer payments.
- Supplier Management: Manage supplier information.
- Shipping Management: Handle shipping records.
- Ticket Management: Manage customer support tickets.
- Reporting: Generate business reports.
- Authentication: Login functionality for system access.

Technologies Used

- Java
- NetBeans IDE
- Java Swing (GUI)
- Database integration

Project Structure

CRM_SYSTEM/
├── nbproject/
├── src/
│   └── crm_system/
│       ├── CUSTOMER.java
│       ├── EMPLOYEE.java
│       ├── PRODUCT.java
│       ├── ORDERS.java
│       ├── PAYMENTS.java
│       ├── SUPPLIERS.java
│       ├── SHIPPING.java
│       ├── TICKETS.java
│       ├── REPORT.java
│       ├── Login.java
│       └── DBConnection.java
├── build.xml
├── manifest.mf
└── README.md

Installation and Setup

1. Clone the repository:

git clone https://github.com/kihembotalent/Customer-Relationship-Management-CRM-.git

2. Open NetBeans IDE.
3. Select File → Open Project.
4. Locate and open the cloned CRM project.
5. Configure the database connection.
6. Build and run the project.

Database Configuration

Configure the database connection in "DBConnection.java" according to your local database setup.

Ensure the required database and tables are created before running the application.

Future Improvements

- Enhanced user authentication and authorization.
- Improved user interface.
- Advanced analytics and reporting.
- Cloud-based deployment.
- Improved data security.

Author
Kihembo Talent

License
This project is available for educational and development purposes. 
