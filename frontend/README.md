# HNLBS Store: Frontend

Angular storefront and admin dashboard for HNLBS, an online fashion store. It consumes the REST API in [backend](../backend), built with Spring Boot and MySQL.

## Features

**Storefront**

- Browse products by department, category and brand
- Product page with image carousel, zoom, color variants, sizes, ratings and reviews
- Cart for guests (kept in the browser) and signed-in customers (kept on the server)
- Wishlist, flash sales and recommended products
- Checkout with shipping fees by city, promo codes, cash on delivery and online payment
- Customer registration, login, profile and order history

**Admin dashboard**

- Products, sizes, categories and brands
- Flash sales and the products assigned to them
- Orders and order status
- Shipping fees and promo codes
- Customers and newsletter subscriptions

## Tech stack

| Area | Tools |
|---|---|
| Framework | Angular 10, TypeScript 4, RxJS 6 |
| UI | Bootstrap 4, ng-bootstrap, ngx-bootstrap, Angular Material, Font Awesome |
| Forms and routing | Reactive Forms, Angular Router, lazy-loaded feature module |
| Access control | Route guards for signed-in users and user types, JWT sent with API requests |

## Project structure

```
src/app
├── admin/           Admin dashboard and its pages
├── cart/            Shopping cart
├── landingPage/     Store home page
├── lazy-loading/    Feature module and all routes
├── order/           Payment status, success and failure pages
├── order-complete/  Checkout
├── products/        Category, brand and product pages
├── services/        API services
├── Shared/          Header and footer
└── *.guard.ts       Route guards
```

The `projects`, `messanger` and related modules come from an earlier project (Tazweed) and are not part of the store.

## Getting started

Requirements: a Node.js version supported by Angular 10 (12 LTS) and a running instance of the [backend](../backend).

```bash
git clone https://github.com/Hossam-Ahmed123/HNLBS-Store.git
cd HNLBS-Store/frontend
npm install
npm start
```

The app runs at `http://localhost:4200`. The API address is set in `src/app/services/user.service.ts` and in the image URLs of the templates. Change it to your own backend, for example `http://localhost:8080/hanlbs`.

### Known issue

`ngx-export-as` 1.13.0, the version in `package-lock.json`, needs a newer Angular version than 10, so the build currently fails with type errors from that package. It is used only for exporting pages to files.

## Author

Hossam Ahmed, [LinkedIn](https://linkedin.com/in/hossamjava)
