# Personal Expense Tracker

A Java command-line application that helps students track their everyday expenses, manage spending, and view monthly summaries.

## The Problem

Students often lose track of their everyday spending, making it difficult to understand where their money goes. Small purchases such as food, transportation, and entertainment can add up quickly. This project provides a simple way to record expenses and monitor spending.

## How It Works

The Personal Expense Tracker is a menu-based Java application. Users can:

1. Add a new expense with a name, amount, category, and date.
2. View all recorded expenses.
3. Calculate total spending.
4. Edit an existing expense.
5. Delete an expense.
6. View a monthly spending summary.
7. Save expenses automatically to a file so they remain available when the program is reopened.

## System Diagram

![Personal Expense Tracker System Diagram](docs/system-diagram.png)

## Technology Stack

- **Language:** Java
- **Data Storage:** Text file (`expenses.txt`)
- **Java Libraries:** ArrayList, Scanner, File, FileWriter, LocalDate, YearMonth
- **Development Environment:** Visual Studio Code
- **Version Control:** Git and GitHub

## Project Structure

```text
personal-expense-tracker/
├── docs/
│   ├── system-diagram.png
│   ├── system-diagram.drawio
│   └── Personal Expense Tracker - Eisenhower Matrix.pdf
├── src/
│   ├── Main.java
│   └── Expense.java
├── README.md
└── .gitignore
```

## How to Run the Project

**Requirements:** Java JDK 8 or newer.

1. Clone the repository:

```bash
git clone https://github.com/mekeal08/personal-expense-tracker.git
```

2. Open the project folder:

```bash
cd personal-expense-tracker
```

3. Compile the Java files:

```bash
mkdir -p out
javac -d out src/*.java
```

4. Run the application:

```bash
java -cp out Main
```

## Example Input and Output

**Example Input:**

```text
Expense name: Lunch
Amount: 15.50
Category: Food
```

**Example Output:**

```text
Expense added successfully!

Total Spending: $15.50
```

## Development Roadmap

- [x] Create the Expense class.
- [x] Build the main menu.
- [x] Add expenses.
- [x] View all expenses.
- [x] Calculate total spending.
- [x] Save and load expenses using file storage.
- [x] Edit expenses.
- [x] Delete expenses.
- [x] Generate monthly summaries.
- [ ] Add category-based spending charts.
- [ ] Add search and filtering options.
- [ ] Develop a graphical user interface.

## Demo Video

[Watch the Personal Expense Tracker Demo](https://youtu.be/zfmaNbn7c60)

## GitHub Repository

https://github.com/mekeal08/personal-expense-tracker

## Author

Mehmet Unal
