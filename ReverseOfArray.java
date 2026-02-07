package ArrayPracticeSet;

public class ReverseOfArray {
    public static void main(String[] args) {

        //Q-5=Reverse an array
        int[] arr = {1, 2, 3, 4, 5, 6};
        int l = arr.length;
        int n = Math.floorDiv(l, 2);
        int temp;
        for (int i = 0; i <= n; i++) {
            //swap a[i] into a[l-1-i]
            temp = arr[i];
            arr[i] = arr[l - 1 - i];
            arr[l - 1 - i] = temp;
        }
        for (int element : arr) {
            System.out.print(element + " ");
        }
    }
}
