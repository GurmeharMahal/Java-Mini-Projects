
import java.util.Scanner;
import java.util.Random;
public class Main{

   static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {


        Game();

        sc.close();
    }
    public static void Game(){
        Random rm = new Random();

        System.out.print("enter your move: ");
        String userChoice=sc.nextLine().toUpperCase();
        int ComputerChoice = rm.nextInt(1, 4);
        String playAgain;

        if(ComputerChoice == 1){
            System.out.println("the computer choise is: SCISSOR");
            if(userChoice.equals("ROCK")){
                System.out.println("YOU WIN");
            }
            else if(userChoice.equals("PAPER")){
                System.out.println("YOU LOOSE");
            }
            else if(userChoice.equals("SCISSOR")){
                System.out.println("YOU DRAW");
            }
        }
        else if(ComputerChoice==2){
            System.out.println("the computer choise is: PAPER");
            if(userChoice.equals("ROCK")){
                System.out.println("YOU LOOSE");
            }
            else if(userChoice.equals("SCISSOR")){
                System.out.println("YOU WIN");
            }
            else if(userChoice.equals("PAPER")){
                System.out.println("YOU DRAW");
            }

        }
        else if(ComputerChoice==3) {
            System.out.println("the computer choise is: ROCK");
            if (userChoice.equals("PAPER")) {
                System.out.println("YOU WIN");
            } else if (userChoice.equals("SCISSOR")) {
                System.out.println("YOU LOOSE");
            }
            else if(userChoice.equals("ROCK")){
                System.out.println("YOU DRAW");
            }
        }
        System.out.print("do you wanna play agian: ");
        playAgain=sc.nextLine().toUpperCase();

        if(playAgain.equals("YES")){
            Game();
        }
        else if(playAgain.equals("NO")){
            System.out.println("THANKS FOR PLAYING");
            System.exit(0);
        }
    }
}