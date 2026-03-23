import java.util.Scanner;

public class VowelConsonant {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a single alphabet: ");
        char ch = sc.next().toLowerCase().charAt(0);

        switch (ch) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("It is a Vowel");
                break;

            default:
                if (ch >= 'a' && ch <= 'z') {
                    System.out.println("It is a Consonant");
                } else {
                    System.out.println("Invalid input");
                }
        }

        sc.close();
    }
}