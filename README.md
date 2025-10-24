# Smart Delivery Management System

## 📋 Project Overview

SmartLogi company aims to modernize and automate its delivery management to improve accuracy, reliability, and efficiency of logistics operations. This system replaces manual Excel files and paper registers with a centralized solution for managing packages and delivery personnel.

### 🎯 Business Context

Currently, manual tracking methods cause several issues:
- **Data entry errors**: Incorrect package information (address, weight, recipient)
- **Delivery delays**: Dispersed information makes route planning and real-time tracking difficult
- **Data duplication/loss**: Packages may be recorded multiple times or not tracked properly
- **Limited visibility**: Logistics managers struggle to get accurate reports on delivery status or workload

## 🚀 Features

### Core Functionality
- **Delivery Personnel Management**: Complete CRUD operations for delivery personnel
- **Package Management**: Register and track packages with automatic validation
- **Package Assignment**: Assign packages to specific delivery personnel
- **Status Tracking**: Real-time package status updates (Preparation, In Transit, Delivered)
- **Workload Management**: View all packages assigned to a specific delivery person

### Technical Features
- **Data Validation**: Comprehensive input validation with meaningful error messages
- **RESTful API**: Clean API endpoints with consistent response formats
- **Error Handling**: Centralized exception handling with standardized error responses
- **Bidirectional Relationships**: Proper JPA relationships between entities

## 🛠 Technologies Used

### Backend Framework
- **Spring Core 6.1.8**: IoC Container, Dependency Injection, Bean Management
- **Spring Data JPA 3.2.5**: Data persistence and repository abstraction
- **Spring MVC 6.1.8**: REST API endpoints (Bonus implementation)

### Database & ORM
- **PostgreSQL 42.7.2**: Primary database
- **Hibernate ORM 6.6.1**: JPA implementation
- **Jakarta Persistence**: Modern persistence API

### Validation & Utilities
- **Jakarta Validation 3.0.2**: Bean validation API
- **Hibernate Validator 8.0.1**: Validation implementation
- **Jackson 2.17.1**: JSON processing

### Build & Development
- **Maven**: Dependency management and build automation
- **Git/GitHub**: Version control

## 📁 Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/smartlogi/
│   │       ├── entity/           # JPA Entities
│   │       │   ├── BaseEntity.java
│   │       │   ├── Colis.java
│   │       │   └── Livreur.java
│   │       ├── repository/       # Spring Data JPA Repositories
│   │       │   ├── ColisRepository.java
│   │       │   └── LivreurRepository.java
│   │       ├── service/          # Business Logic Layer
│   │       │   ├── ColisService.java
│   │       │   └── LivreurService.java
│   │       ├── controller/       # REST API Controllers
│   │       │   ├── ColisRestController.java
│   │       │   └── LivreurRestController.java
│   │       ├── exception/        # Custom Exceptions
│   │       │   ├── ResourceNotFoundException.java
│   │       │   └── ValidationException.java
│   │       ├── util/             # Utility Classes
│   │       │   └── ValidationUtil.java
│   │       ├── dto/              # Data Transfer Objects
│   │       │   ├── ApiResponse.java
│   │       │   └── ErrorResponse.java
│   │       └── MainTest.java     # Business Logic Testing
│   └── resources/
│       ├── applicationContext.xml # Spring Configuration
│       └── application.properties # Database Configuration
```

## 🗃 Data Model

### Entity Relationships

```
Livreur (1) ↔ (N) Colis
```

### Livreur (Delivery Person)
- `id` : String (UUID)
- `nom` : String (2-50 chars, mandatory)
- `prenom` : String (2-50 chars, mandatory)
- `vehicule` : String (2-50 chars, mandatory)
- `telephone` : String (French phone format validation)

### Colis (Package)
- `id` : String (UUID)
- `destinataire` : String (2-100 chars, mandatory)
- `adresse` : String (5-255 chars, mandatory)
- `poids` : double (0.1-100 kg, positive)
- `statut` : Enum (PREPARATION, EN_TRANSIT, LIVRE)
- `livreur` : Livreur (Optional relationship)

## 🔧 Installation & Setup

### Prerequisites
- Java 17 or higher
- PostgreSQL 12+
- Maven 3.6+
- Git

### Database Configuration
1. Create PostgreSQL database:
```sql
CREATE DATABASE smartlogi_db;
```

2. Update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/smartlogi_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

## 🌐 API Documentation

### Base URL
```
http://localhost:8080/api
```

### Livreur Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/livreurs` | Get all delivery persons |
| GET | `/livreurs/{id}` | Get delivery person by ID |
| POST | `/livreurs` | Create new delivery person |
| PUT | `/livreurs/{id}` | Update delivery person |
| DELETE | `/livreurs/{id}` | Delete delivery person |

### Colis Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/colis` | Get all packages |
| GET | `/colis/{id}` | Get package by ID |
| GET | `/colis/livreur/{livreurId}` | Get packages by delivery person |
| POST | `/colis` | Create new package |
| PUT | `/colis/{id}` | Update package |
| PUT | `/colis/{id}/status` | Update package status |
| PUT | `/colis/{colisId}/assign/{livreurId}` | Assign package to delivery person |
| DELETE | `/colis/{id}` | Delete package |

## 🧪 Testing

### Business Logic Testing
Run the `MainTest` class to validate core functionality:
```java
java com.smartlogi.MainTest
```

### API Testing with Postman

#### Create Livreur
```http
POST /api/livreurs
Content-Type: application/json

{
    "nom": "Dupont",
    "prenom": "Jean",
    "vehicule": "Vélo électrique",
    "telephone": "0123456789"
}
```

#### Create Colis
```http
POST /api/colis
Content-Type: application/json

{
    "destinataire": "Alice Martin",
    "adresse": "123 Rue de Paris, 75001 Paris",
    "poids": 2.5,
    "statut": "PREPARATION"
}
```

#### Assign Colis to Livreur
```http
PUT /api/colis/{colisId}/assign/{livreurId}
```

## 🔄 Dependency Injection Types Implemented

1. **Constructor Injection**: Used in `LivreurService`
2. **Setter Injection**: Used in `ColisService` for `colisRepository`
3. **Property Injection**: Used in `ColisService` for `livreurRepository`

## ✅ Validation Rules

### Livreur Validation
- `nom`: 2-50 characters, letters only
- `prenom`: 2-50 characters, letters only
- `telephone`: Valid French phone number format
- `vehicule`: 2-50 characters

### Colis Validation
- `destinataire`: 2-100 characters, mandatory
- `adresse`: 5-255 characters, mandatory
- `poids`: 0.1-100 kg, positive value
- `statut`: Must be one of predefined enum values

## 🎯 User Stories Implemented

✅ **Gérer les livreurs (CRUD)** - Complete CRUD operations with validation  
✅ **Enregistrer un colis et l'assigner** - Package creation and assignment  
✅ **Mettre à jour le statut d'un colis** - Status tracking with enum states  
✅ **Lister les colis assignés à un livreur** - Workload management  
✅ **Supprimer ou corriger les informations** - Full update and delete operations

## 📊 Sample Data

### Example Livreur
```json
{
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "nom": "Martin",
    "prenom": "Sophie",
    "vehicule": "Camionnette",
    "telephone": "0678954321",
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00"
}
```

### Example Colis
```json
{
    "id": "660e8400-e29b-41d4-a716-446655440000",
    "destinataire": "Pierre Dubois",
    "adresse": "456 Avenue des Champs, 69002 Lyon",
    "poids": 3.2,
    "statut": "EN_TRANSIT",
    "createdAt": "2024-01-15T11:00:00",
    "updatedAt": "2024-01-15T11:30:00"
}
```

## 🚀 Future Enhancements

- [ ] Authentication and authorization
- [ ] Email/SMS notifications
- [ ] Real-time tracking with GPS integration
- [ ] Advanced reporting and analytics
- [ ] Mobile application for delivery personnel
- [ ] Integration with mapping services

## 👥 Development

**Developer**: [Your Name]  
**Project Duration**: 5 days (20/10/2025 - 24/10/2025)  
**Technology Stack**: Spring Core, Spring Data JPA, PostgreSQL, Maven

---

*Smart Delivery Management System - Modernizing logistics operations through automation and centralized management.*