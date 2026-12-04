import java.util.Scanner;

public class InputHelper {
    private static final Scanner sc = new Scanner(System.in);

    public static String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    public static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        int number = sc.nextInt();
        sc.nextLine();
        return number;
    }

    public static void closeScanner() {
        sc.close();
    }
}
