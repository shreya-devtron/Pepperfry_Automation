# 🚀 Pepperfry Automation Testing Framework

## 📌 Overview
This project automates key user interactions on the Pepperfry website using Selenium WebDriver with Java.  
It follows the Page Object Model (POM) design pattern to ensure maintainability and scalability.

---

## 🧰 Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- Git & GitHub

---

## 📂 Framework Design
The project is structured using Page Object Model:

- **base** → WebDriver initialization (BaseTest)  
- **pages** → Page classes (HomePage, ProductListingPage, etc.)  
- **tests** → Test classes (TestNG)  
- **utils** → Utility classes (Waits, Config, Screenshots)  

---

## 🧪 Test Scenarios Covered

### ✅ Homepage Load Validation
- Launch application  
- Handle dynamic popups  
- Validate page title  

**Status:** Passed ✔

---

### ❌ Category Navigation Validation
- Handle popup  
- Navigate to Furniture category  
- Validate navigation  

**Status:** Failed ✖  
**Reason:** Application uses dynamic URLs, making URL-based validation unreliable.

---

## ⚠️ Challenges
- Dynamic login popups  
- Hover-based navigation menus  
- Dynamic URLs affecting assertions  

---

## 💡 Improvements
- Replace URL validation with UI element validation  
- Add test scenarios for filters, product details, and cart validation  
- Integrate reporting (Extent Reports)

---

## ▶️ Execution Steps
1. Clone the repository  
2. Import as Maven project in IntelliJ  
3. Run `testng.xml`  

---

## 📌 Key Highlights
- Implemented Page Object Model (POM)  
- Used Explicit Waits for dynamic elements  
- Handled popups using multiple strategies  
- Designed scalable automation framework  

---

## 👩‍💻 Author
Shreya
