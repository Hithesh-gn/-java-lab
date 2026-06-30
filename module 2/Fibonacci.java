public class Fibonacci {
    public static void main(String[] args) {

        int n = 23; // Position in the Fibonacci sequence

        int first = 0;
        int second = 1;

        // Loop to find the specific number
        for (int i = 1; i < n; i++) {
            int next = first + second;
            first = second;
            second = next;
        }

        System.out.println("The number at position " + n + " is: " + first);
    }
}