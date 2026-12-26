# HNLBS Store: Backend

REST API for HNLBS, an online fashion store, built with Spring Boot, Hibernate and MySQL. It serves the Angular storefront and admin dashboard in [frontend](../frontend).

## Features

- **Catalog:** products with sizes and color groups, categories, brands, images, reviews, top-rated and recommended products
- **Search:** by name, SKU and price range, with pagination for products and orders, plus dynamic order filters built on JPA Specifications
- **Flash sales:** create sales and assign products to them
- **Cart and wishlist:** stored per customer
- **Orders:** cash on delivery, online payment, order tracking and status updates
- **Payments:** OPay cashier integration, with HMAC-SHA512 signed requests to check payment status
- **Promo codes and shipping:** codes linked to customers, shipping fees by country and city
- **Authentication:** JWT for customers and administrators, with stateless Spring Security sessions

## Tech stack

| Area | Tools |
|---|---|
| Language | Java 8 |
| Framework | Spring Boot 2.4, Spring Web, Spring Security, Spring Data JPA |
| Persistence | Hibernate, MySQL |
| API documentation | Swagger annotations (Springfox 3) |
| Build | Maven |

## Project structure

```
src/main/java/com/hanlbs/app
├── config/       Security, JWT and CORS
├── controller/   REST controllers and global exception handler
├── dto/          Request and response objects, search filters
├── exceptions/   Custom exceptions
├── model/        JPA entities
├── repo/         Spring Data repositories
├── service/      Business logic and payment requests
└── utils/        Image storage
```

## Main endpoints

All paths start with `/hanlbs`.

| Path | Purpose |
|---|---|
| `/api` | Products, search, flash sales, reviews and images |
| `/category`, `/brands` | Categories and brands |
| `/CustomerLogin`, `/customerRegister` | Customer accounts |
| `/cart`, `/CustomerWishList` | Cart and wishlist |
| `/orderApi` | Orders, payment and tracking |
| `/customerapi` | Customer and shipping details |
| `/PromoCodeAPI`, `/ShippingFeesAPI` | Promo codes and shipping fees |

## Getting started

Requirements: JDK 8, Maven and MySQL.

1. Create the database. Hibernate creates the tables on first run.

   ```sql
   CREATE DATABASE hanlbs;
   ```

2. Set your own values as environment variables. They override `application.properties`.

   ```bash
   export SPRING_DATASOURCE_USERNAME=your_user
   export SPRING_DATASOURCE_PASSWORD=your_password
   export JWT_SECRET=your_long_random_secret
   export IMAGE_PATH=/path/to/images/
   export LOGGING_FILE_NAME=logs/app.log
   ```

3. Run the application.

   ```bash
   mvn spring-boot:run
   ```

The API runs at `http://localhost:8080/hanlbs`.

### Access rules

| Access | Endpoints |
|---|---|
| Public | Catalog, brands, categories, shipping fees, login and customer registration |
| Signed-in customer | Own cart, wishlist, orders and profile |
| Administrator | Everything else |

A new endpoint is limited to administrators until it is added to `WebSecurityConfig`.

### First admin account

`/userRegister` creates dashboard accounts and accepts requests only from a signed-in administrator. Add the first administrator directly to the users table, with `admin` set to true and a BCrypt-hashed password.

## Author

Hossam Ahmed, [LinkedIn](https://linkedin.com/in/hossamjava)
