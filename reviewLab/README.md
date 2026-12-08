# CSCI 1933 Lab 13: Final Review

Congratulations! This is the last lab of the semester, and the only milestone for the lab is based on attendance. This review will cover many of the topics for the midterm exam. Feel free to ask any questions about the exam, or other study materials.

## Binary Trees

### 1) Write a pre-order, in-order, and post-order node traversal of the following binary tree
![BinaryTreeTraversal](images/bt.png)

### 2) Complete the method equals() as part of the BTNode class below. equals() should return true if the two trees have identical structure with the data in the same locations.
```java
public class BTNode<T extends Comparable<T>>{
private T data;
private BTNode<T> left;
private BTNode<T> right;

public BTNode<T> getLeft() { return left; }
public BTNode<T> getRight() { return right; }
public T getData() { return data; }

public void setLeft(BTNode<T> l) { left = l; }
public void setRight(BTNode<T> r) { right = r; }
public void setData(T d) { data = d; }


public boolean equals(BTNode<T> o){} // TODO
}
```

## Binary Search Trees
![BinarySearchTree](images/bst.png)
### 1) List the series of nodes visited for binary search of the target name "Chad"

### 2) List the series of nodes visited for binary search of the target name "Whitney"

### 3) Write an array representation of the tree after inserting the name "Evan"

### 4) Using the result of `3`, write an array representation of the tree after removing the name "Doug"

### 5) What's the worst-case time complexity of a search on this binary search tree? In general?

## Stacks and Queues

### 1) Assuming that you have completed implementations of Stack and Queue with the partial classes below, complete the instance method `reverse()` of the Queue class to reverse the order of the elements in the Queue.

```java
public class Queue<T> {
public void enqueue(T item){...}
public T dequeue(){...}
public boolean isEmpty(){...}
public void reverse(){...} //TODO
}


public class Stack<T>{
public void push(T item){...}
public T pop(){...}
public boolean isEmpty(){...}
}
```

### 2) What is wrong with the following new method associated with Queue? There may be more than one error.

```java
public T returnMaxElement() {
    Queue<T> tempQueue = new Queue<T>();
    T max = null;
    while(!this.isEmpty()) {
        T element = this.dequeue();
        if(max < element || max == null) {
            max = element;
        }
    }
    return max;
}
```

## Merge Sort

### 1) In what cases should Merge Sort be used? In what cases is it not efficient? Explain

The following is an implementation of merge and mergeSort
```java
public static void merge(int[] a, int start, int mid, int end, int[] temp) {
    int ptr1 = start;
    int ptr2 = mid + 1;
    int resPtr = start;
    while (ptr1 <= mid && ptr2 <= end) {
        System.out.println("" + a[ptr1] + " " + a[ptr2]); // Note this line
        if (a[ptr1] <= a[ptr2]){
            temp[resPtr++] = a[ptr1++];
        }
        else {
            temp[resPtr++] = a[ptr2++]
        };
    }
    if (ptr1 <= mid){
        for (int i = ptr1; i <= mid; i++){
            temp[resPtr++] = a[i];
        }
    }
    else{
        for (int i = ptr2; i <= end; i++){
            temp[resPtr++] = a[i];
        }
    }
    System.arraycopy(temp, start, a, start, end - start + 1);
} // merge
public static void mergeSort(int[] a, int start, int end, int[] temp) {
    if (start < end) {
        int mid = (start + end) / 2;
        mergeSort(a, start, mid, temp);
        mergeSort(a, mid + 1, end, temp);
        merge(a, start, mid, end, temp);
    }
} // mergeSort
```

### 2) Making sure to take note of the added print statement in merge, what would the following call in main print to the screen?
```java
int[] a = {4, 3, 2, 1};
int[] temp = new int[a.length];
mergeSort(a, 0, a.length-1, temp);
```

## Time Complexity

### 1) What are the best, worst, and average case runtimes for finding the smallest element in an unsorted array? Explain

### 2) If you know that a binary tree is full, compare the complexity of finding the number of elements in the binary tree with finding the number of elements in a perfect binary tree. Explain

### 3) Hash tables are normally very efficient - often O(1) with a good hash function. However, hash tables are not always the best choice. When would it be better to choose a different data representation? Explain

### 4) In what cases would an array representation of a binary tree be more efficient than a node representation? Explain 


## Inheritance
Answer questions below based on these classes:
```java
public class Animal{
    public void noise(){
        System.out.println("Some generic sound");
    }
}

public class Bird extends Animal{
    public void noise() {
        System.out.println("Chirp");
    }

    public void fight(){
        System.out.println("Taking flight!");
    }
}

public class Loon extends Bird{
    public void noise(){
        System.out.println("Loon call");
    }
    public void swim(){
        System.out.println("swimming");
    }
}


public class Main {
    public static void main(String[] args) {
        Animal a1 = new Animal();
        Bird b1 = new Bird();
        Loon l1 = new Loon();

        Animal b2 = new Bird();
        Animal l2 = new Loon();
        Bird l3 = new Loon();

        a1.noise();
        b1.noise();
        l1.noise();

        b2.noise();
        l2.noise();
        l3.noise();

        b1.flight();
        l1.flight();
        l3.flight();

        l1.swim();

        //Problematic Code
        l2.flight();
        b2.flight();
        l3.swim();
    }
}
```

### 1) What is method overriding?

### 2) Why are the lines under `//Problematic Code` problematic? What will happen if you try to run the code?

### 3) What would be the outputs of the code above the `//Problematic Code` section?

### 4) What would happen if the `noise()` method was deleted from `Loon`? What about `Loon` and `Bird`?
