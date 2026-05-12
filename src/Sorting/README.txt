Quick sort is best and the fastest sorting technique with respect to time as well as space
the space complexity is O(n)..
🔹 1. Bubble Sort

Idea: Repeatedly swap adjacent elements if they’re in the wrong order. After each pass, the largest element “bubbles up” to the end.

Steps (Working):

Start from the first element.

Compare with the next element.

Swap if they are in the wrong order.

Continue till the end → largest element goes last.

Repeat for remaining elements until no swaps.

Example:
Array = [5, 3, 1, 4]

Pass 1: [3, 1, 4, 5]

Pass 2: [1, 3, 4, 5]

Pass 3: [1, 3, 4, 5] (sorted, stop)

Notes:

Best Case: Already sorted → O(n)

Worst Case: Reverse sorted → O(n²)

In-place ✅, Stable ✅

Rarely used in practice (too slow).

🔹 2. Insertion Sort

Idea: Builds the sorted array one element at a time. Pick the next element and “insert” it into the right spot among previous elements.

Steps (Working):

Assume first element is sorted.

Take the next element.

Compare backwards with sorted part.

Shift larger elements right until correct spot is found.

Insert element.

Repeat.

Example:
Array = [5, 3, 1, 4]

Take 3 → insert before 5 → [3, 5, 1, 4]

Take 1 → insert before 3 → [1, 3, 5, 4]

Take 4 → insert between 3 and 5 → [1, 3, 4, 5]

Notes:

Best Case: Nearly sorted → O(n)

Worst Case: Reverse order → O(n²)

In-place ✅, Stable ✅

Good for small arrays or partially sorted data.

🔹 3. Merge Sort

Idea: Divide & Conquer. Break array into halves, sort recursively, then merge sorted halves.

Steps (Working):

Split array into two halves.

Recursively sort each half.

Merge two sorted halves into one sorted array.

Example:
Array = [5, 3, 1, 4]

Split → [5, 3] & [1, 4]

Split again → [5], [3], [1], [4]

Merge → [3, 5], [1, 4]

Merge → [1, 3, 4, 5]

Notes:

Time: Always O(n log n)

Space: O(n) (needs extra array)

Stable ✅, Not in-place ❌

Used in: External sorting (big files), Linked lists.

🔹 4. Quick Sort

Idea: Divide & Conquer. Pick a pivot, partition array into left (smaller) and right (bigger), then sort partitions recursively.

Steps (Working):

Pick pivot (e.g., last element).

Rearrange so all smaller elements go left, larger go right.

Recursively apply quicksort on left and right parts.

Example:
Array = [5, 3, 1, 4]

Pivot = 4

Partition → [3, 1] | 4 | [5]

Left [3, 1] → sort → [1, 3]

Final → [1, 3, 4, 5]

Notes:

Best: O(n log n), Worst: O(n²) (bad pivot)

Space: O(log n) (recursion stack)

Not stable ❌, In-place ✅

Very fast in practice → often used in libraries (with optimizations).