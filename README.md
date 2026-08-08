# OneToMany / ManyToOne Bidirectional Mapping — Hibernate

A Java Maven project demonstrating **bidirectional One-To-Many / Many-To-One** association mapping using **Hibernate 5** (JPA) with a **MySQL** database.

---

## Table of Contents

- [Overview](#overview)
- [Project Structure](#project-structure)
- [Entity Relationship](#entity-relationship)
- [Technologies Used](#technologies-used)
- [Prerequisites](#prerequisites)
- [Database Configuration](#database-configuration)
- [How to Run](#how-to-run)
- [Classes Description](#classes-description)

---

## Overview

This project shows how two JPA entities — `Merchant` and `Product` — are linked through a **bidirectional relationship**:

- A **Merchant** can have **many Products** (`@OneToMany`)
- A **Product** belongs to **one Merchant** (`@ManyToOne`)

The `Product` side owns the foreign key column (`merchant_id`), while the `Merchant` side uses `mappedBy` to reference it. Cascade type `ALL` ensures that saving a `Merchant` automatically saves all its associated `Product` records.

---

## Project Structure

```
OneToManyOrManyToOneBi_Project/
├── pom.xml
└── src/
    └── main/
        ├── java/
        │   └── com/dcl/
        │       ├── Merchant.java               # Entity — One side
        │       ├── Product.java                # Entity — Many side
        │       ├── SaveMerchantAndProducts.java # Persists a Merchant with Products
        │       ├── FetchAllMerchant.java        # Fetches all Merchants from DB
        │       └── TestCFG.java                # Tests persistence unit configuration
        └── resources/
            └── META-INF/
                └── persistence.xml             # JPA/Hibernate configuration
```

---

## Entity Relationship

```
Merchant (1) ───────────────── (*) Product
   id                               id
   name                             name
   phone                            brand
   gst_no                           category
   email                            cost
   password                         merchant_id  ← FK
```

### Merchant.java

```java
@OneToMany(mappedBy = "merchant", cascade = CascadeType.ALL)
private List<Product> product;
```

### Product.java

```java
@ManyToOne
@JoinColumn
private Merchant merchant;
```

---

## Technologies Used

| Technology         | Version        |
|--------------------|----------------|
| Java               | 8+             |
| Hibernate Core     | 5.6.15.Final   |
| JPA                | 2.1            |
| MySQL Connector/J  | 8.0.28         |
| Maven              | 3.x            |
| MySQL              | 5.x / 8.x      |

---

## Prerequisites

- JDK 8 or above installed
- Apache Maven installed
- MySQL Server running locally on port `3306`
- IDE (Eclipse / IntelliJ IDEA) — optional

---

## Database Configuration

Update `src/main/resources/META-INF/persistence.xml` with your MySQL credentials:

```xml
<property name="javax.persistence.jdbc.url"
    value="jdbc:mysql://localhost:3306/oneTomanyOrManyToOne_Bidb?createDatabaseIfNotExist=true" />
<property name="javax.persistence.jdbc.user" value="root" />
<property name="javax.persistence.jdbc.password" value="your_password" />
```

> The database `oneTomanyOrManyToOne_Bidb` is created automatically on first run thanks to the `createDatabaseIfNotExist=true` parameter.  
> `hibernate.hbm2ddl.auto` is set to `update`, so tables are created/updated automatically.

---

## How to Run

1. **Clone the repository**
   ```bash
   git clone https://github.com/Vidwath-Dev/OneToManyOrManyToOneBiMapping-Hibernate.git
   cd OneToManyOrManyToOneBiMapping-Hibernate
   ```

2. **Update database credentials** in `persistence.xml`

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the desired main class** from your IDE or via Maven:

   - `TestCFG.java` — verifies the persistence unit connects successfully
   - `SaveMerchantAndProducts.java` — saves a sample Merchant with 3 Products
   - `FetchAllMerchant.java` — retrieves and prints all Merchants from the database

---

## Classes Description

| Class | Purpose |
|-------|---------|
| `Merchant` | JPA entity representing a merchant. Holds a `List<Product>` mapped with `@OneToMany`. Includes a `@NamedQuery` for fetching all merchants. |
| `Product` | JPA entity representing a product. Holds a `Merchant` reference mapped with `@ManyToOne` and owns the join column (`merchant_id`). |
| `SaveMerchantAndProducts` | Demo class that creates one `Merchant` and associates three `Product` objects, then persists them all in a single transaction. |
| `FetchAllMerchant` | Demo class that fetches all `Merchant` records using JPQL and prints them to the console. |
| `TestCFG` | Minimal test to verify the `EntityManagerFactory` initialises correctly with the configured persistence unit. |

---

## Key Concepts Demonstrated

- **Bidirectional mapping** — both entities are aware of each other
- **`mappedBy`** — avoids duplicate join columns; the `Product` side owns the FK
- **`CascadeType.ALL`** — child `Product` records are persisted/deleted with the parent `Merchant`
- **JPQL** — used in `FetchAllMerchant` to query entities
- **`@NamedQuery`** — pre-defined JPQL query declared on the `Merchant` entity
