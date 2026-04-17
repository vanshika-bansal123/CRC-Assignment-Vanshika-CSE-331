import java.util.Scanner;

public class Q43 {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;

        System.out.print("Enter number of rotations: ");
        int d = sc.nextInt();

        d = d % n; // handle large rotations

        for (int i = 0; i < d; i++) {
            int first = arr[0];

            // shift left
            for (int j = 0; j < n - 1; j++) {
                arr[j] = arr[j + 1];
            }

            arr[n - 1] = first;
        }

        System.out.println("After Left Rotation:");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
