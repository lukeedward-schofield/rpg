import enums.Weapons;
import models.Enemy;
import models.Inventory;
import models.Player;

import java.util.Scanner;
import java.util.Random;

public class Main {
    static void main() throws InterruptedException {
        Game game = new Game();
        
        System.out.println("\nAdventure Game");

        Scanner scn = new Scanner(System.in);

        mainLoop:
        while(true){
            System.out.print("\nChoose action\n1. Adventure\n2. Craft\n3. Combat\n4. Exit game\n:");
            int action = Integer.parseInt(scn.nextLine());

            switch(action){
                case 1:
                    game.adventure();
                    break;
                case 2:
                    game.craft();
                    break;
                case 3:
                    game.combat();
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
