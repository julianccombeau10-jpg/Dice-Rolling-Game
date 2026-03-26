import java.util.Random;
import java.util.Scanner;

public class eg_22_Dice_Rolling_Game {
    public static void main (String [] args){
        Scanner input = new Scanner(System.in);

        // Java Dice Roller Game

        //Declare Variables

        Random myRan = new Random ();
        int numOfDice;
        int total = 0;

        //Get the number of dice from user

        System.out.print("Enter the # of dice to roll: ");
        numOfDice = input.nextInt();

        //Check if the number of dice > 0

        if (numOfDice > 0) {

            for (int i = 0; i < numOfDice; i++) {
                int roll = myRan.nextInt(6) +1;
                printDie(roll);

                //Roll all the dice

                System.out.println("You rolled " + roll);

                //Get The Total

                total  += roll;

            }
            System.out.println("Total: " + total);

        }
        else {
            System.out.println("# of dice must be greater than 0");
        }



        //Display ASCII Of Dice
    }
    static void printDie(int roll){

        String dice1 = """
                 -------
                |       |
                |   ●   |
                |       |
                 -------
                """;
        String dice2 = """
                 -------
                | ●     |
                |       |
                |     ● |
                 -------
                """;
        String dice3 = """
                 -------
                | ●     |
                |   ●   |
                |     ● |
                 -------
                """;
        String dice4 = """
                 -------
                | ●   ● |
                |       |
                | ●   ● |
                 -------
                """;
        String dice5 = """
                 -------
                | ●   ● |
                |   ●   |
                | ●   ● |
                 -------
                """;
        String dice6 = """
                 -------
                | ●   ● |
                | ●   ● |
                | ●   ● |
                 -------
                """;
        switch (roll){
            case 1 -> System.out.print(dice1);
            case 2 -> System.out.print(dice2);
            case 3 -> System.out.print(dice3);
            case 4 -> System.out.print(dice4);
            case 5 -> System.out.print(dice5);
            case 6 -> System.out.print(dice6);
            default -> System.out.println("Invalid roll");

        }
    }
}
