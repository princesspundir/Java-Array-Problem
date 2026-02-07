package ArrayPracticeSet;

public class CheckSortedArray {
    public static void main(String[] args) {

        //Q-8=Find whether an array is sorted or not.
        boolean isSorted = true;
        int[] arr = {1, 2100, 3, 455, 5, 34, 47};
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                isSorted = false;
                break;
            }
        }
        if (isSorted) {
            System.out.println("The array is sorted");
        } else {
            System.out.println("Array is not sorted");
        }

    }
}