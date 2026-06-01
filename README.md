# student-grade-management-system
 
A simple Java console application I built to manage student records and calculate grades. You can add students, enter their marks for 5 subjects, and it gives you a full report card with grade, total, average, and pass/fail result.
 
---
 
## What it does
 
- Add a new student and enter marks for Maths, Physics, Chemistry, English, and CS
- View a report card for any student by their roll number
- See a summary table of all students at once
- Find out who the class topper is and what the class average is
- Comes with 5 sample students already loaded so you can test it right away
 
---
 
## How to run it
 
 
**On your own machine**
 
```bash
javac Main.java Student.java GradeManager.java
java Main
```
 
---
 
## Project structure
 
```
Main.java          - starts the program, handles the menu and user input
Student.java       - stores student data and calculates grade/average
GradeManager.java  - manages the list of all students
```
 
---
 
## What I learned building this
 
This was my first proper multi-class Java project. I used OOP to split the logic across three classes instead of writing everything in one file. The `Student` class handles all the grade logic, `GradeManager` keeps track of everyone using an ArrayList, and `Main` just deals with input and the menu. I also added input validation so the program doesn't crash if someone types letters instead of numbers.
 
---
 
## Author
 
Sukanya Korivi — ECE Graduate 2025, learning Java and DSA


GitHub: https://github.com/SukanyaKorivi
