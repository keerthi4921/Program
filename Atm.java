import java.util.Scanner;

public class Atm {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;
        int attempts = 3;
        boolean access = false;

        while (attempts > 0) {
            System.out.print("Enter your PIN: ");
            int pin = sc.nextInt();

            if (pin == correctPin) {
                System.out.println("Access Granted");
                access = true;
                break;
            }
            else {
                attempts--;
                System.out.println("Incorrect PIN");
                System.out.println("Remaining attempts: " + attempts);
            }
        }

        if (access == false) {
            System.out.println("Account Temporarily Locked");
        }

        sc.close();
    }
}

