# CSCI 1933 Lab 12: Binary Trees

In this lab, you will be working with the binary tree data structure. You have been provided with a binary tree node class Node.java, and some starter code in BinaryTree.java.

Let's begin!

```Java
git pull
```
*Note: In the terminal, navigate to the top of the `CSCI-1933-Student-Code` directory using the `cd` command.*

## Milestone 1

### Traversing Binary Trees

Unlike linear data structures, binary trees can be traversed in several different ways. The most common way to traverse them is in either Inorder, Preorder, or Postorder order.

**IMPORTANT:** Trees are most easily traversed using recursion. It is *very* difficult to do it correctly with iteration. If you encounter a binary tree problem in lab, on a project, or an exam, think recursion!

Let's examine this binary tree:

![Binary Tree](images/binary_tree1.png)

- **Inorder Traversal** — first traverses the left branch, visits the root, and finally traverses the right branch. For the above tree, inorder traversal will look like this: 4, 2, 5, 1, 3.
- **Preorder Traversal** — first visits the root, traverses the left branch, and finally traverses the right branch. For the above tree, preorder traversal will look like this: 1, 2, 4, 5, 3.
- **Postorder Traversal** — first traverses the left branch, traverses the right branch, and finally visits the root. For the above tree, postorder traversal will look like this: 4, 5, 2, 3, 1.

### Milestone 1 Checkoff

> Complete and show a TA your `printInorderHelper()`, `printPreorderHelper()`, and `printPostOrderHelper()` methods. Run your main method to test this.

## Milestone 2

### Flattening a Binary Tree

You should complete the `flatten()` method in BinaryTree. It should return an array of all the values in the binary tree in ascending order. The length of the array should be equal to the number of elements in the tree with duplicate values included.

- You need to know the number of nodes in the BinaryTree. Implement the `count()` method to help you with this.
- Now you can create a Comparable array of the correct size. It must be a Comparable array to allow for sorting.
- Since we need to traverse through the binary tree, a recursive helper method will make this easier. Here is some pseudocode for the helper method to get you started:

![flattenHelper() pseudocode](images/flattenHelper.png)

- You can now sort the array. You have been provided with a `sort()` method.
- Finally, cast the array to type T[] and return it. As a reminder, here is how you can cast it: `(T[]) arr`.

### Milestone 2 Checkoff

> Comment the tests for Milestone 2 in your main method back in. When you have the correct output, show a TA your `flatten()` code.

## Milestone 3

### Inverting Binary Trees

For this Milestone, you must complete `invertHelper()`. The `invert()` method calls `invertHelper()` on the root. You don't need to modify `invert()`. Inverting a tree means all of its left and right branches are swapped. For example, the inverse of the tree on the left is the tree on the right:

![inverted trees](images/binary_tree2.png)

### Milestone 3 Checkoff

> Once you've completed `invertHelper()`, uncomment out the tests in the main method and show a TA your working `invert()` method.

## OPTIONAL: Milestone 4

This Milestone is optional, but great practice for binary trees! No extra points will be awarded for this.

### Subtrees

For this Milestone, complete `containsSubtree()`. This takes in a tree, returns true if the tree contains the tree passed in, and returns false otherwise. If the subtree passed in is null, this method should return true. As with many of the other BinaryTree methods you've written, you might need a helper method. For this tree:

![Binary Tree](images/binary_tree1.png)

The tree on the left is a subtree, but the tree on the right is not:

![Binary Tree Subtrees](images/binary_tree3.png)

### Milestone 4 Checkoff

> No checkoff for this Milestone, but congratulations!!
