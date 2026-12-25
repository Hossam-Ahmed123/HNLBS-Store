# HNLBS Store

Full stack online fashion store: an Angular storefront and admin dashboard, with a Spring Boot REST API and a MySQL database.

| Folder | Contents | Stack |
|---|---|---|
| [`frontend`](frontend) | Storefront and admin dashboard | Angular 10, TypeScript, Bootstrap, Angular Material |
| [`backend`](backend) | REST API | Java 8, Spring Boot 2.4, Spring Security, Hibernate, MySQL |

## Features

- Product catalog with categories, brands, sizes, colors, reviews and search
- Cart, wishlist and flash sales
- Checkout with promo codes, shipping fees by city, cash on delivery and online payment through OPay
- JWT authentication for customers and administrators
- Admin dashboard for products, orders, shipping, promo codes and customers

## Getting started

1. Set up and run the API: see [backend/README.md](backend/README.md).
2. Run the Angular app: see [frontend/README.md](frontend/README.md).

The configuration files contain placeholders such as `PUT_YOUR_DB_PASSWORD_HERE`. Set your own values and do not commit them.

## Author

Hossam Ahmed, [LinkedIn](https://linkedin.com/in/hossamjava)
