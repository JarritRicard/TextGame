/**
 * ScoreBoard: how many turns each escape took this session. Fewer turns is better.
 */
public class ScoreBoard
{
    private int[] naScores = new int[0];

    /** @return the scores array (for the tester) */
    public int[] getScores()
    {
        return naScores;
    }

    /**
     * [PRACTICE]
     * Adds one score using MasterUtils.append.
     * TRAP: append returns a NEW array. If you do not store it back in naScores, nothing changes.
     * @param nTurns turns the escape took
     */
    public void addScore(int nTurns)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        naScores = MasterUtils.append(naScores, nTurns);
        //throw new UnsupportedOperationException("TODO: addScore");
    }

    /**
     * [PRACTICE]
     * Sorts naScores with MasterUtils.mergeSort (lowest first), then returns the best
     * (up to) 5 as "1. 7 turns\n2. 12 turns\n" and so on. Returns "No escapes yet.\n" if empty.
     * HINT: loop while i < 5 AND i < naScores.length, so 2 scores does not crash.
     * @return the top-5 table as text
     */
    public String top5()
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        if (naScores.length == 0)
        {
            return "No escapes yet.\n";
        }
        MasterUtils.mergeSort(naScores);
        int i = 0;
        String sOutput = "";
        while (i < 5 && i < naScores.length)
        {
            sOutput += String.format("%d. %d turns\n", i + 1, naScores[i++]);
        }
        return sOutput;
        //throw new UnsupportedOperationException("TODO: top5");
    }
}
