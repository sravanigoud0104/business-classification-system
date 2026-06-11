# 🏢 Business Classification System

A console-based Business Classification System built with **Core Java** that classifies and manages businesses by type, size, and location.

## 📌 Features

- ✅ Add businesses with auto-classification (Small / Medium / Large)
- 📋 View all businesses in a formatted table
- 🔍 Filter by Industry Type (IT, Retail, Healthcare, etc.)
- 📏 Filter by Size (Small / Medium / Large)
- 📍 Filter by Location (City)
- 📊 Summary Report (count by type, size, top revenue)
- 🗑️ Delete a business record

## 🧠 Classification Logic

| Size   | Revenue (Lakhs) | Employees |
|--------|-----------------|-----------|
| Small  | < 50            | < 50      |
| Medium | 50 – 499        | 50 – 249  |
| Large  | ≥ 500           | ≥ 250     |

## 🛠️ Technologies Used

- Java (Core Java)
- OOP Concepts (Classes, Encapsulation, Abstraction)
- Collections (ArrayList, Map)
- Java Streams & Lambda Expressions
- Comparator for sorting

## 📁 Project Structure

```
BusinessClassification/
├── Main.java               # Entry point with menu interface
├── Business.java           # Business model class
├── BusinessClassifier.java # Classification & filter logic
└── README.md
```

## ▶️ How to Run

1. Clone this repository
```bash
git clone https://github.com/your-username/business-classification-system.git
cd business-classification-system
```

2. Compile
```bash
javac *.java
```

3. Run
```bash
java Main
```

## 📷 Sample Output

```
============================================
      BUSINESS CLASSIFICATION SYSTEM       
============================================
✅ Business added! Classified as: Large
✅ Business added! Classified as: Small
...
```

## 📚 Concepts Practiced

- Object-Oriented Programming
- Java Streams and Lambda expressions
- Collectors.groupingBy for analytics
- ArrayList filtering and sorting
- Console-based menu system
