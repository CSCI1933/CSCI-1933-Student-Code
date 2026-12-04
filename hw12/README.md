# 1933 Homework 12: Heaps
It is a common task to need to find the maximum or minimum element in a large collection. The simplest way to do this is to perform a linear scan through the list to find the element in question, which is an $O(n)$ operation.

If we need to perform this operation often however, we would want some way to access the maximum/minimum element more quickly. One way to do this is to always keep the list sorted, but this would still take $O(n)$ when adding new data to find its proper sorted location. 

A Heap (sometimes called a Priority Queue) is a data structure that keeps the desired element at the top of a binary tree so it is always immediately accessible in $O(1)$ constant time, and allows for insertion and deletion in $O(\log n)$ time, which is faster than $O(n)$. Each Heap implementation needs to either optimize for the maximum element (called a Max Heap), or the minimum element (called a Min Heap); a standard binary tree implementation cannot optimize for both the maximum and minimum.

In this assignment we will be creating a Max Heap, so we will be keeping the largest element at the root of the tree. We do this by enforcing the condition that a parent node always stores a value greater than or equal to its children (this is called the Heap Condition). When we insert new elements, we may need to shift nodes around to keep this condition in place. 
### Associated zyBooks Reading
- 9.3 Heaps
## File Structure
In this folder, we have included `IHeap.java` which is the interface that defines the methods that we'll include in our Max Heap implementation:
- `boolean insert(int data)` - adds `data` to the heap in a way that maintains the Heap Condition
- `int peek()` - returns the maximum element without altering the heap
- `int extract()` - returns the maximum element and removes it from the heap, making any changes necessary to maintain the Heap Condition

Create a new file called `MaxHeap.java` that defines a `MaxHeap` class. This should implement our `IHeap.java` interface. 
## Trees as Arrays
As mentioned earlier, a Heap is a Binary Tree that maintains the Heap Condition. Specifically, it is a *Complete* Binary Tree, which means all levels of the tree are completely filled, except there can be gaps in the bottommost level, and the bottom is filled from left to right. New nodes are strictly added from top to bottom and left to right, ensuring there are no gaps in the middle of the tree.

While trees are often illustrated as node structures, we can also represent trees using arrays. Complete Binary Trees are especially good to represent using arrays because they won't have any gaps.

To represent a Binary Tree with an array, we consider index `0` to be the root, then the next two indices represent the level under the root, the next four indices are the level under that level, and so on.

We can use indexing math to determine the parent-child relationships between "nodes". 
If `i` is the index of a node:
- `i`'s left child is at index `l = 2 * i + 1`
- `i`'s right child is at index `r = 2 * i + 2`
- `i`'s parent is at index `p = (i - 1) / 2`
 
For example, the array `[0, 1, 2, 3, 4, 5, 6, 7, 8]` represents this Binary Tree:
```
        0
     /     \
    1       2
   / \     / \
  3   4   5   6
 / \
7   8
```
(Note that the above image is a Binary Tree but *not* a Max Heap)

Whenever possible, it is usually advantageous to represent a tree using an array because they are more space efficient, can access elements faster, and allow us to go up the tree without storing additional pointers for a node's parent. We will represent our Heap using an array.

## Class Setup
We will need two instance variables to represent our Max Heap:
- `int[] tree` - this will be the array that represents the Binary Tree
- `int numElements` - this holds the number of elements that have been added to our Heap

Write a constructor that takes in a parameter `int size` and initializes the array instance variable to an array of that size, and initializes `numElements` to 0.

We should also make some helper methods to allow us to easily get the indices of parent and child nodes. Add these method signatures and fill in based on the indexing logic mentioned earlier:
```Java
private int parent(int i) {
	
}

private int left(int i) {
	
}

private int right(int i) {
	
}
```

Once you implement these helper methods, you will be able to use them to access the *indices* of the children and parent of the argument index. For example, you would write `left(i)` to get the *index* of `i`'s left child, or `tree[right(i)]` to get the *value* of `i`'s right child.
## 1. Insertion
We want our `insert` method to insert data into the proper location in the Max Heap, and return `true` if it succeeded. The only case where insertion should fail and return `false` is if we try to add an element when the array is already at maximum capacity. Write an if statement that catches this case.

We will insert into the heap by placing the new `data` at the leftmost open spot in the bottom row of the heap. A useful convenience is that, since we are producing a Complete Binary Tree, `numElements` is always equal to the index of the leftmost open spot in the bottom row.

But just adding the data here isn't enough, because we may need to alter the binary tree to ensure the Max Heap Condition is fulfilled. We will do this by starting with the new data we just inserted, and swap it with its parent if it is larger than its parent. This will fix the bottommost subtree. Then we will move up a level, and once again swap that element with its parent if it is larger than its parent. We will continue doing this until the current element is not greater than its parent or we reach the root. Once this process is finished, we will have restored the Max Heap Condition.

The previous paragraph describes the high-level idea behind our algorithm. Now we will discuss how to implement that idea.

First, let's create a new variable `int i` that will store the current index of our traversal, which will start at the leaf and go up to the root. Since we're going to add at `numElements`, let's store the value of `numElements` in `i`.

Then we can actually add `data` to our array. Store `data` in index `numElements` of `tree`. After we do this, we should increment `numElements` since we just added a new element to the heap.

Now we'll write a while loop to perform the leaf-to-root traversal. We want to continue looping when we still haven't reached the root *and* the element at index `i` is greater than the element at index `parent(i)`. Write a boolean statement that keeps the while loop running under these conditions. What index represents the root, and how can we check that we haven't reached it yet?

Inside of the while loop, we first want to swap the elements stored at indices `i` and `parent(i)`. Remember that when we swap two variables, we need to create a third variable to temporarily store one of the values so we don't overwrite it and lose it. For example:
```Java
int a = 10;
int b = 20;

int temp = a;
a = b;
b = temp;
```

Once we have swapped those elements, we want to iterate the while loop by moving `i` up to its parent index.

Once the while loop exits, we have successfully inserted `data` and maintained the Heap Condition. We can now return `true`.
### Testing the Method
Add this `toString` method and these helper methods to `MaxHeap.java`. Note that you'll need to import `java.util.Arrays` for it to work:

```Java
import java.util.Arrays;
```

This is quite similar to the `toString` provided for the previous homework on Binary Search Trees, just with slight changes to operate on an Array Binary Tree instead of one represented with Linked Nodes.

Note that the string output may be harder to read if you input numbers with many digits, so it is probably beneficial to keep your tests to one and two digit numbers.

```Java
private int getHeight() {  
	int height = 0; 
	int curr = 0; 
	while (curr < numElements) { 
		height++; 
		curr = left(curr);
	}
	return height;
}  
  
public String toString() {  
    if (numElements == 0) return "Empty Heap";  
    int height = getHeight();  
    int rows = height * 2 - 1;  
    int cols = (int)(Math.pow(2, height)) * 3;  
    char[][] grid = new char[rows][cols];  
    for (char[] row : grid) Arrays.fill(row, ' ');  
  
    fillGrid(grid, 0, 0, 0, cols - 1);  
  
    StringBuilder sb = new StringBuilder();  
    for (char[] row : grid) {  
        String line = new String(row).stripTrailing();  
        if (!line.isEmpty()) sb.append(line).append("\n");  
    }  
    return sb.toString();  
}  
  
private void fillGrid(char[][] grid, int index, int row, int left, int right) {  
    if (index >= numElements) return;  
  
    int mid = (left + right) / 2;  
    String valStr = tree[index] + "";  
    for (int i = 0; i < valStr.length(); i++) {  
        grid[row][mid + i] = valStr.charAt(i);  
    }  
  
    if (left(index) < numElements) {  
        int childMid = (left + mid - 1) / 2;  
        grid[row + 1][(mid + childMid) / 2] = '/';  
        fillGrid(grid, left(index), row + 2, left, mid - 1);  
    }  
    if (right(index) < numElements) {  
        int childMid = (mid + 1 + right) / 2;  
        grid[row + 1][(mid + childMid) / 2] = '\\';  
        fillGrid(grid, right(index), row + 2, mid + 1, right);  
    }  
}
```

Write your own `main` method that tests your `insert` method for adding a few elements.
## 2. Peek
The main benefit of a Max Heap is how quickly we can access the maximum element. The `peek` method is our way of viewing the maximum without modifying the heap.

If there are no elements in the heap, there's no value that we can return so let's throw a runtime exception. Add this line in your error case:
```Java
throw new NoSuchElementException();
```

You will also need to add an import statement:
```Java
import java.util.NoSuchElementException;
```

Otherwise, we just need to return the element stored in the root. Write a return statement that accesses the correct index of `tree` and returns it. What index stores the root?

Add test cases to your `main` method to check if your `peek` method is working.
## 3. Extraction
`extract` should work like `peek` to return the maximum element, but additionally it should remove that top element from the heap. This is certain to require altering the rest of the heap to move the next largest element to the root.

We know that the next largest element has to be one of the two children of the current root, so we'll end up moving that up to the root. But then this alteration will require us to make some changes to that element's subtree, and the subtree underneath that, and so on.

The trick here is that we'll actually move the rightmost leaf element to the root, which is certain to violate the Max Heap Condition for any heap with more than two levels. We do this because it will remove the root element while still maintaining a complete binary tree that has no gaps. Then we'll traverse down the heap, making any necessary swaps until the Heap Condition is fixed.

We'll fix the order of the heap by starting at the root (where we just moved the leaf element) and traversing downward to the leaves so long as we see a child that has a larger value than its parent. When this is the case, we will continuously swap the larger child with the parent, then traverse down to that child. We will keep doing this until we reach the leaves or the parent and child are no longer out of order. Once this loop is finished, the Max Heap Condition is guaranteed to be restored.

Now let's actually implement this algorithm! Once again, let's start by checking if there are no elements in the heap, and throw a runtime exception if so:
```Java
throw new NoSuchElementException();
```

Outside of that error case we need to actually perform the algorithm. Let's start by storing the root element in a variable so we can return it later. Then we'll move the rightmost leaf element (stored at index `numElements - 1`) to the root (index `0`). This is the step that is considered to have deleted the root element, so let's decrement `numElements` afterward.

Now we need to perform our traversal. Start a new integer variable `i` at the root index. 

Remember that our first step is to figure out which child of index `i` holds a larger value. Since elements are strictly added from left to right, there's a chance that we'll have a left element in bounds but not a right element. So let's write a while loop that continues so long as there is a left element of `i` in bounds, or in other words, `left(i) < numElements`

Immediately at the start of a while loop iteration, we know that we have a left element but aren't yet sure if there is a right element in bounds. Let's create a variable called `largestChild` and store `left(i)` in there by default.

Then we can make an if statement that checks if there is a right child *and* that the right child's value is larger than the left one. If so, we should update `largestChild` to `right(i)`.

Remember that we only wanted to keep looping when the Heap Condition is violated, so we want to stop once the parent is correctly greater than or equal to both children. Write another if statement that checks if the element at `i` is greater than or equal to the element at `largestChild`-- if so, our heap order is fixed so we can `break` out of the loop.

If we haven't hit that if statement then we need to continue fixing the heap. Let's swap the elements at index `i` and `largestChild`, then move `i` down to `largestChild`.

Outside of the while loop, we know we must have either traversed down to the leaves or broken out of the loop, and either way the Heap Condition has been restored. Now we can simply return the variable that stores the original root.

Add test cases to your `main` method to check if your `extract` method is working.
## Submission
Go to the Homework 12 submission on Gradescope, and add `MaxHeap.java` to the submission.

Gradescope will run the autograder and show you your score. If any of the tests don't pass, read the error messages which indicate what went wrong, update your code to fix the issues, and resubmit to Gradescope as many times as you want before the due date.
