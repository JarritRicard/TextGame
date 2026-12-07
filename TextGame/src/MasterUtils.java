import java.util.ArrayList;

/**
 * MasterUtils for TextGame: the sorts, searches and recursion the game uses.
 *
 * These are the same methods as the FinalPrep practice set, some rewritten for ArrayList.
 * Methods tagged [PRACTICE] are yours to write. Until you do, they throw a TODO and the
 * game prints "TODO" instead of crashing. Run GameTester to check them.
 *
 * Rule: no java.util.Arrays or Collections helpers (instructor's rule for the final).
 */
public class MasterUtils
{
    // =====================================================================
    //  ArrayList sorting and searching (used by the inventory)
    // =====================================================================

    /**
     * [PRACTICE]
     * Insertion sort on an ArrayList of Strings, alphabetical (A to Z).
     * ["Torch", "Apple", "Key"] becomes ["Apple", "Key", "Torch"].
     * HINT: same as insertionSort(String[]) but use alVals.get(k) and alVals.set(k + 1, ...)
     * instead of [k] and [k + 1]. size() instead of length.
     * @param alVals the list to sort (changed in place)
     */
    public static void insertionSort(ArrayList<String> alVals)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: insertionSort");
    }

    /**
     * [PRACTICE]
     * Sorts by length (shortest first), then alphabetically for equal lengths.
     * ["Torch", "Key", "Ale", "Dagger"] becomes ["Ale", "Key", "Torch", "Dagger"].
     * HINT: any sort you like. Write the "comes after" test first:
     * longer, OR same length AND compareTo greater than 0.
     * @param alVals the list to sort (changed in place)
     */
    public static void sortByLenOrdered(ArrayList<String> alVals)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: sortByLenOrdered");
    }

    /**
     * Helper for sortByLenOrdered: true if sA belongs AFTER sB.
     * @param sA first String
     * @param sB second String
     * @return true if sA is longer, or the same length and later alphabetically
     */
    public static boolean comesAfterByLength(String sA, String sB)
    {
        return sA.length() > sB.length()
            || (sA.length() == sB.length() && sA.compareTo(sB) > 0);
    }

    /**
     * [PRACTICE]
     * Recursive binary search on a SORTED ArrayList of Strings (no loops). Wrapper.
     * @param alVals the sorted list
     * @param sSearch the String to find
     * @return the index of sSearch, or -1
     */
    public static int recBinSearch(ArrayList<String> alVals, String sSearch)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: recBinSearch");
    }

    /**
     * [PRACTICE]
     * Recursive helper. Base cases: nLow greater than nHigh (return -1), or found at nMid.
     * Recursive case: search ONE half.
     * @param alVals the sorted list
     * @param sSearch the String to find
     * @param nLow lowest index still in play
     * @param nHigh highest index still in play
     * @return the index of sSearch, or -1
     */
    public static int recBinSearch(ArrayList<String> alVals, String sSearch, int nLow, int nHigh)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: recBinSearch");
    }

    /**
     * [PRACTICE]
     * Removes EVERY copy of sTarget from the list. Returns how many were removed.
     * ["Nail", "Nail", "Gem"] with "Nail" becomes ["Gem"] and returns 2.
     * TRAP: looping forward and removing skips the element that slides into the gap,
     * so two Nails side by side leaves one behind.
     * HINT: loop BACKWARDS, or only i++ when you did not remove.
     * @param alVals the list to change
     * @param sTarget the String to remove
     * @return number removed
     */
    public static int removeAll(ArrayList<String> alVals, String sTarget)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: removeAll");
    }

    // =====================================================================
    //  1D and 2D arrays (used by the map, stats and scores)
    // =====================================================================

    /**
     * [PRACTICE]
     * Array of nSize UNIQUE random ints from nLower (inclusive) to nUpper (exclusive).
     * Returns null if the range is smaller than nSize.
     * Used to drop the loot into different rooms (room number 0..8).
     * HINT: only move to the next slot once you have stored a value; only search the filled part.
     * @param nSize how many values
     * @param nLower lowest value (inclusive)
     * @param nUpper upper bound (exclusive)
     * @return the unique values, or null
     */
    public static int[] genRandomUnique(int nSize, int nLower, int nUpper)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: genRandomUnique");
    }

    /**
     * [PRACTICE]
     * Linear search on a 2D String array. Returns {row, col} of the first match
     * (using .equals), or {-1, -1}. Used by "Find an item on the map".
     * @param saGrid the 2D array
     * @param sSearch the String to find
     * @return {row, col} or {-1, -1}
     */
    public static int[] linSearch(String[][] saGrid, String sSearch)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: linSearch");
    }

    /**
     * [PRACTICE]
     * Index of the largest value (first one on a tie). Used for "best stat".
     * HINT: track the INDEX. Start at 0, compare from 1.
     * @param naVals the array (not empty)
     * @return index of the max
     */
    public static int maxIndex(int[] naVals)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: maxIndex");
    }

    /**
     * [PRACTICE]
     * Returns a NEW array one longer with nNewElem at the end. The caller must save it:
     * naScores = MasterUtils.append(naScores, 12);
     * @param naVals the original array
     * @param nNewElem the value to add
     * @return the new, longer array
     */
    public static int[] append(int[] naVals, int nNewElem)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: append");
    }

    /**
     * [PRACTICE]
     * New array of naVals[nStart] up to but NOT including naVals[nEnd]. null if the range is bad.
     * @param naVals the source
     * @param nStart first index (inclusive)
     * @param nEnd last index (exclusive)
     * @return the piece, or null
     */
    public static int[] subArray(int[] naVals, int nStart, int nEnd)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: subArray");
    }

    /**
     * [PRACTICE]
     * Merges two SORTED arrays into naResult (which is exactly the combined length).
     * HINT: three indexes; copy the smaller while both have values; then copy leftovers.
     * @param naVals1 first sorted array
     * @param naVals2 second sorted array
     * @param naResult where the merged values go
     */
    public static void merge(int[] naVals1, int[] naVals2, int[] naResult)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: merge");
    }

    /**
     * [PRACTICE]
     * Merge sort, splitting with subArray (no java.util.Arrays). Used by the high-score table.
     * Base case: length 0 or 1. Recursive case: split, sort each half, merge back into naVals.
     * @param naVals the array to sort (in place)
     */
    public static void mergeSort(int[] naVals)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: mergeSort");
    }

    // =====================================================================
    //  Recursion (used by the locks)
    // =====================================================================

    /**
     * [PRACTICE]
     * Sum of the digits, RECURSIVE (no loops). recDigitSum(489) = 21.
     * Base case: a number less than 10 is its own digit sum.
     * @param nVal a number 0 or larger
     * @return the digit sum
     */
    public static int recDigitSum(int nVal)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: recDigitSum");
    }

    /**
     * [PRACTICE]
     * Recursive palindrome check (no loops). "level" is true, "lever" is false.
     * Base case: length 0 or 1 is true; ends differ is false.
     * Recursive case: check sVal.substring(1, sVal.length() - 1).
     * @param sVal the word
     * @return true if it reads the same both ways
     */
    public static boolean isPalindrome(String sVal)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        throw new UnsupportedOperationException("TODO: isPalindrome");
    }
}
