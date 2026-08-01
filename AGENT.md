# LeetQuest - Repository Specification

## Overview

LeetQuest is my personal repository to document my journey of solving LeetCode problems.

The goal is not only to store solutions but also to build a structured knowledge base of Data Structures & Algorithms and SQL that I can revisit in the future.

This repository should remain clean, organized, scalable, and easy to navigate.

---

# Repository Goals

- Store accepted LeetCode solutions.
- Organize solutions by problem type and topic.
- Keep every solution well documented.
- Track learning progress.
- Build a portfolio that demonstrates problem-solving skills.

---

# Languages

Initially:

- Java
- SQL

The structure should allow adding language-specific subdivisions in the future if needed.

Java is used for DSA solutions, while SQL solutions are grouped separately.

---

# Folder Organization

Organize DSA problems by topic and SQL problems by difficulty.

Example:

```
LeetQuest/

├── README.md
├── LICENSE
├── .gitignore

├── Solutions
│   ├── DSA
│   │   ├── Arrays
│   │   ├── Binary Search
│   │   ├── Linked List
│   │   ├── Recursion
│   │   ├── Strings
│   │   └── Two Pointers
│   └── SQL
│       ├── Easy
│       ├── Medium
│       └── Hard

└── Resources
    ├── Notes
    ├── Templates
    └── Cheatsheets
```

The folder structure should remain scalable as more problems are added.

---

# File Naming Convention

Each solution file should follow:

```
<ProblemNumber>_<Problem_Name>.<extension>
```

Examples:

```
Solutions/DSA/Binary Search/0035_Search_Insert_Position.java

Solutions/DSA/Binary Search/0069_Sqrt_x.java

Solutions/DSA/Binary Search/0153_Find_Minimum_in_Rotated_Sorted_Array.java

Solutions/SQL/Easy/1211_Queries_Quality_and_Percentage.sql
```

Use underscores instead of spaces.

---

# Solution Template

Each solution should begin with a documentation block.

For Java:

```java
/*
Problem:
35. Search Insert Position

Difficulty:
Easy

Topic:
Binary Search

Approach:
Binary Search

Time Complexity:
O(log n)

Space Complexity:
O(1)

Notes:
Brief explanation of the idea.
*/
```

For SQL:

```sql
/*
Problem:
1211. Queries Quality and Percentage

Difficulty:
Easy

Concepts:
GROUP BY
CASE
AVG
ROUND
*/
```

---

# Resources Folder

Resources should contain reusable learning material.

Examples:

- Binary Search Template
- DFS Template
- BFS Template
- Union Find Template
- SQL Cheatsheet
- Java Collections Notes
- Time Complexity Notes

---

# README

The main README should include:

- Project overview
- Goals
- Languages
- Folder structure
- Progress tracker
- Contribution graph badge (optional)
- License

---

# Code Style

For Java:

- Use meaningful variable names.
- Avoid unnecessary comments.
- Prefer readability over clever tricks.
- Keep formatting consistent.
- Follow standard Java conventions.

For SQL:

- Uppercase SQL keywords.
- Indent nested queries.
- Use aliases when helpful.
- Keep queries readable.

---

# Commit Messages

Use meaningful commit messages.

Examples:

```
Add Search Insert Position solution

Solve Queries Quality and Percentage

Implement Binary Search template

Refactor Rotated Array solution
```

Avoid generic messages like:

```
Update

Changes

Fix
```

---

# Scalability

The repository should make it easy to:

- Add language-specific subdivisions when needed.
- Add new topics.
- Add reusable templates.
- Add notes.
- Add progress tracking.

Avoid designs that require restructuring as the repository grows.

---

# Purpose

This repository represents my learning journey.

The focus is on:

- consistency
- clean code
- problem-solving
- interview preparation
- continuous improvement

Every accepted solution should be committed with proper organization and documentation.
