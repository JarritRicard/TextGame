/**
 * Locks: the two puzzles. The game code is written; the recursion lives in MasterUtils.
 */
public class Locks
{
    /** The chest in the Treasury opens when the code's digits add up to this. */
    public static final int CHEST_SUM = 21;

    /**
     * The Treasury chest: opens if the digits of nCode add up to CHEST_SUM (e.g. 489 or 777).
     * Uses MasterUtils.recDigitSum.
     * @param nCode the code the player typed
     * @return true if it opens
     */
    public static boolean chestOpens(int nCode)
    {
        return nCode >= 0 && MasterUtils.recDigitSum(nCode) == CHEST_SUM;
    }

    /**
     * The Chapel's magic door: the password must be a palindrome of at least 3 letters
     * (case does not matter, so "Level" works). Uses MasterUtils.isPalindrome.
     * @param sWord the word the player typed
     * @return true if the door accepts it
     */
    public static boolean doorAccepts(String sWord)
    {
        String sClean = sWord.trim().toLowerCase();
        return sClean.length() >= 3 && MasterUtils.isPalindrome(sClean);
    }
}
