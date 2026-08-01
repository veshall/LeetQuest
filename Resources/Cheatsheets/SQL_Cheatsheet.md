# SQL Cheatsheet

## Logical query order

```text
FROM / JOIN -> WHERE -> GROUP BY -> HAVING -> SELECT -> DISTINCT -> ORDER BY -> LIMIT
```

## Common patterns

```sql
-- Aggregate rows by a key
SELECT category, COUNT(*) AS total
FROM items
GROUP BY category;

-- Keep groups that satisfy an aggregate condition
SELECT customer_id, SUM(amount) AS total_amount
FROM orders
GROUP BY customer_id
HAVING SUM(amount) > 100;

-- Preserve every row from the left table
SELECT a.id, b.value
FROM table_a AS a
LEFT JOIN table_b AS b
    ON b.a_id = a.id;

-- Conditional aggregation
SELECT
    ROUND(AVG(CASE WHEN condition THEN 1.0 ELSE 0 END) * 100, 2) AS percentage
FROM records;
```

Use `IS NULL` instead of `= NULL`. Remember that `COUNT(column)` ignores nulls, while `COUNT(*)` counts rows.
