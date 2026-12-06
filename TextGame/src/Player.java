import java.util.ArrayList;

public class Player {
//     boolean hasKey = false;
     int health = 100;
     int strength = 1;
     int defense = 5;
     int agility = 1;
     int will = 5;
     int dex = 3;
     int mind = 7;
     double spiritResist = 0.05;
     ArrayList<String> inventory = new ArrayList<>();

    public void pickUpKey()
    {
        if (!inventory.contains("Ornate Key"))
        {
//            hasKey = true;
            System.out.println("You picked up the Key");
            inventory.add("Ornate Key");
        }
        else
        {
            System.out.println("You already have the key");
        }
    }
}
