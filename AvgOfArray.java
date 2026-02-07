package ArrayPracticeSet;

public class AvgOfArray {
    public static void main(String[] args) {

        //Q-3=Calculate the average marks from an array containing marks of students in physics.
        float marks[] = {45.7f, 67.8f, 63.4f, 99.2f, 100.0f};
        float sum = 0;
        for (float element : marks) {
            sum = sum + element;
        }
        System.out.println(sum / marks.length);

    }
}