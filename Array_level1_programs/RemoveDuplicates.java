package Array_level1_programs;

import java.util.Scanner;

class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++)
            arr[i] = sc.nextInt();

        int size = 0;

        for (int i = 0; i < n; i++) {
            boolean found = false;

            for (int j = 0; j < size; j++) {
                if (arr[i] == arr[j]) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                arr[size] = arr[i];
                size++;
            }
        }

        System.out.println("Array after removing duplicates:");

        for (int i = 0; i < size; i++)
            System.out.print(arr[i] + " ");
    }
}

