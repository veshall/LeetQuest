# LeetQuest

LeetQuest is a growing knowledge base of accepted LeetCode solutions and reusable problem-solving patterns. Solutions are grouped by language and topic so that related ideas are easy to review together.

## Goals

- Store accepted LeetCode solutions.
- Organize solutions by language and topic.
- Document the approach and complexity of every solution.
- Track learning progress over time.
- Build a clear portfolio of problem-solving work.

## Languages

- Java
- SQL

The top-level language structure makes it straightforward to add languages such as Python or JavaScript later.

## Repository structure

```text
LeetQuest/
|-- Java/
|   |-- Arrays/
|   |-- Strings/
|   |-- Binary Search/
|   |-- Two Pointers/
|   |-- Linked List/
|   `-- Recursion/
|-- SQL/
|   |-- Easy/
|   |-- Medium/
|   `-- Hard/
`-- Resources/
    |-- Notes/
    |-- Templates/
    `-- Cheatsheets/
```

## Naming and documentation

Solution files use the format `<ProblemNumber>_<Problem_Name>.<extension>`, with the problem number padded to four digits when possible. For example:

```text
0035_Search_Insert_Position.java
1211_Queries_Quality_and_Percentage.sql
```

Every solution begins with a documentation block describing the problem, difficulty, topic or concepts, approach, time complexity, space complexity, and useful notes. Starter files are available in [`Resources/Templates`](Resources/Templates).

## Progress

| Language        |         Easy |      Medium |        Hard |        Total |
| :-------------- | -----------: | ----------: | ----------: | -----------: |
| Java            |            2 |           0 |           0 |            2 |
| SQL             |            0 |           0 |           0 |            0 |
| **Total** | **02** | **0** | **0** | **02** |

Update this table whenever a new accepted solution is added.

## Adding a solution

1. Choose the language and the most relevant topic (or SQL difficulty).
2. Copy the appropriate file from [`Resources/Templates`](Resources/Templates).
3. Name the file using the repository naming convention.
4. Complete the documentation block and add the accepted solution.
5. Update the progress table above.

## License

This project is available under the [MIT License](LICENSE).
