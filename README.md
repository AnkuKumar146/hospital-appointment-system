# Hospital Appointment System 🏥

A comprehensive, role-based web application designed to streamline hospital operations. Built from scratch using **Java Servlets, JSP, MySQL, and Bootstrap 5**, following the **MVC architecture**.

## 🌟 Features

### 👨‍⚕️ Admin Module
- **Dashboard**: View real-time statistics (Total Patients, Total Doctors, Today's Appointments).
- **Manage Departments**: Add and remove hospital departments/specializations.
- **Manage Doctors**: Register new doctors, assign them to departments, and securely generate their login accounts.
- **Manage Patients**: View all registered patients and remove accounts if necessary.

### 🩺 Doctor Module
- **Dashboard**: Track daily and pending appointments at a glance.
- **Manage Availability**: Add time slots dynamically and toggle availability status (Available / Booked).
- **Manage Appointments**: View assigned patients and mark appointments as "Completed" or "Cancelled".
- **Digital Prescriptions**: Write medical notes and prescribe medications securely for completed appointments.

### 🤒 Patient Module
- **Dashboard**: Keep track of upcoming appointments and recent booking history.
- **Find Doctors**: Search for doctors by name or filter by medical department.
- **Book Appointments**: View a specific doctor's availability and book a slot instantly.
- **Manage Bookings**: Cancel pending appointments and view digital prescriptions from doctors.

## 🛠️ Technology Stack
- **Backend**: Java 11, Servlets API 4.0, JSP
- **Frontend**: HTML5, CSS3, Bootstrap 5, Vanilla JavaScript, FontAwesome
- **Database**: MySQL 8.0, JDBC
- **Security**: jBCrypt (Password Hashing), Custom Authentication Filters (Role-Based Access Control)
- **Build Tool**: Apache Maven

## 🚀 Setup & Installation

### Prerequisites
- **Java Development Kit (JDK) 11** or higher
- **Apache Maven**
- **MySQL Server** (Running locally)
- **Apache Tomcat 9** (or equivalent web server)

### 1. Database Setup
1. Open your MySQL client or terminal.
2. Execute the provided `database.sql` script to create the schema and tables.
   ```bash
   mysql -u root -p < database.sql
   ```
   *(Note: This creates the `hospital_db` database and inserts a default admin user: `admin` / `admin123`)*

### 2. Configure Database Connection
Update the database credentials to match your local MySQL configuration:
1. Open `src/main/java/com/hospital/util/DBConnection.java`.
2. Update the `PASSWORD` field to your MySQL root password.
   ```java
   private static final String PASSWORD = "your_mysql_password"; 
   ```

### 3. Build the Project
Open a terminal in the project root directory and package the application using Maven:
```bash
mvn clean package
```

### 4. Run Locally
#### Using VS Code / IDE (Recommended)
- If you have an embedded server extension (like Jetty or Tomcat for Java), you can run the project directly from your IDE. 
- Using the Maven tab, you can run `jetty:run` to spin up a local development server.

#### Using Standalone Tomcat
- Copy the generated `.war` file from the `target/` directory:
  `target/hospital-appointment-system-1.0-SNAPSHOT.war`
- Paste it into your Tomcat `webapps/` folder.
- Start the Tomcat server.

### 5. Access the Application
Open your browser and navigate to:
```text
http://localhost:8080/
```
*(Note: If using a `.war` deployment, append the war filename to the URL, e.g., `http://localhost:8080/hospital-appointment-system-1.0-SNAPSHOT/`)*

## 🔐 Default Logins
| Role | Username | Password |
| :--- | :--- | :--- |
| **Admin** | `admin` | `admin123` |

*(Doctors and Patients can be created via the Admin panel and Patient Registration page, respectively.)*
