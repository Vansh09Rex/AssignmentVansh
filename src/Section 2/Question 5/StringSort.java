import java.util.ArrayList;
import java.util.Collections;

public class StringSort {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Vansh");
        names.add("Hamed");
        names.add("Sankalp");

        Collections.sort(names, (a, b) -> b.compareTo(a));

        System.out.println("String sorted in descending order: " + names);
    }
}