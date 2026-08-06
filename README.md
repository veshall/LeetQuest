# LeetQuest

LeetQuest is a growing knowledge base of accepted LeetCode solutions and reusable problem-solving patterns. Solutions are grouped by problem type and topic so that related ideas are easy to review together.

## Goals

- Store accepted LeetCode solutions.
- Organize solutions by problem type and topic.
- Document the approach and complexity of every solution.
- Track learning progress over time.
- Build a clear portfolio of problem-solving work.

## Languages

- Java
- SQL

Java is used for DSA problems, while SQL problems are organized separately by difficulty.

## Repository structure

```text
LeetQuest/
|-- Solutions/
|   |-- DSA/
|   |   |-- Arrays/
|   |   |-- Binary Search/
|   |   |-- Linked List/
|   |   |-- Recursion/
|   |   |-- Strings/
|   |   `-- Two Pointers/
|   `-- SQL/
|       |-- Easy/
|       |-- Medium/
|       `-- Hard/
`-- Resources/
    |-- Notes/
    |-- Templates/
    `-- Cheatsheets/
```

## Naming and documentation

Solution files use the format `<ProblemNumber>_<Problem_Name>.<extension>`, with the problem number padded to four digits when possible. DSA solutions go in `Solutions/DSA/<Topic>`, while SQL solutions go in `Solutions/SQL/<Difficulty>`. For example:

```text
Solutions/DSA/Binary Search/0035_Search_Insert_Position.java
Solutions/SQL/Easy/1211_Queries_Quality_and_Percentage.sql
```

Every solution begins with a documentation block describing the problem, difficulty, topic or concepts, approach, time complexity, space complexity, and useful notes. Starter files are available in [`Resources/Templates`](Resources/Templates).

## Progress

| Language | Easy | Medium | Hard | Total |
|:---------|-----:|-------:|-----:|------:|
| Java     | 14 | 0 | 0 | 14 |
| SQL      | 0 | 0 | 0 | 0 |
| **Total** | **14** | **0** | **0** | **14** |

Update this table whenever a new accepted solution is added.

## Adding a solution

1. Choose `Solutions/DSA` and the most relevant topic, or `Solutions/SQL` and the appropriate difficulty.
2. Copy the appropriate file from [`Resources/Templates`](Resources/Templates).
3. Name the file using the repository naming convention.
4. Complete the documentation block and add the accepted solution.
5. Update the progress table above.

## License

This project is available under the [MIT License](LICENSE).
