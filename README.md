# Assignment 3: Sorting and Searching Algorithm Analysis

## Project Overview

This project implements and compares three algorithms: Bubble Sort, Merge Sort, and Linear Search.
The purpose is to analyze their performance on different array sizes and input types using execution time.

---

## Algorithm Descriptions

### Bubble Sort

Compares adjacent elements and swaps them if needed.

**Time Complexity:**

* Best: O(n)
* Average: O(n²)
* Worst: O(n²)

### Merge Sort

Divides the array into parts, sorts them, and merges back.

**Time Complexity:**

* Best: O(n log n)
* Average: O(n log n)
* Worst: O(n log n)

### Linear Search

Checks elements one by one until target is found.

**Time Complexity:**

* Best: O(1)
* Average: O(n)
* Worst: O(n)

---

## Experimental Results

### Test Conditions

* Sizes: 10, 100, 1000
* Types: random, sorted

### Results Table

| Size | Type   | Bubble   | Merge  | Search |
| ---- | ------ | -------- | ------ | ------ |
| 10   | Random | 5025     | 7802   | 2882   |
| 10   | Sorted | 575      | 2924   | 549    |
| 100  | Random | 134787   | 44282  | 1433   |
| 100  | Sorted | 2366     | 36892  | 679    |
| 1000 | Random | 66197473 | 741160 | 8598   |
| 1000 | Sorted | 89423    | 177965 | 8945   |

---

## Analysis

* Merge Sort is faster on large arrays because of O(n log n).
* Bubble Sort becomes very slow as size increases.
* Sorted input improves Bubble Sort performance.
* Results match expected Big-O complexity.
* Linear Search works in O(n), Binary Search is faster but needs sorted array.
* Binary Search requires sorted data to correctly divide the search space.



## Reflection

This project showed that algorithm complexity is important in practice. Bubble Sort is simple but inefficient for large data, while Merge Sort performs much better.

The main challenge was organizing the code and running correct experiments. Also, results showed that input type affects performance.

---

## Conclusion

Merge Sort is the best for large arrays.
Bubble Sort is only suitable for small or sorted data.
Linear Search is simple but not the most efficient.

