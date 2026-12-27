# Student Grade Calculator & Report Generator

## Project Description

A console-based Student Grade Calculator and Report Generator developed using Java.

The program allows users to enter the number of students, their names and marks. It calculates the percentage, assigns grades based on the marks obtained and displays the corresponding result.

After processing the student details, the program automatically generates a `report.txt` file containing each student's name, marks, percentage and grade.

## Features

- Accepts multiple student records.
- Takes student names and marks as input.
- Validates marks to ensure they are within the allowed range (0-100).
- Calculates student percentages.
- Assigns grades based on percentage:
  - A+ (90% and above)
  - A (80% and above)
  - B (70% and above)
  - C (60% and above)
  - F (Below 60%)
- Displays grade messages in the terminal.
- Automatically generates a `report.txt` file.
- Stores student details, marks, percentages and grades in the report.
- Uses exception handling to handle file creation errors.

## Technologies Used

- Java
- Scanner
- PrintWriter
- File Handling
- Exception Handling (try-catch)
- Methods
- Conditional statements
- for loop
- `continue` statement

## How to Run

**Method 1: Using the Terminal (Recommended)**

1. Open the project folder in Visual Studio Code.
2. Open the integrated terminal.
3. Compile the Java file:

```bash
javac taskfive.java
```

4. Execute the program:

```bash
java taskfive
```

5. Enter the number of students, their names and marks when prompted.
6. After successful execution, a `report.txt` file will be generated in the working directory.

**Method 2: Using VS Code (Alternative)**

1. Open `taskfive.java` in VS Code.
2. Click the **Run Java** button in the top-right corner of the editor.
3. Enter the student details in the terminal.
4. After execution, check the generated `report.txt` file in the project folder.

## Sample Output

See `sample-run5.txt` for a complete example of program execution.

## Generated Report

The program generates a `report.txt` file containing the processed student records, including their marks, percentages and grades.

## Screenshot

![Student Grade Calculator Output](output5.png)
![Image](output5pt1.png)
## Author

**Siddharth Naik**