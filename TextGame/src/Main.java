import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    static String sInput = "";
    static Scanner input = new Scanner(System.in);
    static boolean hasLookedAround = false;
    static boolean canVisitDesk = false;
    static ArrayList<String> options = new ArrayList<>();
    public static void main(String[] args)
    {
        Player player = new Player();
        boolean playing = true;

        System.out.println("Welcome to Escape the Castle!");

        while (playing)
        {
            showMenu(player);
            System.out.println("Choose an option from above");
            sInput = input.nextLine();

            String selectedAction = "";

            for (int i = 0; i < options.size(); i++)
            {
                if (sInput.equals(String.valueOf(i + 1)))
                {
                    selectedAction = options.get(i);
                    break;
                }
            }

            switch (selectedAction)
            {
                case "Look around" -> lookAround();
                case "Open the door" ->
                {
                    if (player.inventory.contains("Ornate Key"))
                    {
                        System.out.println("You unlock the door and escape!");
                        playing = false;
                    }
                    else
                    {
                        lockedDoor();
                    }
                }
                case "Pick up the key" -> player.pickUpKey();
                case "Check Status" -> status(player);
                case "Check Inventory" -> inventory(player);
                case "Quit" ->
                {
                    System.out.println("Thanks for playing");
                    playing = false;
                }
                default -> System.out.println("Please choose a number from the menu.");
            }
        }
    }
    public static void showMenu(Player player)
    {

        options.clear();
        options.add("Open the door");
        options.add("Check Inventory");
        options.add("Check Status");

        if (canVisitDesk && !player.inventory.contains("Ornate Key"))
        {
            options.add("Pick up the key");
        }
        if (!hasLookedAround)
        {
            options.add("Look around");
        }

        options.add("Quit");

        for (int i = 0; i < options.size(); i++)
        {
            System.out.println((i + 1) + ". " + options.get(i));
            //without i + 1 the input for each option is off by 1. Selecting 1 out of "0. Look Around 1. Open the door 2. Quit" will actually trigger Look Around

        }

    }
    public static void lookAround()
    {
        System.out.println("""
                        You look around the room and see a bed in the north east corner, still made.
                        In the South wall, there is a door with a heavy brass door knob
                        On the east wall, there is a desk with an ornate key
                        The West wall is barren stone with no cracks or imperfections""");
        hasLookedAround = true;
    }
    public static void lockedDoor()
    {
        System.out.println("The door is locked and refuses to budge");

        if (hasLookedAround)
        {
            System.out.println("You remember the key on the desk");
            canVisitDesk = true;
        }
    }
    public static void status(Player player)
    {
        System.out.printf("%-15s%d%%%n","Health:", player.health);
        System.out.printf("%-15s%d%n","Strength:", player.strength);
        System.out.printf("%-15s%d%n", "Agility:", player.agility);
        System.out.printf("%-15s%d%n", "Defense:", player.defense);
        System.out.printf("%-15s%d%n", "Will:", player.will);
        System.out.printf("%-15s%d%n", "Dexterity:", player.dex);
        System.out.printf("%-15s%d%n", "Mind", player.mind);
        System.out.printf("%-15s%.1f%%%n","Spirit Resist:", (player.spiritResist * 10));
    }
    public static void inventory(Player player)
    {
        if (player.inventory.isEmpty())
        {
            System.out.println("Inventory is empty");
        }
        else
        {
            for (int i = 0; i < player.inventory.size(); i++)
            {
                System.out.println(player.inventory.get(i));
            }
        }
    }
}
