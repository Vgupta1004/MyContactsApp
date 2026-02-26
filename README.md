# MyContacts App - UC1: User Registration

## Project Overview
A Java-based console application demonstrating **Object-Oriented Design** and **Design Patterns** through a contact management system.

---

## UC1: User Registration
Allows users to create accounts with real-time validation and secure password hashing.



### **Design Patterns Used**
* **Builder**: Manages complex object construction in `UserBuilder`.
* **Factory**: Decouples the instantiation of `FreeUser` and `PremiumUser`.
* **Singleton**: Ensures a single `UserRepository` persists data during the session.

---

## Modular Structure
Components are organized into specialized packages for better maintainability:

* **`model`**: Core entities (`User`, `FreeUser`, `PremiumUser`).
* **`builder` & `factory`**: Creational logic.
* **`validation`**: Specialized classes for Email, Phone, and Password rules.
* **`util`**: Security utilities (SHA-256 Hashing).

---

## Key Features
* **Real-time Validation**: Users receive immediate feedback and re-prompts for invalid inputs.
* **Security**: Passwords are never stored in plain text.
