# Student Result Processing System (GUI)

## Mini Project -- Java

A GUI-based Java application that allows students' details and subject
marks to be entered, calculates academic results, displays the report
card, and saves the report card to a file. The project demonstrates
**Java Swing GUI**, **file handling**, and **exception handling**.

## Features

-   Enter student name and roll number.
-   Enter marks for subjects through text fields.
-   Calculate total marks and percentage.
-   Generate grade and CGPA.
-   Calculate rank among classmates (when multiple students' records are
    available).
-   Display the result/report card in the GUI.
-   Save report cards to a file.
-   Handle invalid inputs using exception handling.
-   Clear input fields for a new entry.

## Technologies Used

-   **Programming Language:** Java
-   **GUI:** Java Swing (JFrame, JLabel, JTextField, JButton, etc.)
-   **File Handling:** Java file I/O
-   **IDE:** Eclipse / NetBeans / IntelliJ IDEA / VS Code (as used)

## Requirements

-   Java Development Kit (JDK) installed
-   Any Java IDE or a terminal
-   A computer running Windows, Linux, or macOS

## How to Run

1.  Download or clone this project to your computer.
2.  Open the project in your Java IDE.
3.  Ensure that the JDK is configured.
4.  Locate the main Java file containing the `main()` method.
5.  Run the main class.
6.  Enter the student details and subject marks in the GUI.
7.  Click the **Calculate Result** button to view the result.
8.  Click the **Save Report** button to save the report card to a file.

### Run using Terminal

If the source file is named `StudentResultProcessing.java`, compile and
run it using:

``` bash
javac StudentResultProcessing.java
java StudentResultProcessing
```

> If the project contains multiple Java files or uses packages,
> compile/run it according to the project structure or use your IDE's
> Run command.

## Result Calculation

The application calculates the result using the marks entered by the
user.

-   **Total Marks:** Sum of marks obtained in all subjects.

-   **Percentage:**

    `Percentage = (Total Marks / Maximum Marks) × 100`

-   **CGPA:** Calculated using the formula configured in the
    application.

-   **Grade:** Assigned according to the grading criteria implemented in
    the program.

-   **Rank:** Determined by comparing total marks of students' records.

> The grading scale and CGPA formula depend on the criteria used in the
> source code. Update this section to match your implementation.

## File Handling

The report card is saved to a file using Java file handling. The saved
report can include student name, roll number, subject-wise marks, total
marks, percentage, grade, CGPA, and rank.

## Concepts Demonstrated

-   Classes and objects
-   Java Swing components
-   Event handling (`ActionListener`)
-   Conditional statements and calculations
-   Collections / storing student records (if implemented)
-   File handling
-   Exception handling and input validation

## Project Structure

Example structure (adjust according to your actual files):

``` text
Student-Result-Processing-System/
├── src/
│   └── StudentResultProcessing.java
├── reports/                 # Generated report files (if used)
└── README.md
```
## Conclusion

The Student Result Processing System simplifies student result
calculation through a graphical interface. It demonstrates the use of
Java Swing for GUI development and file handling for saving report
cards, along with result processing and input validation.
