## 🗂 Data Access Object (DAO) Design Pattern in Java

### 📖 Description
The **DAO pattern** abstracts and encapsulates all access to a data source (e.g., database, file, API). It separates persistence logic from business logic, allowing developers to interact with data through a clean interface without worrying about underlying storage details.

![sequence diagram](/docs/mermaid-diagram-2026-03-04-204432.svg)

The sequence diagram shows a layered interaction where the client requests data through the service, which delegates persistence tasks to the DAO. The DAO communicates directly with the database, executes queries, and returns results. These results are converted into domain objects before being passed back to the service, which finally delivers them to the client. This design ensures separation of concerns, making the system more modular, testable, and maintainable. It highlights the DAO’s role as a bridge between business logic and the database, enabling clean, reusable, and flexible data access.

---

### ✅ Benefits
- **Separation of concerns**: Keeps business logic independent of persistence logic.
- **Flexibility**: Easy to switch databases or storage mechanisms.
- **Testability**: Business logic can be tested with mock DAOs.
- **Maintainability**: Centralized data access code simplifies updates.

### ⚠️ Tradeoffs
- **Extra layer of abstraction** adds complexity.
- **Performance overhead** if poorly designed.
- **Risk of over-engineering** for simple applications.

---

### 🔑 Key Components
- **Model Objects (Entities)**: Represent data (e.g., `User`, `Product`).
- **DAO Interface**: Defines operations (e.g., `UserDAO` with `getUserById()`).
- **DAO Implementation**: Contains actual persistence logic (e.g., JDBC, JPA).
- **Service/Business Layer**: Uses DAO to perform operations without knowing storage details.

---

### 🏗 Architecture Layout
This UML diagram represents a typical DAO (Data Access Object) implementation in a layered Java application. At the top, the Service namespace contains the `App` class, which acts as the entry point and orchestrator. It manages schema creation and deletion, initializes DAO instances, and performs operations such as adding, updating, and deleting customers. The `App` class interacts only with the `CustomerDao` interface, ensuring that business logic remains independent of persistence details.

Within the DAO namespace, the `Customer` class is a simple entity that models domain data with fields for `id`, `firstName`, and `lastName`. It includes constructors, getters, setters, and equality methods, making it a plain Java object (POJO) suitable for persistence. The `CustomerDao` interface defines the contract for data operations, including retrieving all customers, fetching by ID, and performing CRUD operations. Two concrete implementations exist: `InMemoryCustomerDao`, which uses a `HashMap` to store customers in memory, and `DbCustomerDao`, which relies on a `DataSource` to interact with a relational database. Both implementations adhere to the same interface, allowing the `App` class to switch between them seamlessly. The Database namespace contains the external `DataSource` dependency, which provides the connection to the underlying database.

![uml diagram](/docs/mermaid-diagram-2026-03-04-211719.svg)

The benefits of this design are clear. It enforces separation of concerns, keeping business logic decoupled from persistence logic. It provides flexibility, as the application can easily swap between in-memory and database-backed implementations. It also enhances testability, since the in-memory DAO can be used for unit testing without requiring a real database. Maintainability improves because persistence logic is centralized and standardized through the DAO interface.

However, there are tradeoffs. Introducing an extra abstraction layer adds complexity, which may be unnecessary for small applications. Poorly designed DAOs can introduce performance overhead, and maintaining multiple implementations requires strict adherence to the interface contract to avoid inconsistencies.

Best practices for DAO implementation include keeping DAO methods focused on CRUD operations, using dependency injection to manage DAO instances, and handling exceptions gracefully to avoid leaking database-specific details into the service layer. Entities should remain simple POJOs without persistence logic, and DAOs should be mockable for testing. For complex persistence needs, integrating ORM frameworks such as JPA or Hibernate is recommended, while lightweight DAOs are ideal for simpler or test-driven scenarios.


---

### 📌 Common Use Cases
- Enterprise applications with complex persistence needs.
- Systems requiring **database independence**.
- Applications needing **mockable data access** for testing.

---

### 🛠 Best Practices
- Keep DAO methods **focused** (CRUD operations).
- Use **interfaces** for flexibility and mocking.
- Apply **dependency injection** for managing DAO instances.
- Handle **exceptions gracefully** and avoid leaking database details.
- Prefer **ORM frameworks (e.g., JPA/Hibernate)** for complex persistence.
