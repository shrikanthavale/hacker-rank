# Q01 – Max Overlapping Team Size  (Medium)

**Reported in:** Walmart SSE HackerRank OA, Nov 2026. This write-up is a reconstruction; the real wording and constraints may differ.

## Problem
There are `n` employees. Employee `i` works from `startTime[i]` to `endTime[i]` (inclusive).

A manager wants to form a team where **every member's working hours overlap with every other member's**.
Return the **maximum possible team size**.

## Examples
```
startTime = [1, 2, 3, 8]
endTime   = [4, 5, 6, 9]
Output: 3
```
Employees 0, 1 and 2 all work at time 3–4. Employee 3 overlaps none of them.

```
startTime = [1, 5]
endTime   = [5, 6]
Output: 2
```
They meet at time 5 (endpoints are inclusive).

## Constraints (assumed)
- 1 ≤ n ≤ 10^5
- 1 ≤ startTime[i] ≤ endTime[i] ≤ 10^9

## Questions to ask yourself
- Is an O(n²) pairwise check fast enough for n = 10^5?
- If every pair of intervals overlaps, is there one moment when **all** of them are working?

<details><summary>Hint 1</summary>

For intervals on a line, "every pair overlaps" is the same as "all share a common point". So the answer is the **maximum number of intervals covering any single point**.
</details>

<details><summary>Hint 2</summary>

Sweep line: sort starts and ends separately, or make events (+1 at start, −1 after end). Watch the tie-break: with inclusive ends, process a start before an end at the same time.
</details>
