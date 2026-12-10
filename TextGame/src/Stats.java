/**
 * Stats: the player's stats as two PARALLEL arrays.
 * saNames[i] and naValues[i] always describe the same stat, so
 * saNames[2] = "Defense" goes with naValues[2] = 5.
 */
public class Stats
{
    private final String[] saNames = {"Health", "Strength", "Defense", "Agility", "Will", "Dexterity", "Mind"};
    private final int[] naValues;

    /**
     * Copies the player's numbers into the parallel arrays.
     * @param player the player
     */
    public Stats(Player player)
    {
        naValues = new int[] {player.health, player.strength, player.defense, player.agility,
            player.will, player.dex, player.mind};
    }

    /** @return the names array (for the tester) */
    public String[] getNames()
    {
        return saNames;
    }

    /** @return the values array (for the tester) */
    public int[] getValues()
    {
        return naValues;
    }

    /**
     * The player's strongest stat, using MasterUtils.maxIndex.
     * @return the stat's name, e.g. "Health"
     */
    public String bestStat()
    {
        return saNames[MasterUtils.maxIndex(naValues)];
    }

    /**
     * [PRACTICE]
     * Sorts the stats from HIGHEST value to LOWEST using selection sort.
     * TRAP: every time you swap two values in naValues, swap the same two slots in saNames,
     * or the names stop matching their numbers.
     * Example: Health 100, Mind 7, Defense 5, Will 5, ... (ties can be in either order).
     * HINT: for descending, find the SMALLEST in 0..nEnd and swap it to nEnd.
     */
    public void rank()
    {
        // TODO: write this method (read the Javadoc and HINTs above first)

        int nUpper = naValues.length - 1;

        while (nUpper > 0)
        {
            int nLowIndex = 0;
            for (int i = 0; i <= nUpper; i++)
            {
                if (naValues[nLowIndex] > naValues[i])
                {
                    nLowIndex = i;
                }
            }
            swap(naValues, nLowIndex, nUpper);
            swap(saNames, nLowIndex, nUpper--);
        }
        //throw new UnsupportedOperationException("TODO: rank");
    }
    public void swap(int[] naVals, int nPos1, int nPos2)
    {
        int nTemp = naVals[nPos1];
        naVals[nPos1] = naVals[nPos2];
        naVals[nPos2] = nTemp;
    }
    public void swap(String[] saVals, int nPos1, int nPos2)
    {
        String sTemp = saVals[nPos1];
        saVals[nPos1] = saVals[nPos2];
        saVals[nPos2] = sTemp;
    }

    /** Prints "1. Health  100" style lines in the current order. */
    public void print()
    {
        for (int i = 0; i < saNames.length; i++)
        {
            System.out.printf("%d. %-12s%d%n", i + 1, saNames[i], naValues[i]);
        }
    }
}
