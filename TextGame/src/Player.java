import java.util.ArrayList;

public class Player {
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
            System.out.println("You picked up the Key");
            inventory.add("Ornate Key");
        }
        else
        {
            System.out.println("You already have the key");
        }
    }

    /**
     * [PRACTICE]
     * Returns a DEEP copy of this player for "Save checkpoint": a new Player with the same
     * numbers and a NEW ArrayList holding the same item names.
     * TRAP: copy.inventory = this.inventory; is a SHALLOW copy. Both players then share one
     * list, so picking something up after saving also changes the save.
     * HINT: Player copy = new Player(); copy each field; then copy.inventory = new ArrayList<>();
     * and add every item from this.inventory.
     * @return an independent copy of this player
     */
    public Player makeCheckpoint()
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        Player copy = new Player();
        copy.health = this.health;
        copy.agility = this.agility;
        copy.defense = this.defense;
        copy.dex = this.dex;
        copy.will = this.will;
        copy.mind = this.mind;
        copy.strength = this.strength;
        copy.spiritResist = this.spiritResist;
        copy.inventory = new ArrayList<>();
        for (int i = 0; i < this.inventory.size(); i++)
        {
            copy.inventory.add(this.inventory.get(i));
        }
        return copy;
        //throw new UnsupportedOperationException("TODO: makeCheckpoint");
    }
}
