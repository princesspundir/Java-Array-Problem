package ArrayPracticeSet;

public class MaxElement {
    public static void main(String[] args) {

        //Q-6=Find the maximum element in the array
        int[] arr = {1, 2, 3, 4, 5, 6};
        int max = Integer.MIN_VALUE;
        for (int e : arr) {
            if (e > max) {
                max = e;
            }
        }
        System.out.println("the maximum element is " + max);

    }
}