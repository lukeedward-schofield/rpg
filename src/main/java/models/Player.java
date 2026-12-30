package models;

import java.util.Random;

public class Player {

    Random r = new Random();

    public int health = 10;
    int level = 0;
    int damage = r.nextInt(1, 5);

    public int getHealth(){
        return this.health;
    }
    public void setHealth(int health){
        this.health = health;
    }

    public int attack(){
        return this.damage;
    }

    public void heal(){
        this.health += 3;
    }

    public void takeDamage(int damage){
        this.health -= damage;
    }

    public void run(){}

    public void resetHealth(){
        setHealth(10);
    }

}
