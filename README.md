# Inventory Management System (Java)

A console-based Inventory Management System built using **Core Java, JDBC, and MySQL**. The application follows a layered architecture with separation of concerns between domain models, repositories, services, and the CLI.

The project focuses on implementing real-world inventory operations, relational database persistence, transaction management, and unit/integration testing.

## Features

### 1. Category Management

- Create categories.
- List all categories.
- Find categories by ID or name.
- Rename categories.
- Update category descriptions.
- Prevent duplicate category IDs and names.

### 2. Supplier Management

- Register suppliers with contact information.
- List all suppliers.
- Find suppliers by ID or email.
- Update supplier details.
- Validate email addresses.
- Prevent duplicate supplier IDs and emails.

### 3. Product Management

- Create products with SKU, price, quantity, and reorder level.
- Associate products with categories.
- Associate multiple suppliers with a product.
- Update product information and supplier associations.
- Find products by ID or SKU.
- List all products.
- Prevent duplicate product IDs and SKUs.

### 4. Inventory Management

- Perform stock-in operations.
- Perform stock-out operations.
- Maintain stock movement history.
- Prevent stock quantities from becoming negative.
- Handle insufficient stock scenarios.
- Maintain consistency between product quantities and stock movement records using database transactions.

### 5. Exception Handling

- Custom business exceptions.
- Input validation.
- Duplicate record handling.
- Entity not-found handling.
- Insufficient stock handling.
- Database exception handling.

## Architecture

The application follows a layered architecture.

```text
src/main/java
│
├── Main.java
│
├── cli/
│   └── InventoryCLI.java
│
├── config/
│   └── ApplicationConfig.java
│
├── database/
│   ├── ConnectionManager.java
│   ├── DatabaseConnectionProvider.java
│   ├── TransactionManager.java
│   └── TransactionCallback.java
│
├── exception/
│   └── Custom Exceptions
│
├── model/
│   ├── Category.java
│   ├── Product.java
│   ├── Supplier.java
│   ├── StockMovement.java
│   └── StockMovementType.java
│
├── repository/
│   ├── CategoryRepository.java
│   ├── ProductRepository.java
│   ├── SupplierRepository.java
│   ├── StockMovementRepository.java
│   │
│   └── jdbc/
│       ├── JdbcCategoryRepository.java
│       ├── JdbcProductRepository.java
│       ├── JdbcSupplierRepository.java
│       └── JdbcStockMovementRepository.java
│
└── service/
    ├── CategoryService.java
    ├── ProductService.java
    ├── SupplierService.java
    └── InventoryService.java
```

### Layer Responsibilities

| Layer           | Responsibility                                   |
| --------------- | ------------------------------------------------ |
| CLI             | Handles user interaction and input               |
| Service         | Implements business logic and validation         |
| Repository      | Defines data access contracts                    |
| JDBC Repository | Executes SQL operations                          |
| Model           | Represents domain entities                       |
| Database        | Manages connections and transactions             |
| Config          | Initializes and injects application dependencies |

## Database Design

The application uses MySQL with the following tables:

| Table             | Purpose                                                |
| ----------------- | ------------------------------------------------------ |
| categories        | Stores product categories                              |
| suppliers         | Stores supplier information                            |
| products          | Stores product details and stock quantities            |
| product_suppliers | Manages the many-to-many product-supplier relationship |
| stock_movements   | Maintains stock-in and stock-out history               |

### Relationships

- A category can contain multiple products.
- A product belongs to one category.
- A product can have multiple suppliers.
- A supplier can supply multiple products.
- A product can have multiple stock movement records.

## Technical Implementation

- **JDBC:** Database communication using PreparedStatement and ResultSet.
- **DAO / Repository Pattern:** Separates database operations from business logic.
- **Dependency Injection:** Dependencies are provided through constructors.
- **Transaction Management:** Uses commit and rollback to maintain data consistency.
- **Concurrency Control:** Uses database row-level locking (`SELECT ... FOR UPDATE`) during stock operations.
- **Collections:** Uses ArrayList for result collections and HashSet for supplier associations.
- **Optional:** Handles potentially missing database records.
- **BigDecimal:** Provides accurate monetary calculations.
- **Try-with-resources:** Ensures automatic closure of JDBC resources.
- **Custom Exceptions:** Represents business-specific error conditions.

## Testing

The project uses JUnit 5 and Mockito for testing.

Testing includes:

- Service-layer unit testing.
- Repository integration testing.
- Database CRUD operations.
- Duplicate record validation.
- Invalid input handling.
- Exception handling.
- Transaction-related business operations.
- Concurrent stock withdrawal testing.

Integration tests use a separate MySQL test database to avoid affecting application data.

## Technologies Used

- Java 21
- JDBC
- MySQL
- Maven
- JUnit 5
- Mockito
- Git
- IntelliJ IDEA

## Configuration and Setup

### Prerequisites

Make sure the following are installed:

- JDK 21 or later
- MySQL Server
- Maven
- Git

### 1. Clone the Repository

```bash
git clone https://github.com/Rayyan-Farooqui51/inventory-management-system.git
```

Navigate into the project:

```bash
cd inventory-management-system
```

### 2. Create the Database

Create a MySQL database:

```sql
CREATE DATABASE inventory_management;
```

Create the required tables using the project's database schema.

### 3. Configure Environment Variables

The application reads database credentials from environment variables.

Configure the following:

| Variable    | Description               |
| ----------- | ------------------------- |
| DB_URL      | MySQL JDBC connection URL |
| DB_USERNAME | MySQL username            |
| DB_PASSWORD | MySQL password            |

Example:

```text
DB_URL=jdbc:mysql://localhost:3306/inventory_management
DB_USERNAME=root
DB_PASSWORD=your_password
```

Do not commit database credentials to GitHub.

### 4. Build the Project

```bash
mvn clean install
```

### 5. Run the Application

Run `Main.java` from your IDE, or execute the compiled application using the appropriate classpath.

## Application Menu

```text
========== INVENTORY MANAGEMENT SYSTEM ==========

1. Create Category
2. List Categories
3. Create Supplier
4. List Suppliers
5. Create Product
6. List Products
7. Stock In
8. Stock Out
0. Exit

=================================================
```

## Future Improvements

- Add a Spring Boot REST API.
- Implement authentication and role-based authorization.
- Add pagination and searching.
- Implement low-stock alerts.
- Introduce DTOs and API validation.
- Build a React frontend.
- Add Docker support.

## Author

**Rayyan Farooqui**

- GitHub: [https://github.com/Rayyan-Farooqui51](https://github.com/Rayyan-Farooqui51)
- LinkedIn: [https://linkedin.com/in/rayyan-farooqui](https://linkedin.com/in/rayyan-farooqui)

---

*Built as a Java backend development project to practice object-oriented programming, layered architecture, JDBC, relational database design, transaction management, and automated testing.*
