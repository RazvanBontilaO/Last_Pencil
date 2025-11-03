import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many pencils would you like to use: ");
        int number = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Who will be the first (John, Jack): ");
        String player = scanner.nextLine();

        for (int i = 0; i < number; i++) {
            System.out.print("|");
        }
        System.out.println();
        System.out.println(player + " is going first!");
    }
}