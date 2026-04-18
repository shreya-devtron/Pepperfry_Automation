# 🛒 Pepperfry Automation Testing Project

## 📌 Overview
This project automates the Pepperfry website using Selenium WebDriver with Java.  
It covers basic user interactions like homepage validation and navigation using Page Object Model (POM).

---

## 🧰 Tech Stack
- Java
- Selenium WebDriver
- TestNG
- Maven
- Git & GitHub

---

## 📂 Framework Structure
base → Driver setup  
pages → Page classes (HomePage, ProductListingPage, etc.)  
tests → Test classes  
utils → Utility classes (Waits, Config, Screenshots)

---

## 🧪 Test Cases Implemented

### ✅ Test Case 1: Verify Homepage Loads
- Launch website  
- Handle popup  
- Validate page title  

**Result:** Passed ✅

---

### ❌ Test Case 2: Verify Navigation to Furniture
- Handle popup  
- Click Furniture menu  
- Validate navigation  

**Result:** Failed ❌ (Due to dynamic URL behavior)

---

## ⚠️ Challenges Faced
- Dynamic login popups  
- Hover-based navigation  
- Unstable URL for validation  

---

## 💡 Improvements
- Replace URL validation with UI element validation  
- Add more test coverage (filters, cart, product validation)

---

## ▶️ How to Run
1. Clone the repo  
2. Open in IntelliJ  
3. Run `testng.xml`  

---

## 📌 Author
Shreya
