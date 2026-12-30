package models;

import java.util.ArrayList;
import java.util.List;

public class Inventory {

    private final List<String> items = new ArrayList<>();


    public void storeItem(String item){
        items.add(item);
    }

    public String takeItem(String item){

        for (String weapon : this.items){
            if(weapon.equals(item.toLowerCase())){
                return weapon;
            }
        }

        return "";
    }

    public void displayItems(){
        for(String weapon : this.items){
            System.out.println(weapon + "\n");
        }
    }

}
