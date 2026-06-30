import java.util.Scanner;

public class Addition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("Choose operation:");
        System.out.println("1. Addition");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                int sum = a + b;
                System.out.println("Sum is: " + sum);
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}