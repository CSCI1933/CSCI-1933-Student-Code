
public class BinaryTree {

    // Milestone 1: Find the minimum value in the BST
    public static int minValue(Integer[] arr) {
        // TODO complete this method
        return 0;
    }

    // Milestone 2: Check completeness
    public static boolean isComplete(Integer[] arr) {
        // TODO complete this method
        return false;
    }

    // Milestone 3: Check whether the array represents a valid BST
    public static boolean isValid(Integer[] arr) {
        // TODO complete this method
        return false;
    }

    public static void main(String[] args) {

        // Milestone 1
        Integer[] arr1 = {7, 4, 10, 3, 6, 8, 15};
        Integer[] arr2 = {20, 12, 32, 5, 18, 25, 38};
        Integer[] arr3 = {11, 3, 33, 2, 8, 10, 44};
        Integer[] arr4 = {
            55, 44, 77, 33, 48, 54, 95,
            22, 34, 45, 57, 53, 70, 85, 98
        };

        // Milestone 1 tests
        // TODO add tests for minValue()

        // Milestone 2
        Integer[] complete = {20, 10, 30, 5, 15, 25};
        Integer[] incomplete = {20, 10, 30, null, 15, 25};

        // TODO add tests for isComplete()

        // Milestone 3 tests
        System.out.println("arr1 valid: " + isValid(arr1)); // expected: true
        System.out.println("arr2 valid: " + isValid(arr2)); // expected: true
        System.out.println("arr3 valid: " + isValid(arr3)); // expected: false
        System.out.println("arr4 valid: " + isValid(arr4)); // expected: false
    }
}
