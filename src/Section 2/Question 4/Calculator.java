@FunctionalInterface
interface Calculatorr {
    int compute(int a, int b);
}

public class Calculator {
    public static void main(String[] args) {
        Calculatorr add = (a, b) -> a + b;
        Calculatorr subtract = (a, b) -> a - b;
        Calculatorr multiply = (a, b) -> a * b;

        System.out.println("Add: " + add.compute(7, 9));
        System.out.println("Subtract: " + subtract.compute(7, 3));
        System.out.println("Multiply: " + multiply.compute(9, 3));
    }
}
