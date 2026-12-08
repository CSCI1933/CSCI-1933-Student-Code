# CSCI 1933 Lab 13: Binary Search Trees and Hash Tables

Last lab, you worked with the binary tree data structure. Today, you will be working with binary search trees, which are binary trees with a special property. In addition, you will work with the array implementation of trees instead of the linked list implementation. In the last portion of this lab, you will be dealing with hash tables!

Let's begin!

```bash
git pull
```
*Note: In the terminal, navigate to the top of the `CSCI-1933-Student-Code` directory using the `cd` command.*

## Milestone 1

### Binary Search Trees

If you have a binary tree and you are searching for a node with a specific value, you might as well have an *unsorted* linked list or an *unsorted* array. Search in these three data structures would perform in $O(n)$ time since each node/value would have to be visited. This is where **binary search trees** (BSTs) have an advantage. Search with BSTs has a time complexity of $O(log_2n)$.

In a BST, each non-leaf node has a left child with a value less than or equal to its own and a right child with a value greater than its own. This is known as the *binary search tree property*. Here are two examples:

![Binary Search Tree Examples](images/bst.png)

Last week, you worked with the linked list implementation of binary trees. Today, you will use arrays to represent BSTs. Note that representing a tree that does not follow the BST property with an array would essentially just be an unsorted array.

This is what the nodes in a BST might look like when represented as an array:

![BST as Array](images/bst_array.png)

A few things to note:

- The root of the tree is stored at index 0 in the array.
- To find the index of a node's left child, use the formula: $\text{left child's index} = 2i + 1$, where i is the current node's index.
- Similarly, to find the index of a node's right child, use the formula: $\text{right child's index} = 2i + 2$.

For example, take the node "10". It has index 2. Using the formulas $2(2) + 1 = 5$ and $2(2) + 2 = 6$, you will see that we get the correct indices.

### Getting Started: Minimum Value

For this milestone, complete the `minValue()` method to start working with the array format of BSTs.

### Milestone 1 Checkoff

Show a TA your working `minValue()` method. Explain your approach, and whether your method is recursive or itreative. If you included a helper method, explain its purpose. 

### Complete Trees

For this milestone, write the `isComplete()` method to verify if an array represented binary search tree satisfies the requirements to be complete. Your method should return true if the BST satisfies the property and false otherwise.

As you're considering your approach, think about these points:
- What would the array look like for a complete tree vs. a non-complete tree?
- What should happen after a null value appears in the tree?  

### Milestone 2 Checkoff

Show your TA your working `isComplete()` method. Explain your answers to the above questions, as well as the following:
- What are the time and space complexities of your solution?
- Why are arrays an efficient way to represent complete (or mostly complete) binary trees?
- Does this give any advantages over a node based approach?

### Valid Binary Search Trees

For this milestone, you will be completing the `isValid()` method to ensure that an array follows the BST property.

Here is how you might do this:

**Check that the array has the correct number of elements to create a *perfect* tree**:

- A perfect tree is one where every non-leaf node has two children, all the leaves are at the same level, and the last level is full. The examples of BSTs above are all perfect.
- A perfect tree with $k$ levels will have $2^k - 1$ nodes when $k > 0$. You can verify this with the diagram above.

**Check if the values follow the BST property**:

- Although it is implemented as an array, you are still working with a tree. Recall from last lab, that it is simpler to traverse trees using recursion! Perhaps use a recursive helper method.

### Test Cases

These two trees will return true for `isValid()`:

![Valid BST](images/valid_bst.png)

These two trees will return false for `isValid()` (the red nodes are the ones that violate the BST property):

![Invalid BST](images/invalid_bst.png)

### Milestone 3 Checkoff

> Run the tests in the main method. Once you are passing them, show a TA your `isValid()` method insided of `BinaryTree.java`


