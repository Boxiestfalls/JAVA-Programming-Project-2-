import java.util.*;
public class RpgApp {
    public static void main(String[] args){
        Scanner scanStr = new Scanner(System.in);
        boolean running = true;
        RpgCharacter character = null;

        while (running){
            System.out.println( );
            System.out.println("=== RPG Character Creator ===");
            System.out.println("1) Create Character");
            System.out.println("2) View Stats");
            System.out.println("3) Train (Use XP)");
            System.out.println("4) Quick Battle");
            System.out.println("5) Rest (Heal to Full) (-2 Gold)");
            System.out.println("0) Exit Game");
            System.out.print("Choice: ");
            int choice = readInt(scanStr);
            scanStr.nextLine();
            switch (choice){
                case 1: //create
                    if (character != null){
                        System.out.println("Overwrite Character? \n 1) Yes \n 2) No");
                        int conf = readInt(scanStr);
                        scanStr.nextLine();
                        if (conf == 1) {
                            System.out.print("Enter character name: ");
                            String username = scanStr.nextLine();
                            character = new RpgCharacter(username);
                        }
                    }
                    else {
                        System.out.print("Enter character name: ");
                        String username = scanStr.nextLine();
                        character = new RpgCharacter(username);
                    }
                    break;
                case 2: //stats
                    if (character == null){
                        System.out.println("No Character Made");
                        break;
                    }
                    character.ViewStats();
                    break;
                case 3: //train
                    if (character == null){
                        System.out.println("No Character Made");
                        break;
                    }
                    character.train();
                    break;
                case 4: //fight
                    if (character == null){
                        System.out.println("No Character Made");
                        break;
                    }
                    character.fight();
                    break;
                case 5: //rest
                    if (character == null){
                        System.out.println("No Character Made");
                        break;
                    }
                    character.rest();
                    break;
                case 0: //exit
                    System.out.println("Exiting... thanks for playing!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 0-5");
            }
        }
    }
    private static int readInt(Scanner scanner) {
        while (true) {
            try {
                return scanner.nextInt();
            } 
            catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
    }
}
