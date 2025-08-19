# Contract Payment System 🚀

![Java](https://img.shields.io/badge/Java-17-blue) ![Build](https://img.shields.io/badge/build-passing-brightgreen) ![License](https://img.shields.io/badge/license-MIT-lightgrey)

## 📖 Description

This project simulates a system for managing **contracts with monthly installments**, applying interest and fees via an online payment service. It allows registering contracts, splitting them into installments, calculating interest and fees, and displaying all installments with due date and amount.

## ✨ Features

* Register contracts with number, date, and total value.
* Split contracts into multiple installments.
* Calculate interest and fees via online payment service.
* Print detailed installments with due date and final amount.
* Handle exceptions for invalid inputs (dates or negative values).

## 🗂 Project Structure

```
ContractSystem/
├─ src/
│  ├─ Main.java
│  ├─ model/
│  │  ├─ entities/
│  │  │  ├─ Contract.java
│  │  │  ├─ Installment.java
│  │  ├─ services/
│  │  │  ├─ ContractService.java
│  │  │  ├─ OnlinePaymentService.java
│  │  │  ├─ PaypalService.java
└─ bin/
```

## 🛠 Technologies Used

* Java 17
* Object-oriented programming (OOP)
* Interface and concrete implementation for payment services
* Exception handling
* LocalDate and date formatting

## 💻 How to Compile and Run

1. Open the terminal at the project root.
2. Compile all Java files:

```bash
javac -d bin src/model/entities/*.java src/model/services/*.java src/Main.java
```

3. Run the application:

```bash
java -cp bin Main
```

## 📝 Example Output

```
Enter contract data:
Contract number: 8028
Date (dd/MM/yyyy): 25/06/2018
Contract value: 600.00
Enter the number of installments: 3
Installments:
25/07/2018 - 206.04
25/08/2018 - 208.08
25/09/2018 - 210.12
```

## 👤 Author

* Developed by **Marco Lobo**

## 📄 License

MIT
