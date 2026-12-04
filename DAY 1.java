Day 1
program:

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter the array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sum = 0;

        System.out.println("Cumulative sum:");

        for (int i = 0; i < n; i++) {
            sum = sum + arr[i];
            System.out.print(sum + " ");
        }

        sc.close();
    }
}

output:
Enter the size of array: 5
Enter the array elements:
1
2
3
4
5
Cumulative sum:
1 3 6 10 15