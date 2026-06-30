import java.util.Scanner;
import java.util.Arrays;

public class MergeArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr1 = new int[5];
        int[] arr2 = new int[5];

        // Input first array
        System.out.println("Enter 5 elements for First Array:");
        for (int i = 0; i < arr1.length; i++) {
            arr1[i] = sc.nextInt();
        }

        // Input second array
        System.out.println("Enter 5 elements for Second Array:");
        for (int i = 0; i < arr2.length; i++) {
            arr2[i] = sc.nextInt();
        }

        // Merge arrays
        int[] merged = new int[arr1.length + arr2.length];

        for (int i = 0; i < arr1.length; i++) {
            merged[i] = arr1[i];
        }

        for (int i = 0; i < arr2.length; i++) {
            merged[arr1.length + i] = arr2[i];
        }

        // Sort in ascending order
        Arrays.sort(merged);

        // Display merged and sorted array
        System.out.println("Merged Array in Ascending Order:");
        for (int num : merged) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}