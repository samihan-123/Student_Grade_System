# 🎓 Student Grade Management System
### Console Based Java Project — Core Concepts Only

---

## 📌 About This Project

A fully functional **Student Grade Management System** built using **only core Java concepts** — no ArrayList, no File I/O libraries, no advanced OOP. Just pure fundamentals!

> ✅ Perfect for beginners to showcase on GitHub after learning core Java.

---

## 🧠 Java Concepts Used & Where

| Concept | Used In |
|---------|---------|
| `if` | Check empty arrays, validate marks, update highest/lowest |
| `if-else` | Pass/Fail status, grade color, found/not found |
| `if-else-if` | Grade calculation (A+/A/B/C/D/E/F), remark generation |
| `switch` | Main menu navigation, search type, grade distribution |
| `while` | Main menu loop — keeps running until user exits |
| `do-while` | Input validation — retries until valid input given |
| `for loop` | Add marks, display table, statistics, delete shift |
| `for-each` | Grade labels display, progress bar generation |
| `break` | Stop search loop when student is found |
| `continue` | Skip deleted/null entries while displaying |
| `return` | Exit method early when student not found |

---

## 🌟 Features

| # | Feature | Description |
|---|---------|-------------|
| 1 | ➕ Add Student | Add name + marks for 5 subjects, auto-calculates grade |
| 2 | 📋 View All | Color-coded table of all students |
| 3 | 🔍 Search | Search by ID or Name with break on found |
| 4 | ✏️ Update | Update name, marks, or both |
| 5 | 🗑️ Delete | Delete with confirmation + array shift |
| 6 | 🏆 Toppers | Top/lowest scorer + grade distribution bar chart |
| 7 | 📊 Statistics | Class average, pass/fail count, subject-wise averages |
| 8 | ✅ Validation | All inputs validated using do-while loops |
| 9 | 🎨 Colors | ANSI color-coded output for better readability |

---

## 📊 Grade System

| Percentage | Grade | Remark |
|-----------|-------|--------|
| 90 – 100 | A+ | Outstanding! |
| 80 – 89  | A  | Excellent! |
| 70 – 79  | B  | Very Good! |
| 60 – 69  | C  | Good |
| 50 – 59  | D  | Average |
| 40 – 49  | E  | Below Average |
| 0  – 39  | F  | Fail |

---

## 🗂️ Project Structure

```
StudentGradeSystem/
├── src/
│   └── studentgrade/
│       └── Main.java        ← All code in one file (single class)
├── .gitignore
└── README.md
```

---

## ▶️ How to Run

```bash
# Step 1: Go to src folder
cd StudentGradeSystem/src

# Step 2: Compile
javac studentgrade/Main.java

# Step 3: Run
java studentgrade.Main
```

---

## 🖥️ Sample Output

```
  +==========================================+
  |   STUDENT GRADE MANAGEMENT SYSTEM       |
  |        Console Based Java Project        |
  |    Using Core Java Concepts Only         |
  +==========================================+

  +----------------------------------+
  |          MAIN MENU               |
  +----------------------------------+
  |  1.  Add Student                 |
  |  2.  View All Students           |
  |  3.  Search Student              |
  |  4.  Update Student              |
  |  5.  Delete Student              |
  |  6.  Show Toppers                |
  |  7.  Show Statistics             |
  |  0.  Exit                        |
  +----------------------------------+
```

---

## 🚀 Upload to GitHub

```bash
cd StudentGradeSystem
git init
git add .
git commit -m "Student Grade Management System - Core Java Project"
git branch -M main
git remote add origin https://github.com/yourusername/StudentGradeSystem.git
git push -u origin main
```

---

## 👨‍💻 Author

**Your Name**
- GitHub  : [@yourusername](https://github.com/yourusername)
- LinkedIn: [Your LinkedIn](https://linkedin.com/in/yourprofile)

---

> ⭐ Star this repo if it helped you learn Java!