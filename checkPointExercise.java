package CheckPoint;
import java.util.Scanner;

public class checkPointExercise {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String restart = "y";

        while (restart.equalsIgnoreCase("y")) {
            System.out.println("Choose your own Adventure Game" +
                    "here we go..." +
                    "Pd. continue with the story selecting the best option");

            System.out.println("You have been transported to the year 3433. You wake up and notice that you're no longer on Earth. Gravity feels different. It's dark outside and as you stand up, you realize you're outside... a house?");
            System.out.println("Select: ");
            System.out.println("a) Walk towards the house");
            System.out.println("b) Call out to the house");
            String choice = scanner.nextLine();

            if (choice.equalsIgnoreCase("a")) {
                System.out.println("You approach the house and walk up the stairs to the front door. You're about to knock when suddenly you notice the lights inside the house turn on. \n");
                System.out.println("What do you do?");
                System.out.println("a) Knock out the door");
                System.out.println("b) go away super fast");
                String option = scanner.nextLine();
                if (option.equalsIgnoreCase("a")) {
                    System.out.println("In that moment, the door opened, but there wasn’t anybody inside. You walked into the house, and then you heard a terrible screaming... so");
                    System.out.println("a) go away super fast");
                    System.out.println("b) you walked up stairs");
                    String secondChoice = scanner.nextLine();
                    if (secondChoice.equalsIgnoreCase("a")) {
                        System.out.println("You fell off the cliff and plummeted to your death. Sorry...");
                        System.out.println("Press [Y] to restart");
                        restart = scanner.nextLine();
                    }else if(secondChoice.equalsIgnoreCase("b")){
                        System.out.println("You realize that your friends made a party in a hunted house, that means that you're safe...");
                        System.out.println("for now...");
                        System.out.println("Press [Y] to play again");
                        restart =scanner.nextLine();
                    }else{
                        System.out.println("You added a different info, please press [Y] to restart");
                        restart = scanner.nextLine();
                    }
                } else if (option.equalsIgnoreCase("b")){
                    System.out.println("You fell off the cliff and plummeted to your death. Sorry...");
                    System.out.println("Press [Y] to restart");
                    restart = scanner.nextLine();
                }else{
                    System.out.println("You added a different info, please press [Y] to restart");
                    restart = scanner.nextLine();
                }
            } else if(choice.equalsIgnoreCase("b")) {
                System.out.println("A Weird butler opened the door and you notice that he's eating some berries, so he told you that you need to eat some of them to enter to the house");
                System.out.println("a) you accepted");
                System.out.println("b) you said NO! and go away super fast");
                String last = scanner.nextLine();
                        if(last.equalsIgnoreCase("a")){
                            System.out.println("You ate some berries and didn't die. Peeta is that you? ");
                            System.out.println("After that... ");
                            System.out.println("You realize that your friends made a party in a hunted house, that means that you're safe...");
                            System.out.println("for now...");
                            System.out.println("Press [Y] to play again");
                            restart = scanner.nextLine();
                        } else if(last.equalsIgnoreCase("b")){
                            System.out.println("You fell off the cliff and plummeted to your death. Sorry...");
                            System.out.println("Press [Y] to restart");
                            restart = scanner.nextLine();
                        }else {
                            System.out.println("You added a different info, please press [Y] to restart");
                            restart = scanner.nextLine();
                        }
            }else {
                System.out.println("You added a different info, please press [Y] to restart");
                restart = scanner.nextLine();
            }
        }
        if(restart.equalsIgnoreCase("n")){
            System.out.println("Thanks to play, goodbye!");
        }

    }
}
