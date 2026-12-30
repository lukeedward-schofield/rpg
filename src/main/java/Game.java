import enums.Weapons;
import models.Enemy;
import models.Inventory;
import models.Player;

import java.util.Random;
import java.util.Scanner;

public class Game {

    public static Scanner scn = new Scanner(System.in);
    public static Random random = new Random();
    private final Inventory inventory = new Inventory();
    private final Player player = new Player();
    
    public void adventure() throws InterruptedException {
        System.out.println("\nAdventuring...");
        // generate random number
        int waitingTime = random.nextInt(3, 8+1) * 1000;
        // timeout based on random number
        Thread.sleep(waitingTime);
        // pick randomly between random item or combat

        int event = random.nextInt(1, 2+1);

        //COMBAT
        if(event == 1){
            combat();
        }else{
            Weapons[] weaponList = Weapons.values();
            Weapons randomWeapon = weaponList[random.nextInt(weaponList.length)];

            System.out.println("You found a " + randomWeapon);

            inventory.storeItem(String.valueOf(randomWeapon));
        }

        System.out.print("Continue adventuring? (y/n): ");
        String choice = scn.nextLine();

        if(choice.equals("y".toLowerCase())){
            adventure();
        }
    }

    public void craft(){

        System.out.println("\nCRAFT");

        Scanner scn = new Scanner(System.in);

        mainLoop:
        while(true){
            System.out.print("Choose action\n1. Craft\n2. View Inventory\n3. Return\n:");
            int action = Integer.parseInt(scn.nextLine());

            switch(action){
                case 1:

                    break;
                case 2:
                    inventory.displayItems();
                    break;
                case 3:
                    break mainLoop;
                default:
                    System.out.println("Invalid action. Try again.\n");
            }
        }

    }

    public void combat(){

        System.out.println("\nCOMBAT");

        Enemy enemy = new Enemy();

        int playerDamage = player.attack();
//        int enemyDamage = enemy.attack();
        int enemyDamage = 2;


        mainLoop:
        while(player.getHealth() > 0){
            //pla
            // yer chooses a move
            System.out.println("Enemy encountered!\n");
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
                player.resetHealth();

                return;


            }else if (enemy.health <= 0){
                System.out.println("Player Wins!");
                int experiencePoints = 5;
                System.out.println("Experience gained: " + experiencePoints + "\n");
                player.increaseExperience(experiencePoints);
                System.out.println("Current experience: " + player.getExperience() + " / " + player.getExperienceCap());

                if(player.getExperience() >= player.getExperienceCap()){
                    player.increaseLevel();
                    System.out.println("You leveled up!\n");
                    System.out.println("Current level: " + player.getLevel());
                }

                player.resetHealth();

                return;
            }



        }
    }


}
