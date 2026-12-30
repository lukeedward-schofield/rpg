import models.Enemy;
import models.Player;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PlayerTest {


//    player takes damage
    @Test
    void playerCanTakeDamage(){
        Player player = new Player();

        int enemyDamage = 4;

        player.takeDamage(enemyDamage);

        assertEquals(6, player.getHealth());
    }

//    player can heal
    @Test
    void playerCanHeal(){
        Player player = new Player();

        player.takeDamage(5);

        player.heal();

        assertEquals(8, player.getHealth());
    }



}
