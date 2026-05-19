# RESTful API Architecture

This document describes the architecture and data flow of our RESTful API. The system is designed using a layered architecture to ensure separation of concerns, scalability, and maintainability.

## 🏗️ System Overview

The main communication flow occurs between the **Frontend** and the **Backend**:
* **Request:** The Frontend sends HTTP requests to the Backend.
* **Response:** The Backend processes the request and returns the appropriate response.

### Infrastructure and Deployment
* **Backend:** The application is deployed on **Render**.
* **Database:** The database (which contains the `Tabela Usuario` or User Table) is hosted on **Aiven**.

---

## ⚙️ Backend Internal Structure and Layers

The Backend is structured into the following sequential layers:

### 1. Controllers
* **Example Component:** `UsuarioController`
* **Description:** This is the API's entry layer. Its main responsibility is to receive HTTP requests from the Frontend and route them to the corresponding *Services*, where the business rules are applied.

### 2. Error Handler
* The Controllers layer is connected to a global **Error Handler**.
* **Description:** Responsible for intercepting application failures and returning standardized responses.
* **Generates:** `ErrorMessage` and handles the `Exception` objects thrown by the system.

### 3. Services
* **Example Component:** `UsuarioService`
* **Description:** The core of the application. This layer contains all the business rules and system logic. It processes the data received from the controllers and coordinates calls to the repositories.

### 4. Repository
* **Example Component:** `UsuarioRepository`
* **Description:** The layer responsible for data abstraction and direct interaction with the database. It executes CRUD (Create, Read, Update, Delete) operations, isolating the SQL or ORM code from the business logic layer.

### 5. Database (Banco de Dados)
* **Example Component:** `Tabela Usuario` (User Table)
* **Description:** Where data is securely persisted. As mentioned, this infrastructure is hosted and managed through **Aiven**.
