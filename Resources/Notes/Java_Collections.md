# Java Collections Quick Notes

| Need | Collection | Typical operation |
|:-----|:-----------|:------------------|
| Dynamic indexed sequence | `ArrayList` | Get: O(1), append: amortized O(1) |
| FIFO processing | `ArrayDeque` as `Queue` | Offer/poll: O(1) |
| Stack processing | `ArrayDeque` as `Deque` | Push/pop: O(1) |
| Unique values | `HashSet` | Add/contains: average O(1) |
| Key-value lookup | `HashMap` | Put/get: average O(1) |
| Min/max retrieval | `PriorityQueue` | Offer/poll: O(log n), peek: O(1) |
| Sorted unique values | `TreeSet` | Add/contains: O(log n) |
| Sorted key-value pairs | `TreeMap` | Put/get: O(log n) |

Prefer `ArrayDeque` over the legacy `Stack` class for stack and queue behavior. Complexity figures are typical bounds and can vary by implementation or collision behavior.
