# WanderLuxe 🌴✨

Welcome to **WanderLuxe**! I built this project to serve as a premium, boutique vacation agency portal.

My goal here wasn't just to build another generic CRUD app. I wanted to create a polished, luxury-oriented travel platform that demonstrates a clean backend architecture, secure booking flows, and a really elegant, responsive frontend.

## 🛠️ The Tech Stack

I kept the stack modern and robust, splitting it between a Java backend and a React frontend, all manageable within a single workspace.

**Backend:**
* **Java 21** & **Spring Boot 3.x**
* **Spring Security** (JWT-based authentication)
* **PostgreSQL** (The single source of truth)
* **Flyway** (For database migrations and version control)
* **Spring Data JPA** **Frontend:**
* **React** (via Vite)
* **Redux Toolkit** (For predictable state management)
* **Tailwind CSS** (For that premium, custom design system)
* **Axios** & **React Router**
* **Framer Motion** (For restrained, luxury animations)

## 🏗️ Architecture & Philosophy

I'm a big believer in letting the business domain drive the application, not the framework.

I structured the backend using a clean, layered architecture: `Model -> Repository -> Service -> Controller`.
* **The Domain Layer** is the heart of the app. All the core business rules (like making sure a booking doesn't start in the past, or that a package doesn't overbook) live here, completely isolated from HTTP requests or database specifics.
* **The API Layer** is kept intentionally thin. Controllers basically just catch the request, pass it to the service layer, and return the response.
* **Persistence** is handled cleanly by mapping JPA entities to my pure domain models so the core logic doesn't get tangled up with database annotations.

## ✨ Core Features

* **Authentication & Authorization:** Secure, role-based access. Users get a personalized dashboard; Admins get the keys to the kingdom.
* **The Public Catalog:** A visually rich browsing experience for discovering high-end destinations and vacation packages.
* **Smart Booking Engine:** A robust booking flow that enforces real-world business rules (capacity limits, date availability, overlapping reservation checks).
* **User Dashboard:** Customers can log in, view their upcoming trips, and manage cancellations.
* **Admin Portal:** A dedicated, protected workspace where agency staff can add new destinations, toggle package availability, and manage customer bookings.

## 🚀 Getting Started

*(Note: Update this section with your specific run commands once your environment is finalized!)*

1. **Clone the repo** and open the root folder in IntelliJ (or your preferred IDE).
2. **Database:** Ensure PostgreSQL is running. Flyway will automatically handle the schema creation on startup.
3. **Backend:** Run the Spring Boot application from the `main` directory.
4. **Frontend:** Navigate to `/vacation-agency-frontend`, run `npm install`, and then `npm run dev`.

## 🔮 What's Next?
While the core booking flow and admin portals are solid, I'm planning to add:
* Payment provider integration (Stripe)
* Refresh tokens for longer, secure sessions
* An analytics dashboard for the admin portal
* Image upload capabilities for the destination managers

---
*Feel free to poke around the code, and if you have any questions or feedback, let me know!*