package models;

import java.util.Random;

public class Player {

    Random r = new Random();

    public int health = 10;
    int level = 1;
    int experience = 0;
    int experienceCap = 10;
    int damage = calculateDamage();

    public int getHealth(){
        return this.health;
    }
    public void setHealth(int health){
        this.health = health;
    }
    public int getExperience(){
        return this.experience;
    }
    public void increaseExperience(int experiencePoints){
        this.experience += experiencePoints;
    }

    public int getExperienceCap(){
        return this.experienceCap;
    }
    public int getLevel(){
        return this.level;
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



    //system
    public void resetHealth(){
        setHealth(10);
    }

    private int calculateDamage(){
        return r.nextInt(1, 3+1) + this.level;
    }

    private void addExperienceCap(){
        this.experienceCap += this.experienceCap * 0.50;
    }

    public void increaseLevel(){
        this.level++;
        this.experience = 0;
        addExperienceCap();

    }

}
