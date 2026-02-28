# 🌾 AgriLink — Agricultural Marketplace System

> A Java-based agricultural marketplace platform connecting farmers, buyers, and agribusinesses for seamless product trading and supply chain management.

[![Demo](https://img.shields.io/badge/▶%20Watch%20Demo-YouTube-red?style=for-the-badge&logo=youtube)](https://youtu.be/pgMAZ1xSW4U?si=XjX9WRgZBWufk1dH)
[![Java](https://img.shields.io/badge/Java-JavaFX-brightgreen?style=for-the-badge&logo=java)](https://openjfx.io/)
[![MySQL](https://img.shields.io/badge/Database-MySQL-blue?style=for-the-badge&logo=mysql)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Build-Maven-orange?style=for-the-badge&logo=apachemaven)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)](LICENSE)

---

## 📌 Table of Contents

- [About](#about)
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Running the Application](#running-the-application)
- [Demo](#demo)
- [Contributing](#contributing)
- [License](#license)

---

## 📖 About

**AgriLink** is an online agricultural marketplace system designed to eliminate middlemen and empower farmers by giving them a direct channel to sell their produce. Buyers and businesses can browse, discover, and purchase agricultural products in a streamlined, user-friendly environment.

This project aims to modernize agricultural commerce by providing a digital platform that bridges the gap between farms and consumers — increasing farmer profits, reducing waste, and creating a more transparent supply chain.

---

## ✨ Features

- 🧑‍🌾 **Farmer Dashboard** — Manage product listings, view orders, and track sales
- 🛒 **Buyer Marketplace** — Browse and purchase fresh agricultural products directly
- 📦 **Product Listings** — Add, edit, and remove product entries with details and pricing
- 🔍 **Search & Filter** — Quickly find products by category, price range, or region
- 👤 **User Authentication** — Secure login and registration for farmers and buyers
- 📋 **Order Management** — Place, track, and manage orders end-to-end
- 🔔 **Role-Based Access Control** — Separate portals and permissions for farmers vs. buyers

---

## 🛠️ Tech Stack

| Layer        | Technology                  |
|--------------|-----------------------------|
| Language     | Java                        |
| UI Framework | JavaFX                      |
| Build Tool   | Apache Maven                |
| Architecture | MVC (Model-View-Controller) |
| Database     | MySQL                       |
| DB Access    | JDBC                        |

---

## 📁 Project Structure

```
AgriLink-Agricultural-Marketplace-System/
├── src/
│   └── main/
│       ├── java/com/example/agrilink/
│       │   ├── controller/        # JavaFX controllers (UI logic)
│       │   ├── model/             # Entity/data classes
│       │   ├── dao/               # Database access (JDBC)
│       │   └── util/              # DB connection & helpers
│       └── resources/
│           ├── fxml/              # JavaFX UI layout files (.fxml)
│           └── css/               # Stylesheets
├── target/
│   └── classes/com/example/agrilink/
├── pom.xml                        # Maven dependencies
├── mvnw                           # Maven wrapper (Unix)
└── mvnw.cmd                       # Maven wrapper (Windows)
```

---

## 🚀 Getting Started

### Prerequisites

Make sure you have the following installed:

- **Java 17+** — [Download here](https://adoptium.net/)
- **JavaFX SDK 17+** — [Download here](https://openjfx.io/)
- **Maven 3.6+** — or use the included Maven wrapper (`./mvnw`)
- **MySQL 8+** — [Download here](https://dev.mysql.com/downloads/)
- **Git**

### Clone the Repository

```bash
git clone https://github.com/root-rashed/AgriLink-Agricultural-Marketplace-System.git
cd AgriLink-Agricultural-Marketplace-System
```

### Configure the Database

1. Create a MySQL database:
```sql
CREATE DATABASE agrilink_db;
```

2. Import the schema (if a `.sql` file is provided):
```bash
mysql -u your_username -p agrilink_db < schema.sql
```

3. Update the database credentials in the DB connection utility file (e.g., `DBConnection.java` or `util/DatabaseUtil.java`):

```java
private static final String URL = "jdbc:mysql://localhost:3306/agrilink_db";
private static final String USER = "your_username";
private static final String PASSWORD = "your_password";
```

---

## ▶️ Running the Application

### Using the Maven Wrapper (Recommended)

**On Linux/macOS:**
```bash
./mvnw javafx:run
```

**On Windows:**
```cmd
mvnw.cmd javafx:run
```

### Using Maven directly

```bash
mvn javafx:run
```

### Build a JAR and run

```bash
./mvnw clean package
java -jar target/agrilink-*.jar
```

---

## 🎥 Demo

Watch the full project walkthrough on YouTube:

[![AgriLink Demo](https://img.shields.io/badge/▶%20Watch%20on%20YouTube-AgriLink%20Demo-red?style=for-the-badge&logo=youtube)](https://youtu.be/pgMAZ1xSW4U?si=XjX9WRgZBWufk1dH)

---

## 🤝 Contributing

Contributions are welcome! To get started:

1. Fork the repository
2. Create a new branch (`git checkout -b feature/your-feature-name`)
3. Commit your changes (`git commit -m 'Add some feature'`)
4. Push to the branch (`git push origin feature/your-feature-name`)
5. Open a Pull Request

Please make sure your code follows the existing style and includes appropriate comments.

---

## 📄 License

This project is licensed under the [MIT License](LICENSE).

---

## 👤 Author

**root-rashed**
- GitHub: [@root-rashed](https://github.com/root-rashed)

---

> *AgriLink — Bridging the gap between farms and consumers.*
