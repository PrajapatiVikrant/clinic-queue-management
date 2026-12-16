# 🏥 Token-Based Clinic Queue Management System

A desktop-based Clinic Queue Management System developed using **Core Java, JavaFX, JDBC and SQLite**. The application helps manage patient registration, automatic token generation and daily clinic queues through a graphical user interface.

## 📌 Project Overview

The Token-Based Clinic Queue Management System is designed to simplify basic patient registration and queue management in a clinic.

It provides a digital platform where clinic staff can register patients, generate sequential tokens, view patient records and manage consultation statuses.

The application uses SQLite for local data storage and JavaFX for an interactive desktop interface.

## ✨ Features

- **Patient Registration:** Register patients with name, age, mobile number and symptoms.
- **Automatic Token Generation:** Generate sequential token numbers for the current queue date.
- **Input Validation:** Validate required fields, mobile number and patient age.
- **Patient Records:** Display registered patients in a structured table.
- **Queue Management:** Call the next waiting patient.
- **Consultation Management:** Mark patients as completed or skipped.
- **Dashboard Statistics:** Display total, waiting, in-progress and completed patient counts.
- **Local Database:** Store patient information using SQLite.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Core programming language |
| JavaFX | Desktop graphical user interface |
| JDBC | Database connectivity |
| SQLite | Local relational database |
| Apache Maven | Build and dependency management |
| Visual Studio Code | Development environment |

## 📂 Project Structure

```text
clinic-queue-management/
│
├── pom.xml
├── .gitignore
├── README.md
│
└── src/
    └── main/
        └── java/
            └── com/
                └── codeflame/
                    └── clinic/
                        │
                        ├── App.java
                        │
                        ├── database/
                        │   ├── Database.java
                        │   └── PatientDAO.java
                        │
                        └── models/
                            ├── Patient.java
                            └── PatientRecord.java
```

## ⚙️ Prerequisites

Before running the project, make sure you have installed:

- JDK 21
- Apache Maven 3.8 or later
- Visual Studio Code or another Java IDE

JavaFX and SQLite JDBC dependencies are managed through Maven.

## 🚀 Installation and Setup

**1. Clone the repository**

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

**2. Navigate to the project directory**

```bash
cd clinic-queue-management
```

**3. Run the application**

```bash
mvn javafx:run
```

Maven will resolve the required dependencies and launch the JavaFX application.

## 🗄️ Database Information

The application uses SQLite as its local database.

- Database name: `clinic_queue.db`
- Database directory: `data/`
- Main table: `patients`

The database and its table are initialized automatically when the application starts.

The patient table stores:

- Patient ID
- Token number
- Patient name
- Age
- Mobile number
- Symptoms
- Queue status
- Queue date
- Record creation date and time

The database file is generated locally and is excluded from Git tracking.

## 🔄 Queue Workflow

1. Register a new patient.
2. The application generates a token number.
3. Patient information is stored in SQLite.
4. The patient appears in the registered-patient list.
5. Staff calls the next waiting patient.
6. The patient's status changes to `IN_PROGRESS`.
7. After consultation, staff can mark the patient as `COMPLETED` or `SKIPPED`.
8. Dashboard statistics are refreshed.

### Patient Statuses

| Status | Description |
|---|---|
| WAITING | Patient is waiting for consultation |
| IN_PROGRESS | Patient is currently in consultation |
| COMPLETED | Consultation has been completed |
| SKIPPED | Patient has been skipped |

## 📸 Application Screenshots

Screenshots of the completed application will be added here.

Suggested screenshots:

- Main Dashboard
- Patient Registration Form
- Registered Patient Table
- Queue Management
- Dashboard Statistics

## 🔐 Data and Security Notes

- Patient records are stored in a local SQLite database.
- SQL operations use JDBC and prepared statements for parameterized queries.
- Basic input validation is implemented.
- The current version does not include user authentication or role-based access.
- Do not commit real patient information or database files to the repository.

## 🚧 Future Enhancements

The following features may be considered for future development:

- Patient history and search functionality.
- Doctor management.
- Appointment scheduling.
- User authentication and role-based access.
- PDF and Excel report generation.
- SMS and email notifications.
- Database backup and restore.
- Multi-user and cloud-based support.

## 🎓 Academic Project Information

**Project Title:** Token-Based Clinic Queue Management System

**Programme:** Master of Computer Applications (MCA)

**Institute:** Dewan V.S. Institute of Engineering & Technology

**Academic Session:** 2025–2027

## 👨‍💻 Project Team

- **Vikrant Prajapati**
- **Mansi** 

## 📄 License

This project is developed for academic purposes. No open-source license has been assigned yet.
