import java.util.Scanner;
import java.util.ArrayList;

/**
 * Main: the menu and the game loop ONLY. Every menu option calls one method somewhere else:
 *   CastleMap  -> moving, the map, loot          (2D arrays)
 *   Stats      -> ranking your stats            (parallel arrays + selection sort)
 *   ScoreBoard -> high scores                   (append + merge sort)
 *   Locks      -> chest and magic door          (recursion, via MasterUtils)
 *   Player     -> inventory + checkpoint        (ArrayList, deep vs shallow copy)
 *   MasterUtils-> the sorts/searches themselves (your FinalPrep methods)
 *
 * Anything you have not written yet throws a TODO, which the loop below catches and prints,
 * so the game keeps running.
 */
public class Main {
    static String sInput = "";
    static Scanner input = new Scanner(System.in);
    static boolean hasLookedAround = false;
    static boolean canVisitDesk = false;
    static boolean chestOpened = false;
    static boolean doorSolved = false;
    static ArrayList<String> options = new ArrayList<>();
    static ScoreBoard scores = new ScoreBoard();

    public static void main(String[] args)
    {
        System.out.println("Welcome to Escape the Castle!");
        boolean again = true;

        while (again)
        {
            int nTurns = playGame();
            if (nTurns > 0)
            {
                try
                {
                    scores.addScore(nTurns);
                    System.out.println("\nBest escapes this session:");
                    System.out.print(scores.top5());
                }
                catch (UnsupportedOperationException e)
                {
                    System.out.println("[TODO] " + e.getMessage() + " is not written yet.");
                }
            }
            System.out.println("Play again? (y/n)");
            again = input.hasNextLine() && input.nextLine().trim().equalsIgnoreCase("y");
        }
        System.out.println("Thanks for playing");
    }

    /**
     * Plays one game.
     * @return the number of turns it took to escape, or 0 if the player quit
     */
    public static int playGame()
    {
        Player player = new Player();
        Player checkpoint = null;
        CastleMap map = new CastleMap();
        hasLookedAround = false;
        canVisitDesk = false;
        chestOpened = false;
        doorSolved = false;
        int nTurns = 0;

        while (true)
        {
            System.out.println("\nYou are in the " + map.getRoomName() + ".");
            showMenu(player, map);
            System.out.println("Choose an option from above");
            if (!input.hasNextLine())
            {
                return 0;
            }
            sInput = input.nextLine();
            nTurns++;

            String selectedAction = "";
            for (int i = 0; i < options.size(); i++)
            {
                if (sInput.equals(String.valueOf(i + 1)))
                {
                    selectedAction = options.get(i);
                    break;
                }
            }

            try
            {
                switch (selectedAction)
                {
                    case "Look around" -> lookAround();
                    case "Open the door" ->
                    {
                        if (player.inventory.contains("Ornate Key"))
                        {
                            player.inventory.remove("Ornate Key");
                            System.out.println("You unlock the door and escape in " + nTurns + " turns!");
                            return nTurns;
                        }
                        lockedDoor();
                    }
                    case "Pick up the key" -> player.pickUpKey();
                    case "Walk somewhere" -> walk(map);
                    case "Show the map" -> System.out.print(map.mapToString());
                    case "Search the room" -> search(player, map);
                    case "Find an item on the map" -> findItem(map);
                    case "Try the chest" -> tryChest(player);
                    case "Speak to the magic door" -> tryMagicDoor(player);
                    case "Check Status" -> status(player);
                    case "Rank my stats" -> rankStats(player);
                    case "Check Inventory" -> inventory(player);
                    case "Sort inventory A-Z" ->
                    {
                        MasterUtils.insertionSort(player.inventory);
                        inventory(player);
                    }
                    case "Sort inventory by length" ->
                    {
                        MasterUtils.sortByLenOrdered(player.inventory);
                        inventory(player);
                    }
                    case "Use an item" -> useItem(player);
                    case "Drop all of an item" -> dropAll(player);
                    case "Save checkpoint" ->
                    {
                        checkpoint = player.makeCheckpoint();
                        System.out.println("Checkpoint saved.");
                    }
                    case "Load checkpoint" ->
                    {
                        if (checkpoint == null)
                        {
                            System.out.println("No checkpoint saved yet.");
                        }
                        else
                        {
                            player = checkpoint.makeCheckpoint();
                            System.out.println("Checkpoint loaded. Inventory: " + player.inventory);
                        }
                    }
                    case "Quit" ->
                    {
                        System.out.println("You give up on escaping.");
                        return 0;
                    }
                    default -> System.out.println("Please choose a number from the menu.");
                }
            }
            catch (UnsupportedOperationException e)
            {
                System.out.println("[TODO] " + e.getMessage() + " is not written yet. Write it, then try again.");
            }
            pause();
        }
    }

    public static void showMenu(Player player, CastleMap map)
    {
        options.clear();
        String sRoom = map.getRoomName();

        if (sRoom.equals("Bedchamber"))
        {
            options.add("Open the door");
            if (canVisitDesk && !player.inventory.contains("Ornate Key"))
            {
                options.add("Pick up the key");
            }
            if (!hasLookedAround)
            {
                options.add("Look around");
            }
        }
        if (sRoom.equals("Treasury") && !chestOpened)
        {
            options.add("Try the chest");
        }
        if (sRoom.equals("Chapel") && !doorSolved)
        {
            options.add("Speak to the magic door");
        }
        options.add("Walk somewhere");
        options.add("Show the map");
        options.add("Search the room");
        options.add("Find an item on the map");
        options.add("Check Inventory");
        options.add("Sort inventory A-Z");
        options.add("Sort inventory by length");
        options.add("Use an item");
        options.add("Drop all of an item");
        options.add("Check Status");
        options.add("Rank my stats");
        options.add("Save checkpoint");
        options.add("Load checkpoint");
        options.add("Quit");

        for (int i = 0; i < options.size(); i++)
        {
            System.out.println((i + 1) + ". " + options.get(i));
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

    public static void pause()
    {
        System.out.println("\n(Press Enter to continue)");
        input.nextLine();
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

    public static void walk(CastleMap map)
    {
        System.out.println("Which way? (North, South, East, West)");
        String sDir = input.nextLine().trim();
        if (sDir.length() > 0)
        {
            sDir = sDir.substring(0, 1).toUpperCase() + sDir.substring(1).toLowerCase();
        }
        if (map.move(sDir))
        {
            System.out.println("You walk " + sDir + " into the " + map.getRoomName() + ".");
        }
        else
        {
            System.out.println("You can't go that way.");
        }
    }

    public static void search(Player player, CastleMap map)
    {
        String sItem = map.takeItemHere();
        if (sItem.isEmpty())
        {
            System.out.println("You find nothing useful here.");
        }
        else
        {
            player.inventory.add(sItem);
            System.out.println("You found: " + sItem);
        }
    }

    public static void findItem(CastleMap map)
    {
        System.out.println("Which item? " + String.join(", ", CastleMap.LOOT));
        String sItem = input.nextLine().trim();
        String sRoom = map.whereIs(sItem);
        if (sRoom == null)
        {
            System.out.println("That isn't lying anywhere on the map (maybe you already have it).");
        }
        else
        {
            System.out.println("Your instincts say the " + sItem + " is in the " + sRoom + ".");
        }
    }

    public static void tryChest(Player player)
    {
        System.out.println("The chest is engraved: \"The digits of the code must add to "
            + Locks.CHEST_SUM + ".\" Enter a code:");
        try
        {
            int nCode = Integer.parseInt(input.nextLine().trim());
            if (Locks.chestOpens(nCode))
            {
                chestOpened = true;
                player.inventory.add("Silver Gem");
                player.inventory.add("Rusty Nail");
                player.inventory.add("Rusty Nail");
                System.out.println("Click! Inside: a Silver Gem... and two Rusty Nails.");
            }
            else
            {
                System.out.println("The lock doesn't move.");
            }
        }
        catch (NumberFormatException e)
        {
            System.out.println("The code has to be a number.");
        }
    }

    public static void tryMagicDoor(Player player)
    {
        System.out.println("The door whispers: \"Say a word that reads the same backwards.\"");
        if (Locks.doorAccepts(input.nextLine()))
        {
            doorSolved = true;
            player.inventory.add("Mirror Shard");
            player.mind += 2;
            System.out.println("The door glows and hands you a Mirror Shard. (Mind +2)");
        }
        else
        {
            System.out.println("The door stays silent.");
        }
    }

    public static void useItem(Player player)
    {
        System.out.println("Use which item?");
        String sItem = input.nextLine().trim();
        // binary search only works on a SORTED list, so sort first
        MasterUtils.insertionSort(player.inventory);
        int nPos = MasterUtils.recBinSearch(player.inventory, sItem);
        if (nPos == -1)
        {
            System.out.println("You don't have that.");
        }
        else if (sItem.equals("Healing Potion"))
        {
            player.inventory.remove(nPos);
            player.health = Math.min(100, player.health + 20);
            System.out.println("You drink the potion. Health is now " + player.health + "%.");
        }
        else
        {
            System.out.println("You hold up the " + sItem + ". Nothing happens.");
        }
    }

    public static void dropAll(Player player)
    {
        System.out.println("Drop which item (every copy)?");
        String sItem = input.nextLine().trim();
        int nDropped = MasterUtils.removeAll(player.inventory, sItem);
        System.out.println("Dropped " + nDropped + ". Inventory: " + player.inventory);
    }

    public static void rankStats(Player player)
    {
        Stats stats = new Stats(player);
        System.out.println("Your best stat is " + stats.bestStat() + ".");
        stats.rank();
        stats.print();
    }

    public static void status(Player player)
    {
        System.out.printf("%-15s%d%%%n","Health:", player.health);
        System.out.printf("%-15s%d%n","Strength:", player.strength);
        System.out.printf("%-15s%d%n", "Agility:", player.agility);
        System.out.printf("%-15s%d%n", "Defense:", player.defense);
        System.out.printf("%-15s%d%n", "Will:", player.will);
        System.out.printf("%-15s%d%n", "Dexterity:", player.dex);
        System.out.printf("%-15s%d%n", "Mind:", player.mind);
        System.out.printf("%-15s%.1f%%%n","Spirit Resist:", (player.spiritResist * 100));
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
