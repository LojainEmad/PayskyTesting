# 🛒 Web Automation Task – Checkout Flow Validation  

This project implements an **automated test suite** to validate the **checkout process workflow** of the [Practice Software Testing Demo Application](https://practicesoftwaretesting.com/).  
The framework is built with **Selenium WebDriver** and **TestNG**, using a **data-driven testing approach** for scalability, reliability, and reusability.  

---

## 📌 Objective  
Validate the **end-to-end checkout flow** to ensure functional consistency and reliability, from product selection to order confirmation, across multiple test datasets.  

---

## ⚙️ System Under Test (SUT)  
- **Application URL**: [https://practicesoftwaretesting.com/](https://practicesoftwaretesting.com/)  

---

## 🚀 Automated User Flow  
1. **Product Selection & Cart Addition**  
   - Navigate to the product catalog.  
   - Select a product *(parameterized for multiple products)*.  
   - Add the selected product to the cart.  

2. **Checkout Process**  
   - Proceed to the checkout page.  

3. **Shipping & Billing Information**  
   - Input shipping and billing details *(parameterized)*.  

4. **Order Completion**  
   - Submit the order.  
   - Validate confirmation message & invoice number.  

---

## ✅ Verification Points  
- Product successfully added to the cart.  
- Checkout page loads correctly.  
- Order confirmation message & invoice number displayed.  

---

## 📂 Project Structure  

```
├── src/test/java/Pages         # Page Object Models (POM)  
├── src/test/java/Tests         # Test classes with TestNG  
├── src/test/resources/TestData # Test data files (Excel/CSV/JSON)  
├── reports/                    # Test execution reports  
└── README.md                   # Documentation  
```

---

## 🔑 Requirements  
- **Java 8+**  
- **Maven**  
- **TestNG**  
- **Selenium WebDriver**  
- **Browser driver** (e.g., ChromeDriver)  

---

## ▶️ How to Run the Tests  

1. **Clone the repository:**  
   ```bash
   git clone https://github.com/LojainEmad/PayskyTesting
   cd PayskyTesting
   ```

2. **Install dependencies:**  
   ```bash
   mvn clean install
   ```

3. **Run the TestNG suite:**  
   ```bash
   mvn test
   ```

4. **View the report:**  
   Open:
   ```
   /reports/testng-report.html
   ```

---

## 📊 Deliverables  
- Automated scripts covering the checkout flow.  
- Data-driven testing implementation with multiple datasets.  
- Test execution reports with pass/fail status.  

---

## 🎥 Demo  
You can view a recorded demo of the test execution here:  
👉 [Google Drive Demo Link](https://drive.google.com/file/d/1X_Wt8iyyS_RKhvBgA4LgjLojXVFnDkM3/view?usp=drive_link)  

---
