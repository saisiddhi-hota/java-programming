# Java Programming

## Lab 1: Basics, Control Statements & Strings

### Hello World & Basic Output
* **Hello World (`Demo.java`):** Prints `"Hello World"` to test writing, compiling, and running a basic Java program.
* **Student Details (`StudentDetails.java`):** Takes name, roll number, section, and branch from the user and prints each on a separate line.

### Control Statements & Loops
* **Grade Calculator (`GradeCheck.java`):** Evaluates a mark and prints the corresponding grade (`O`/`E`/`A`/`B`/`C`/`F`) using `if..else`.
* **Weekday Finder (`WeekDay.java`):** Prints the weekday for a given day number of the month using `switch..case`.
* **Palindrome Check (`PalindromeCheck.java`):** Reads a number from the user and checks whether it is a palindrome.

### Strings & User Input
* **Name Reorder (`FullName.java`):** Takes first name and second name from the user and prints them in one line as second name followed by first name.

---

## Lab 2: Arrays, Command-Line Arguments, `Scanner` & `static`

| File | Aim | Input / Execution | Output |
| :--- | :--- | :--- | :--- |
| `LargestofThree.java` | Find the largest among 3 numbers at the command prompt | Command-line arguments (`java LargestofThree 12 45 27`) | Displays the largest number |
| `EvenOddCount.java` | Accept 10 numbers from the command line and count even and odd numbers | 10 command-line numbers (`java EvenOddCount 1 2 ... 10`) | Displays total even and odd numbers |
| `SortArray.java` | Sort a user-entered list of numbers of any size in ascending order | Array size and elements via `Scanner` | Displays numbers in ascending order |
| `ObjectCount.java` | Count the number of objects created out of a class using `static` | Class constructor increments `static int count` | Displays total objects created |
| `ElementOccurrence.java` | Find the number of occurrences of each element in a list | Count and list of numbers via `Scanner` | Prints `Occurrence of <element>=<count>` |
| `DiagonalSum.java` | Find the sum of left and right diagonal elements of a 3×3 matrix | 3×3 matrix elements via `Scanner` | Displays `Left=<sum>` and `Right=<sum>` |

---

## How to Compile and Run

```bash
# Standard / Scanner programs
javac StudentDetails.java
java StudentDetails

# Command-line argument programs
javac LargestofThree.java
java LargestofThree 12 45 27
