package ArrayPracticeSet;

public class MinElement {
    public static void main(String[] args) {

        //Q-7=Find the minimum element in the array
        int[] arr = {1, 2, 3, 4, 5, 6};
        int min = Integer.MAX_VALUE;
        for (int e : arr) {
            if (e < min) {
                min = e;
            }
        }
        System.out.println("the minimum element is " + min);

    }
}