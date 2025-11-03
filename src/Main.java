import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = 0;

        try {
            System.out.println("How many pencils would you like to use: ");
            number = scanner.nextInt();
            if (number < 0 || number == 0) {
                System.out.println("The number of pencils should be positive");
                return;
            }
        } catch (InputMismatchException var5) {
            System.out.println("The number of pencils should be numeric");
        }

        System.out.println("Who will be the first (John, Jack): ");
        scanner.nextLine();
        String player = scanner.nextLine();
        Functions.choosePlayer(player, number, scanner);
        Functions.gamePlay(number, scanner, player);
    }
}