# Java DSA Practice Framework

This project is a beginner-friendly Java 21 + Maven starter framework for daily coding practice. It is designed to grow with you over the next 2-3 years as you prepare for software engineering interviews.

## Why this structure works
- Uses Java 21 (latest LTS) and Maven for a professional build toolchain.
- Organizes problems by topic so you can practice systematically.
- Keeps reusable helpers in one place for competitive programming.
- Supports one-click Run and Debug in VS Code.

## Project structure
```text
src/
  main/
    java/
      basics/
      oops/
      collections/
      strings/
      arrays/
      recursion/
      searching/
      sorting/
      linkedlist/
      stack/
      queue/
      trees/
      graphs/
      dynamicprogramming/
      practice/
      utils/
Main.java
```

## How to run a problem
1. Open the class you want to run.
2. Make sure it exposes a zero-argument `solve()` method.
3. Run the debug configuration or use:
   ```bash
   mvn -q -DskipTests compile exec:java -Dexec.mainClass=Main -Dexec.args=arrays.TwoSumProblem
   ```

## How to add a new problem in under 30 seconds
1. Copy [src/main/java/practice/ProblemTemplate.java](src/main/java/practice/ProblemTemplate.java).
2. Rename the class to the problem name.
3. Update the package and implement `solve()`.
4. Run it from the Main class by passing the new fully qualified class name.

## Coding standards
- Use clear class names such as `TwoSumProblem`.
- Prefer small methods with descriptive names.
- Keep one problem per class.
- Add comments for non-obvious logic.
- Follow Java naming conventions: `camelCase` for methods, `PascalCase` for classes.

## Suggested VS Code extensions
- Java Extension Pack
- Maven for Java

## Useful VS Code shortcuts
- Ctrl+Shift+P: Open Command Palette
- Ctrl+P: Quick open a file
- Ctrl+Shift+O: Go to symbol in the current file
- Ctrl+Shift+F: Search across the project
- Ctrl+` : Toggle integrated terminal
- F5: Start debugging
- Shift+F5: Stop debugging
- Ctrl+S: Save file

## Git workflow for daily progress
```bash
git init
git add .
git commit -m "Initial Java DSA framework"
```
Track progress daily with small commits such as:
```bash
git add src/main/java/arrays/TwoSumProblem.java
git commit -m "Solved two sum"
```
Enable the Source Control view in VS Code to review changes, stage files, and keep a daily history of your practice.

## 90-day practice roadmap
### Days 1-30: Foundations
- Java syntax, methods, classes, packages
- Arrays, strings, basic recursion
- Practice 1-2 problems daily

### Days 31-60: Core DSA
- Linked lists, stacks, queues, trees
- Searching, sorting, hashing
- Start solving medium problems

### Days 61-90: Interview preparation
- Graphs, dynamic programming, greedy
- Mock interviews and time-boxed practice
- Review mistakes and rebuild weak topics

## Folder and file notes
- Each package folder has a package-level comment in its package-info file.
- Reusable utilities live in the utils package.
- Sample problems are included to demonstrate the style.
