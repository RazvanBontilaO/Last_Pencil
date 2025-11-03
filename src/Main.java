import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    static void showPencils(int number) {
        for(int i = 0; i < number; ++i) {
            System.out.print("|");
        }

    }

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
        if (player.equals("John") || player.equals("Jack")) {
            showPencils(number);
        } else {
            System.out.println("Choose between 'John' and 'Jack'");
            player = scanner.nextLine();
            if(player.equals("John") || player.equals("Jack")) {
                showPencils(number);
            } else {
                System.out.println("No such player. Jack will start by default.");
            }
        }

        while(number > 0) {
            System.out.println();
            if (player.equals("John")) {
                System.out.println("John's turn:");
                int lines = scanner.nextInt();
                if (lines > 3) {
                    System.out.println("Possible values: '1', '2', '3'");
                    lines = scanner.nextInt();
                }

                if (lines > number) {
                    System.out.println("Too many pencils were taken");
                    lines = scanner.nextInt();
                }
                player = "Jack";

                if (number == lines) {
                    System.out.println(player + " won!");
                }

                number -= lines;
                showPencils(number);

            } else {
                System.out.println("Jack's turn:");
                switch (number) {
                    case 5, 9, 13, 17, 21 -> {
                        int max = 3;
                        int min = 1;
                        int range = (max - min) + 1;
                        int random = (int)(Math.random() * range) + min;
                        number -= random;
                        showPencils(number);
                    }
                    case 1, 2, 6, 10, 14, 18 -> {
                        number -= 1;
                        showPencils(number);
                    }
                    case 4, 8, 12, 16, 20 -> {
                        number -= 3;
                        showPencils(number);
                    }
                    case 3, 7, 11, 15, 19 -> {
                        number -= 2;
                        showPencils(number);
                    }
                    default -> {
                        System.out.println("Something went wrong");
                        return;
                    }
                }
                if (number == 0) {
                    System.out.println(player + " won!");
                }
                player = "John";
            }
        }
    }
}