# 🛒 Web Automation Task – Checkout Flow Validation  

This project implements an **automated test** to validate the **checkout process workflow** of the [Practice Software Testing Demo Application](https://practicesoftwaretesting.com/).  
The automation framework is built using **Selenium WebDriver** and **TestNG**, following a **data-driven testing approach** for reliability and reusability.  

---

## 📌 Task Objective  
The goal is to ensure functional consistency and reliability of the **checkout flow**, from product selection to order confirmation, with support for multiple test datasets.

---

## ⚙️ System Under Test (SUT)  
- Application URL: [https://practicesoftwaretesting.com/](https://practicesoftwaretesting.com/)  

---

## 🚀 Scope / Automated User Flow  
1. **Product Selection & Cart Addition**  
   - Navigate to the product catalog.  
   - Select a product *(parameterized for multiple products)*.  
   - Add the selected product to the shopping cart.  

2. **Checkout Process**  
   - Proceed to the checkout page.  

3. **Shipping & Billing Information**  
   - Input shipping and billing details *(parameterized)*.  

4. **Order Completion**  
   - Submit the order.  
   - Verify that the confirmation page/message is displayed with an invoice number.  

---

## ✅ Verification Points  
- Product successfully added to the cart.  
- Checkout page loads correctly.  
- Order confirmation message is displayed.  

---

## 📂 Project Structure  
├── src/test/java/Pages # Page Object Models (POM)
├── src/test/java/Tests # Test classes with TestNG
├── src/test/resources/TestData # Test data files (e.g., Excel/CSV/JSON)
├── reports/ # Test execution reports
└── README.md # Documentation

yaml
Copy code

---

## 🔑 Requirements  
- **Java 8+**  
- **Maven**  
- **TestNG**  
- **Selenium WebDriver**  
- A browser driver (e.g., ChromeDriver)  

---

## ▶️ How to Run the Tests  
1. Clone the repository:  
   ```bash
   git clone https://github.com/LojainEmad/PayskyTesting
   cd your-repo
Install dependencies:

bash
Copy code
mvn clean install
Run the TestNG suite:

bash
Copy code
mvn test
View the execution report in:

bash
Copy code
/reports/testng-report.html
📊 Deliverables
Automated test script(s) covering the checkout flow.

Data-driven implementation for multiple datasets.

Test execution report with pass/fail results.

🎥 Demo
You can view a recorded demo of the test execution here:
👉 Google Drive Demo Link
