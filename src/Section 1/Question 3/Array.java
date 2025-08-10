import java.util.ArrayList;

public class Array {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(40);
        numbers.add(60);
        numbers.add(90);
        numbers.add(20);
        System.out.println("List of integers:");
        for (int num : numbers) {
            System.out.println(num);
        }
    }
}
