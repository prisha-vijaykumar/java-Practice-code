package Array_level1_programs;

import java.util.Scanner;

class InsertArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n + 1];

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        System.out.print("Enter element: ");
        int element = sc.nextInt();

        System.out.print("Enter position (0-based): ");
        int pos = sc.nextInt();

        if (pos < 0 || pos > n) {
            System.out.println("Invalid position");
            return;
        }

        for (int i = n; i > pos; i--)
            arr[i] = arr[i - 1];

        arr[pos] = element;

        System.out.println("Array after insertion:");

        for (int i = 0; i <= n; i++)
            System.out.print(arr[i] + " ");

        sc.close();
    }
}