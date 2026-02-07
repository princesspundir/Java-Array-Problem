package ArrayPracticeSet;

public class GivenIntPresent {
    public static void main(String[] args) {

        //Q-2=Find out whether a given integer is in an array or not.
        float marks[] = {45.7f, 67.8f, 63.4f, 99.2f, 100.0f};
        float num = 45.7f;
        boolean isInArray = false;
        for (float element : marks) {
            if (num == element) {
                isInArray = true;
                break;
            }
        }
        if (isInArray) {
            System.out.println("no. is in array");
        } else {
            System.out.println("no. is not in array");
        }

    }
}