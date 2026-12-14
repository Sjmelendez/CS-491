CS491 – Software Engineering
This repository contains coursework and programming exercises completed for CS491: Software Engineering at Pace University during Fall 2026. The exercises focus on web development, REST API integration, React, and software testing.
Repository Contents
File / Folder	Description
alljscode.js	JavaScript fundamentals, including functions, classes, inheritance, objects, arrow functions, array methods, and the spread operator.
index.html	An interactive activity suggestion application using HTML, CSS, JavaScript, and the Bored API.
demo/	A React and Vite demonstration project exploring navigation and React Router setup.
jUnit/	Java factorial implementation and nine JUnit 5 test cases.


Activity Suggestion Application
The What Should I Do? application uses the App Brewery Bored API to suggest activities based on user preferences.

Features include activity type, number of participants, maximum price, random suggestions, and loading and error handling. The application uses the Fetch API to retrieve activity data asynchronously.

To run the application, open index.html in a web browser. An internet connection and an available Bored API endpoint are required.
JavaScript Exercises
Run the JavaScript examples using Node.js:
node alljscode.js
React Demo
The demo uses React, Vite, React Router, and ESLint. It includes navigation links for Home, About, and Users, with the initial browser router setup.

To run locally, install a compatible version of Node.js and npm, then execute:
cd demo
npm install
npm run dev
Open the local URL displayed in the terminal.
Software Testing with JUnit
The factorial implementation accepts integers from 0 through 12 and throws an IllegalArgumentException for inputs outside that range.

FactorialTest.java contains nine JUnit 5 tests using equivalence partitioning and boundary value analysis.
Test technique	Inputs	Number of tests
Equivalence partitioning	-25, 5, 123	3
Boundary value analysis	0, 12, -1, 1, 11, 13	6
Total		9


The tests use assertEquals() to verify expected factorial values and assertThrows() to verify exception handling.

To run the tests, open the jUnit/ folder in a Java IDE or VS Code with Java testing support, configure JUnit 5 (Jupiter) on the project classpath, and run FactorialTest.java using the test runner. No Maven or Gradle configuration is included in this repository.

[JUnit test results screenshot](jUnit/Green-TEST.png)
Technologies Used
- Java and JUnit 5
- JavaScript (ES6+)
- HTML5 and CSS3
- React, React Router, and Vite
- REST API integration and the Fetch API
- Git and GitHub
Author
Sophia Bonnet-Melendez
Pace University – B.S. Computer Science
Fall 2026
