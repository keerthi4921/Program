import java.util.Scanner;

public class Missing {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        int actualSum = 0;

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            actualSum = actualSum + arr[i];
        }

        int totalSum = (n + 1) * (n + 2) / 2;

        int missing = totalSum - actualSum;

        System.out.println("Missing number = " + missing);

        sc.close();
    }
}

