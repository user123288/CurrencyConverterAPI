# 💱 Currency Converter (API)

A Java Swing desktop application that performs **real-time currency conversion** using the **ExchangeRate-API**. The application fetches live exchange rates from the internet, parses JSON data using **Google Gson**, and displays accurate conversion results through a simple and user-friendly interface.

---

## 📌 Internship Details

- **Intern Name:** Abhay Sharma
- **Intern ID:** CITS6863
- **Organization:** CodeITSolution
- **Internship Duration:** 4 Weeks
- **Project:** Currency Converter (API)

---

## 📖 About the Project

The Currency Converter (API) is a desktop application developed using **Java Swing** that allows users to convert one currency into another using live exchange rates. Instead of storing exchange rates locally, the application retrieves the latest currency values from the **ExchangeRate-API**, ensuring accurate and up-to-date conversions.

This project demonstrates practical implementation of Java programming concepts, including GUI development, REST API integration, JSON parsing using Google Gson, configuration file management, exception handling, and object-oriented programming.

---

## ✨ Features

- 🌍 Live Currency Conversion
- 💱 Supports Multiple International Currencies
- ⚡ Real-Time Exchange Rates
- 🖥️ Simple and User-Friendly Interface
- ✔️ Input Validation
- 🔐 Secure API Key Management using `config.properties`
- 📦 JSON Parsing using Google Gson
- ☕ Java Swing Based Desktop Application

---

## 🛠 Technologies Used

- Java
- Java Swing
- ExchangeRate-API
- Google Gson
- Eclipse IDE
- Git
- GitHub

---

## 📂 Project Structure

```text
CurrencyConverterAPI/
│
├── src/
│   ├── Main.java
│   ├── CurrencyConverterUI.java
│   ├── CurrencyService.java
│   └── ConfigLoader.java
│
├── lib/
│   └── gson-2.14.0.jar
│
├── config/
│   ├── config.example.properties
│   └── config.properties
│
├── docs/
│   └── Currency_Converter_Project_Report_Abhay_Sharma.docx
│
├── screenshots/
│   ├── Main_window.png
│   ├── conversion_result.png
│   ├── currency_changes.png
│   ├── output_after_change.png
│   └── invalid_input.png
│
├── README.md
└── .gitignore
```

---

## ⚙️ Requirements

- Java JDK 11 or above
- Eclipse IDE
- Google Gson Library
- Internet Connection
- ExchangeRate-API Key

---

## 🔑 API Configuration

Create a file named:

```properties
config/config.properties
```

Add your API key:

```properties
api.key=YOUR_API_KEY
```

> **Note:** Do not upload `config.properties` to GitHub. Instead, upload `config.example.properties` without your actual API key.

---

## ▶️ Installation & Usage

1. Clone this repository.
2. Open the project in Eclipse IDE.
3. Add the Gson JAR file to the project's Build Path.
4. Create `config/config.properties` and add your API key.
5. Run `Main.java`.
6. Enter the amount.
7. Select the source and destination currencies.
8. Click **Convert** to get the live exchange rate.

---

## 📚 Learning Outcomes

During this project, I gained practical experience in:

- Java Swing GUI Development
- REST API Integration
- JSON Parsing using Google Gson
- Object-Oriented Programming
- Exception Handling
- Configuration File Management
- API Integration
- Git & GitHub Version Control

---

## 🚀 Future Enhancements

- 🌙 Dark Mode Support
- 🔄 Currency Swap Button
- 📈 Exchange Rate History
- ⭐ Favorite Currency Pairs
- 💾 Offline Cached Exchange Rates
- 🎨 Enhanced User Interface

---

## 👨‍💻 Author

**Abhay Sharma**

- **Intern ID:** CITS6863
- **Email:** abhay202136@gmail.com
- **GitHub:** https://github.com/user123288

---

## 📄 License

This project was developed as part of the **Java Programming Internship** at **CodeITSolution** for learning and educational purposes.

---

### ⭐ If you found this project useful, consider giving it a **Star** on GitHub!