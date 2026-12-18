package Array_level1_programs;

import java.util.Scanner;

class DeleteArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        System.out.print("Enter position to delete: ");
        int pos = sc.nextInt();

        if (pos < 0 || pos >= n) {
            System.out.println("Invalid position");
            return;
        }

        for (int i = pos; i < n - 1; i++)
            arr[i] = arr[i + 1];

        System.out.println("Array after deletion:");

        for (int i = 0; i < n - 1; i++)
            System.out.print(arr[i] + " ");
    }
}
    

