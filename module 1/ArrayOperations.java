import java.util.Scanner;

public class ArrayOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[10];
        int sum = 0;

        System.out.println("Enter 10 integers:");

        for (int i = 0; i < 10; i++) {
            numbers[i] = sc.nextInt();
        }

        int largest = numbers[0];
        int smallest = numbers[0];

        System.out.println("Array Elements:");
        for (int i = 0; i < 10; i++) {
            System.out.print(numbers[i] + " ");
            sum += numbers[i];

            if (numbers[i] > largest)
                largest = numbers[i];

            if (numbers[i] < smallest)
                smallest = numbers[i];
        }

        System.out.println("\nSum of elements = " + sum);
        System.out.println("Largest number = " + largest);
        System.out.println("Smallest number = " + smallest);

        sc.close();
    }
}