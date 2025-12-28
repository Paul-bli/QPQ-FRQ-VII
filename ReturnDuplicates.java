
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class ReturnDuplicates {

    // Method to find and return duplicate elements in the array
    public int[] findDuplicates(int[] arr) {
        Set<Integer> uniqueValues = new HashSet<>();     // Track unique numbers
        Set<Integer> duplicateValues = new HashSet<>();  // Track duplicates

        // Loop through the array to find duplicates
        for (int num : arr) {
            if (!uniqueValues.add(num)) {               // add() returns false if value already exists
                duplicateValues.add(num);
            }
        }

        // Convert duplicate set to array
        int[] result = new int[duplicateValues.size()];
        int index = 0;

        for (int num : duplicateValues) {
            result[index++] = num;
        }

        return result;
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            ReturnDuplicates obj = new ReturnDuplicates();

            System.out.print("Enter the number of elements: ");
            int n = sc.nextInt();

            int[] arr = new int[n];

            System.out.println("Enter the elements:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int[] result = obj.findDuplicates(arr);

            if (result.length > 0) {
                System.out.print("Duplicates found: ");
                for (int num : result) {
                    System.out.print(num + " ");
                }
            } else {
                System.out.println("No duplicates found.");
            }
        }
    }
}
