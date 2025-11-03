import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static void showPencils(int number) {
        for (int i = 0; i < number; i++) {
            System.out.print("|");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        try {
            System.out.println("How many pencils would you like to use: ");
             number = scanner.nextInt();
             if(number < 0 || number == 0){
                 System.out.println("The number of pencils should be positive");
                 return;
             }
        }
        catch (InputMismatchException e){
            System.out.println("The number of pencils should be numeric");
        }

        System.out.println("Who will be the first (John, Jack): ");
        scanner.nextLine();
        String player = scanner.nextLine();
        if(player.equals("John") || player.equals("Jack")){
            showPencils(number);
        }else {
            System.out.println("Choose between 'John' and 'Jack'");
        }

        while (number > 0)
        {
            System.out.println();
            if(player.equals("John"))
            {
                System.out.println("John's turn:");
                player = "Jack";
            }
            else {
                System.out.println("Jack's turn:");
                player = "John";
            }

            int lines = scanner.nextInt();
            if(lines > 3){
                System.out.println("Possible values: '1', '2', '3'");
                lines = scanner.nextInt();
            }
            if(lines > number){
                System.out.println("Too many pencils were taken");
                lines = scanner.nextInt();
            }

            if(number == lines){
                System.out.println(player + " won!");
            }

            number -= lines;
            showPencils(number);
        }
    }
}