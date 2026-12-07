/**
 * CastleMap: the castle as a 2D array of rooms, plus where the player is standing.
 *
 * Layout (row, col), the same idea as arr[row][col]:
 *
 *            col 0       col 1         col 2
 *   row 0    Tower       Chapel        Armory
 *   row 1    Library     Great Hall    Treasury
 *   row 2    Kitchen     Bedchamber    Cellar
 *
 * North is row - 1, South is row + 1, West is col - 1, East is col + 1.
 * The player starts in the Bedchamber: row 2, col 1.
 */
public class CastleMap
{
    private final String[][] saRooms =
    {
        {"Tower", "Chapel", "Armory"},
        {"Library", "Great Hall", "Treasury"},
        {"Kitchen", "Bedchamber", "Cellar"}
    };

    /** Same shape as saRooms. "" means nothing on the floor in that room. */
    private final String[][] saItems = new String[3][3];

    private int nRow = 2;
    private int nCol = 1;

    /** Loot that gets scattered around the castle at the start of each game. */
    public static final String[] LOOT = {"Torch", "Healing Potion", "Old Scroll", "Silver Dagger"};

    /**
     * Builds the map and scatters the loot into random, different rooms.
     */
    public CastleMap()
    {
        for (int i = 0; i < saItems.length; i++)
        {
            for (int j = 0; j < saItems[i].length; j++)
            {
                saItems[i][j] = "";
            }
        }
        placeLoot();
    }

    /**
     * Puts each LOOT item in a different room. Room number n (0 to 8) becomes
     * row n / 3 and col n % 3, so 5 is row 1, col 2 (Treasury).
     * Uses MasterUtils.genRandomUnique. Until that is written, the loot goes in rooms 0, 1, 2, 3.
     */
    private void placeLoot()
    {
        int[] naRoomNums;
        try
        {
            naRoomNums = MasterUtils.genRandomUnique(LOOT.length, 0, 9);
        }
        catch (UnsupportedOperationException e)
        {
            naRoomNums = new int[] {0, 1, 2, 3};
        }
        for (int i = 0; i < LOOT.length; i++)
        {
            saItems[naRoomNums[i] / 3][naRoomNums[i] % 3] = LOOT[i];
        }
    }

    /** @return the name of the room the player is in */
    public String getRoomName()
    {
        return saRooms[nRow][nCol];
    }

    /** @return the player's row */
    public int getRow()
    {
        return nRow;
    }

    /** @return the player's column */
    public int getCol()
    {
        return nCol;
    }

    /** @return the item grid (for "Find an item" and the tester) */
    public String[][] getItems()
    {
        return saItems;
    }

    /** @return the room-name grid */
    public String[][] getRooms()
    {
        return saRooms;
    }

    /**
     * [PRACTICE]
     * Moves the player one room in sDirection ("North", "South", "East" or "West").
     * If that would walk off the edge of the map, do NOT move and return false.
     * Example: from the Bedchamber (2, 1), "North" goes to the Great Hall (1, 1) and returns true;
     * "South" would be row 3, which does not exist, so it returns false.
     * HINT: work out the new row and col first, check 0 <= newRow < saRooms.length and
     * 0 <= newCol < saRooms[newRow].length, and only then change nRow and nCol.
     * @param sDirection the direction to walk
     * @return true if the player moved
     */
    public boolean move(String sDirection)
    {
        int nNewRow = nRow;
        int nNewCol = nCol;

        switch (sDirection.toLowerCase())
        {
            case "south" -> nNewRow++;
            case "north" -> nNewRow--;
            case "east" -> nNewCol++;
            case "west" -> nNewCol--;
            default -> {
                return false;
            }
        }
        if (nNewRow < 0 || nNewRow >= saRooms.length || nNewCol < 0 || saRooms[nNewRow].length <= nNewCol)
        {
            return false;
        }
        else
        {
            nRow = nNewRow;
            nCol = nNewCol;
            return true;
        }
        // TODO: write this method (read the Javadoc and HINTs above first)
//        throw new UnsupportedOperationException("TODO: move");
    }

    /**
     * [PRACTICE]
     * Builds the map as text, one line per row, each room padded to 12 characters with
     * printf-style formatting, and the player's room shown as [X] instead of its name.
     * Example with the player in the Bedchamber:
     *   "Tower       Chapel      Armory      \n"
     * + "Library     Great Hall  Treasury    \n"
     * + "Kitchen     [X]         Cellar      \n"
     * HINT: nested loops over saRooms. String.format("%-12s", sName) pads to 12.
     * @return the map as one String
     */
    public String mapToString()
    {
        StringBuilder sOutput = new StringBuilder();

        for (int i = 0; i < saRooms.length; i++)
        {
            for (int j = 0; j < saRooms[i].length; j++)
            {
                if (nRow == i && nCol == j)
                {
                    sOutput.append(String.format("%-12s", "[X]"));
                }
                else
                {
                    sOutput.append(String.format("%-12s", saRooms[i][j]));
                }
            }
            sOutput.append("\n");
        }
        return sOutput.toString();
        // TODO: write this method (read the Javadoc and HINTs above first)
//        throw new UnsupportedOperationException("TODO: mapToString");
    }

    /**
     * Takes whatever is on the floor of the current room ("" if nothing).
     * @return the item name, or ""
     */
    public String takeItemHere()
    {
        String sItem = saItems[nRow][nCol];
        saItems[nRow][nCol] = "";
        return sItem;
    }

    /**
     * Says which room an item is lying in, using MasterUtils.linSearch(String[][], String).
     * @param sItem the item to look for
     * @return the room name, or null if it is not on the map
     */
    public String whereIs(String sItem)
    {
        int[] naPos = MasterUtils.linSearch(saItems, sItem);
        if (naPos[0] == -1)
        {
            return null;
        }
        return saRooms[naPos[0]][naPos[1]];
    }
}
