import models.Enemy;
import models.Player;

import java.util.Scanner;
import java.util.Random;

public class Main {
    public static Scanner scn = new Scanner(System.in);

    public static void adventure(){
        System.out.println("Finding for materials...\n");
    }

    public static void craft(){
        System.out.println("Crafting...\n");
    }

    public static void combat(){

        Random r = new Random();

        Player player = new Player();
        Enemy enemy = new Enemy();

        int playerDamage = player.attack();
        int enemyDamage = enemy.attack();


        while(player.getHealth() > 0){
                //pla
            // yer chooses a move
                System.out.print("Choose a move\n1. Attack\n2. Heal\n3. Run\n: ");
                int playerMove = Integer.parseInt(scn.nextLine());

                switch(playerMove) {
                    case 1:
                        System.out.println("\nPlayer deals " + playerDamage + " to enemy");
                        enemy.takeDamage(playerDamage);
                        break;
                    case 2:
                        System.out.println("\nPlayer heals, gained 3 health back");
                        player.heal();
                        break;
                    case 3:
                        System.out.println("\nPlayer runs away");
                        return;
                    default:
                        return;
                }
                    System.out.println("Enemy attacks deals " + enemyDamage + " to player\n");
                    player.takeDamage(enemyDamage);


                    System.out.println("Player health: " + player.getHealth());
                    System.out.println("Enemy health: " + enemy.health + "\n");

                    if(player.getHealth() <= 0){
                        System.out.println("Enemy Wins\n");
                        return;
                    }else if (enemy.health <= 0){
                        System.out.println("Player Wins! \n");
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
