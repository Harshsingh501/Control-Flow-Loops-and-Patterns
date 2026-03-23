import java.util.Scanner;

public class PasswordPrompt {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String secretPassword = "java123";
        String input;

        do {
            System.out.print("Enter the password: ");
            input = sc.nextLine();

            if (!input.equals(secretPassword)) {
                System.out.println("Incorrect password. Try again.");
            }

        } while (!input.equals(secretPassword));

        System.out.println("Access Granted");

        sc.close();
    }
}
