import java.util.Scanner;

public class Main {


    public static void adventure(){
        System.out.println("Finding for materials...\n");
    }

    public static void craft(){
        System.out.println("Crafting...\n");
    }

    public static void combat(){

        int enemyHealth = 100;

        int playerHealth = 100;

        while(playerHealth > 0 && enemyHealth > 0){

            System.out.println("Player attacks");
            enemyHealth = enemyHealth - 10;
            System.out.println("Enemy health: " + enemyHealth);

            if(enemyHealth == 0){
                System.out.println("Player wins");
                return;
            }

            System.out.println("Enemy attacks");
            playerHealth = playerHealth - 10;
            System.out.println("Player health: " + playerHealth);

            if(playerHealth == 0){
                System.out.println("Enemy wins");
                return;
            }

        }
    }

    static void main(){
        System.out.println("Adventure Game");

        Scanner scn = new Scanner(System.in);

        mainLoop:
        while(true){
            System.out.print("Choose action\n1. Adventure\n2. Craft\n3. Combat\n4. Exit game\n:");
            int action = Integer.parseInt(scn.nextLine());

            switch(action){
                case 1:
                    adventure();
                    break;
                case 2:
                    craft();
                    break;
                case 3:
                    combat();
                    break;
                case 4:
                    System.out.println("Saving...");
                    System.out.println("Exiting game.");
                    break mainLoop;
                default:
                    System.out.println("Invalid action. Try again.\n");
            }
        }




    }
}
