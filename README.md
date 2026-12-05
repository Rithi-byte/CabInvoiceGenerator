# Cab Invoice Generator

A subscription-based cab service where customers book rides throughout the month and pay a single consolidated bill at the end of the month. This project is built using **Test-Driven Development (TDD)**: every feature starts with a failing JUnit test, followed by the minimal implementation to make it pass, and then refactoring.

---

## Problem Statement

The invoice generator calculates fares for individual rides and produces a monthly invoice for each customer, based on the distance travelled and the time taken.

---

## Use Cases

| Step | Feature | Description |
|------|---------|-------------|
| 1 | Calculate Fare | Given distance and time, return the total fare for the journey. |
| 2 | Multiple Rides | Accept multiple rides and calculate the aggregate total fare. |
| 3 | Enhanced Invoice | Return total number of rides, total fare and average fare per ride. |
| 4 | Invoice Service | Given a user ID, fetch the user's rides from the `RideRepository` and return the invoice. |
| 5 | Premium Rides (Bonus) | Support Normal and Premium ride categories with different pricing. |

---

## Fare Rules

| Ride Category | Cost per km | Cost per minute | Minimum Fare |
|---------------|-------------|-----------------|--------------|
| Normal        | Rs. 10      | Rs. 1           | Rs. 5        |
| Premium       | Rs. 15      | Rs. 2           | Rs. 20       |

**Fare formula:**

```
fare = max(distance × costPerKm + time × costPerMinute, minimumFare)
```

---

## Tech Stack

- **Language:** Java 21
- **Build Tool:** Maven
- **Testing:** JUnit 5 (Jupiter)
- **IDE:** IntelliJ IDEA

---

## Project Structure

```
CabInvoiceGenerator
├── pom.xml
└── src
    ├── main
    │   └── java
    │       └── com/bridgelabz/cabinvoice
    │           ├── InvoiceGenerator.java
    │           ├── Ride.java
    │           ├── RideCategory.java
    │           ├── Invoice.java
    │           ├── RideRepository.java
    │           └── InvoiceService.java
    └── test
        └── java
            └── com/bridgelabz/cabinvoice
                ├── InvoiceGeneratorTest.java
                └── InvoiceServiceTest.java
```

---

## Getting Started

### Prerequisites
- JDK 21 or later
- Maven 3.8 or later

### Clone the repository
```bash
git clone https://github.com/Rithi-Byte/CabInvoiceGenerator.git
cd CabInvoiceGenerator
```

### Run the tests
```bash
mvn test
```

Or, in IntelliJ IDEA, right-click the `src/test/java` folder and select **Run 'All Tests'**.

---

## TDD Workflow

Each use case follows the **Red → Green → Refactor** cycle:

1. **Red:** Write a failing test that describes the expected behaviour.
2. **Green:** Write the minimum code needed to make the test pass.
3. **Refactor:** Improve the design while keeping all tests passing.

---

## Branching Strategy

| Branch | Purpose |
|--------|---------|
| `main` | Stable, reviewed code |
| `develop` | Integration branch for completed features |
| `feature/cabInvoiceGenerator` | Active development of the use cases |

---

## Author

**Rithika S**