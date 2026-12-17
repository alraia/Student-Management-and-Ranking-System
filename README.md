# Student Management and Ranking System (Java)

A simple plain Java console application built for **Algorithm Design and Analysis** (no frameworks or external libraries required). All searching and sorting algorithms are implemented from scratch.

## Features

1. **Add, Delete, and Update** student records (ID, Name, Grade `0–100`).
2. **Search Students** by ID or Name using **Linear Search** or **Binary Search**.
3. **Sort Students by Grade** (ascending or descending) using **Bubble Sort**, **Selection Sort**, or **Merge Sort**.
4. **Display Top 10 Students** ranked by grade.
5. **Compare Sorting Algorithms** execution time (plus comparisons and swaps/writes) on the current list or a generated random dataset.

## Implemented Algorithms

| Algorithm | Type | Best | Average | Worst | Space |
| :--- | :--- | :---: | :---: | :---: | :---: |
| **Linear Search** | Search | O(1) | O(n) | O(n) | O(1) |
| **Binary Search** | Search | O(1) | O(log n) | O(log n) | O(1) |
| **Bubble Sort** | Sort | O(n) | O(n²) | O(n²) | O(1) |
| **Selection Sort** | Sort | O(n²) | O(n²) | O(n²) | O(1) |
| **Merge Sort** | Sort | O(n log n) | O(n log n) | O(n log n) | O(n) |

## Project Structure

```text
.
├── src/
│   ├── Main.java            # Console menu and user input
│   ├── Student.java         # Student model (id, name, grade)
│   ├── StudentManager.java  # CRUD operations, sample data, and ranking
│   └── Algorithms.java      # Searching and sorting algorithms from scratch
├── .gitignore
└── README.md
```

## How to Run

Requires **Java 14+** (tested on Java 21).

```bash
javac -d out src/*.java
java -cp out Main
```

Or open the folder in IntelliJ IDEA / VS Code / Eclipse and run `src/Main.java`.
