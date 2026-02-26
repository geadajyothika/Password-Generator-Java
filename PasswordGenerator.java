import java.util.Scanner;
import java.util.Random;

public class PasswordGenerator {

    public static String generatePassword(int length, boolean upper, boolean lower,
                                          boolean digits, boolean symbols) {

        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String numbers   = "0123456789";
        String special   = "!@#$%^&*()_+-=[]{}|;:,.<>?";

        String characters = "";

        if (upper) characters += uppercase;
        if (lower) characters += lowercase;
        if (digits) characters += numbers;
        if (symbols) characters += special;

        if (characters.isEmpty()) {
            return "Please select at least one character type.";
        }

        Random random = new Random();
        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            password.append(characters.charAt(index));
        }

        return password.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        System.out.print("Include uppercase letters? (true/false): ");
        boolean upper = sc.nextBoolean();

        System.out.print("Include lowercase letters? (true/false): ");
        boolean lower = sc.nextBoolean();

        System.out.print("Include numbers? (true/false): ");
        boolean digits = sc.nextBoolean();

        System.out.print("Include special characters? (true/false): ");
        boolean symbols = sc.nextBoolean();

        String password = generatePassword(length, upper, lower, digits, symbols);

        System.out.println("\nGenerated Password: " + password);
        sc.close();
    }
}