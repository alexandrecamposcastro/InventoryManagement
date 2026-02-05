# Inventory Management System (Spring Boot & Thymeleaf)

A full-stack enterprise application designed for real-time inventory tracking and product management. This project bridges a high-performance **Spring Boot 3** backend with a dynamic **Thymeleaf** frontend, ensuring a seamless flow between data persistence and user interaction.

## Architectural Patterns

The application follows a strictly decoupled architecture to ensure scalability:

* **Fullstack Integration:** Uses **Thymeleaf** as the template engine to render server-side views (`inventory.html`), providing a responsive and SEO-friendly interface.
* **Service Layer Pattern:** Centralizes business logic, ensuring that the controllers remain thin and focused only on request routing.
* **DTO (Data Transfer Object) Strategy:** Used for all data entry and exit points, protecting core entities and optimizing payload size.
* **Global Exception Handling:** Implementation of `@ControllerAdvice` to manage business rule violations and provide clear feedback to the user.

## Tech Stack

* **Backend:** Java 17, Spring Boot 3.x
* **Frontend:** Thymeleaf (Server-side rendering), HTML5, CSS3
* **Persistence:** Spring Data JPA / Hibernate
* **Database:** H2 (In-memory for development) / Support for SQL Databases
* **Validation:** Jakarta Bean Validation
* **Build Tool:** Maven

## Key Features

* **Dynamic Dashboard:** Real-time visualization of stock levels and product details via `inventory.html`.
* **Robust CRUD:** Full management of the product lifecycle with automated data validation.
* **Smart Validation:** Prevents negative stock, duplicate entries, and invalid data types through backend constraints.
* **Clean API Design:** RESTful endpoints available for external integrations alongside the web interface.

## Project Structure

* `src/main/java/.../controller`: Web and REST controllers.
* `src/main/java/.../service`: Business logic and inventory rules.
* `src/main/java/.../model`: Database entities.
* `src/main/java/.../dto`: Data containers for API safety.
* `src/main/resources/templates`: Server-side HTML templates (**Thymeleaf**).
* `src/main/resources/static`: CSS and JS assets for the frontend.

## Installation & Setup

1.  **Clone the repository:**
    ```bash
    git clone [https://github.com/alexandrecamposcastro/InventoryManagement.git](https://github.com/alexandrecamposcastro/InventoryManagement.git)
    ```
2.  **Build and Install:**
    ```bash
    mvn clean install
    ```
3.  **Run:**
    ```bash
    mvn spring-boot:run
    ```
4.  **Access:** Open `http://localhost:8080/inventory` in your browser.

---
**Lead Developer:** [Alexandre Campos Castro](https://github.com/alexandrecamposcastro)
