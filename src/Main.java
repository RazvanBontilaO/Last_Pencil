import java.util.Scanner;

public class Main {

    static void showPencils(int number) {
        for (int i = 0; i < number; i++) {
            System.out.print("|");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("How many pencils would you like to use: ");
        int number = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Who will be the first (John, Jack): ");
        String player = scanner.nextLine();
        showPencils(number);

        while (number > 0)
        {
            System.out.println();
            if(player.equals("John"))
            {
                System.out.println("John's turn:");
                player = "Jack";
            }
            else if(player.equals("Jack")){
                System.out.println("Jack's turn:");
                player = "John";
            }
            int lines = scanner.nextInt();
            number -= lines;
            showPencils(number);
        }
    }
}