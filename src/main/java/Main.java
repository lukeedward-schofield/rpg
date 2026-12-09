import java.util.Scanner;
import java.util.Random;

public class Main {


    public static void adventure(){
        System.out.println("Finding for materials...\n");
    }

    public static void craft(){
        System.out.println("Crafting...\n");
    }

    public static void combat(){

        Random r = new Random();

        int enemyHealth = 100;

        int playerHealth = 100;


        while(playerHealth > 0 && enemyHealth > 0){

            boolean coinToss = r.nextBoolean();

            if(coinToss){
                System.out.println("Player attacks");
                int playerAttack = r.nextInt(49 + 1);
                enemyHealth = enemyHealth - playerAttack;
                System.out.println("Enemy is damaged by " + playerAttack + " points\n");

                System.out.println("Player health: " + playerHealth);
                System.out.println("Enemy health: " + enemyHealth + "\n");

                if(enemyHealth <= 0){
                    System.out.println("Player wins");
                    return;
                }
            }

            System.out.println("Enemy attacks");
            int enemyAttack = r.nextInt(49 + 1);
            playerHealth = playerHealth - enemyAttack;
            System.out.println("Player is damaged by " + enemyAttack + " points\n");

            System.out.println("Player health: " + playerHealth);
            System.out.println("Enemy health: " + enemyHealth + "\n");

            if(playerHealth <= 0){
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
