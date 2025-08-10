public class Factorial {
    public static long factorial(int n) throws Exception {
        if (n < 0) {
            throw new Exception("Negative numbers not allowed.");
        }
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        try {
            System.out.println("Factorial: " + factorial(5));
            System.out.println("Factorial: " + factorial(-7));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
