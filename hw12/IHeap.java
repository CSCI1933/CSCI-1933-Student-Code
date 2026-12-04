public interface IHeap {
    /**
     * Inserts data into the Heap, maintaining the Heap Condition
     * @param data The data to be added to the heap
     * @return Boolean indicating whether the data was successfully added
     */
    boolean insert(int data);

    /**
     * Returns the element at the root and does not modify the Heap
     * @return The element at the root, representing the maximum element in a Max Heap
     */
    int peek();

    /**
     * Returns the element at the root and removes it from the heap, making any changes necessary
     * to maintain the Heap Condition
     * @return The element at the root, representing the maximum element in a Max Heap
     */
    int extract();
}
