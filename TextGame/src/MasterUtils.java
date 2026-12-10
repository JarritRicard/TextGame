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
        bubbleSort(alVals);
        // TODO: write this method (read the Javadoc and HINTs above first)
//        throw new UnsupportedOperationException("TODO: insertionSort");
    }

    /**
     * [Self-Practice]
     * Bubble Sort is a sort on an ArrayList of Strings, alphabetically
     * "Torch".compareTo("Silver Dagger") > 0
     * @param alVals
     */
    public static void bubbleSort(ArrayList<String> alVals)
    {
        for (int nEnd = alVals.size() - 1; nEnd > 0; nEnd--)
        {
            for (int i = 0; i < nEnd; i++)
            {
                if (alVals.get(i + 1).compareToIgnoreCase(alVals.get(i)) < 0)
                {
                    swap(alVals, i, i + 1);
                }
            }
        }
    }

    /**
     * [Self-Practice]
     * Sorts an ArrayList by repeatedly finding the minimum element (ascending) from the
     * unsorted part and putting it at the beginning
     * Step 1: ArrayList alVals with N size
     * Step 2: Initialize i = 0
     * Step 3: If (i < N - 1) "Check for any element within the array list where j > i AND ArrayList[j] < ArrayList[i]
     * then swap ArrayList[i] and ArrayList[j]</>
     * @param alVals
     */
    public static void selectionSort(ArrayList<String> alVals)
    {
        int alLength = alVals.size() - 1;

        while (alLength > 0)
        {
            int nLowIndex = 0;
            for (int i = 0; i <= alLength; i++)
            {
                if (alVals.get(i).compareTo(alVals.get(nLowIndex)) < 0)
                {
                    nLowIndex = i;
                }
            }
            swap(alVals, nLowIndex, alLength--);
        }
    }

    /**
     * Using ArrayList.get(int Index) (reads) and ArrayList.set(int Index, "element to set") (writes) to swap String Elements within
     * an Array list
     * @param alVals String Array being passed in
     * @param nPos1 Index of the first String Value to be swapped into nPos2
     * @param nPos2 Index of the second String Value to be swapped into nPos1
     */
    public static void swap(ArrayList<String> alVals, int nPos1, int nPos2)
    {
        String sTemp = alVals.get(nPos1);
        alVals.set(nPos1, alVals.get(nPos2));
        alVals.set(nPos2, sTemp);
    }

    /**
     * [PRACTICE]
     * Sorts by length (shortest first), then alphabetically for equal lengths.
     * ["Torch", "Key", "Ale", "Dagger"] becomes ["Ale", "Key", "Torch", "Dagger"].
     * HINT: any sort you like. Write the "comes after" test first:longer, OR same length AND compareTo greater than 0.
     *    Scenario	                    Return Value	                        Example
     *    stringA comes first	       Negative (< 0)	               "apple".compareTo("banana") → -1
     *    stringB comes first	       Positive (> 0)	               "banana".compareTo("apple") → 1
     *    Both strings are equal	Zero        (0)	                       "apple".compareTo("apple") → 0
     * longer, OR same length AND compareTo greater than 0.
     * @param alVals the list to sort (changed in place)
     */
    public static void sortByLenOrdered(ArrayList<String> alVals)
    {
        // TODO: write this method (read the Javadoc and HINTs above first)
        int nEnd = alVals.size() - 1;
        while (nEnd > 0)
        {
            int nLargeIndex = 0;
            int nMax = alVals.get(nLargeIndex).length();

            for(int i = 1; i <= nEnd; i++)
            {
                int nLen = alVals.get(i).length();
                if (nLen > nMax || nLen == nMax && alVals.get(i).compareTo(alVals.get(nLargeIndex)) > 0)
                {
                    nLargeIndex = i;
                    nMax = nLen;
                }
            }
            swap(alVals, nLargeIndex, nEnd--);
        }

        //throw new UnsupportedOperationException("TODO: sortByLenOrdered");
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
        return recBinSearch(alVals, sSearch, 0, alVals.size() - 1);
        //throw new UnsupportedOperationException("TODO: recBinSearch");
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
        int nMid = (nHigh + nLow) / 2;
        //Base cases:
        if (nLow > nHigh)
        {
            return -1;
        }
        if (alVals.get(nMid).equals(sSearch))
        {
            return nMid;
        }
        //recursive case
        int nTest = alVals.get(nMid).compareTo(sSearch);
        if (alVals.get(nMid).compareTo(sSearch) < 0)
        {
            nLow = nMid + 1;
            return recBinSearch(alVals, sSearch, nLow, nHigh);
        }
        if (alVals.get(nMid).compareTo(sSearch) > 0)
        {
            nHigh = nMid - 1;
            return recBinSearch(alVals, sSearch, nLow, nHigh);
        }
        return -1;
//        throw new UnsupportedOperationException("TODO: recBinSearch");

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
        int nCount = 0;
        // TODO: write this method (read the Javadoc and HINTs above first)
        for (int i = 0; i < alVals.size();)
        {
            if (alVals.get(i).equals(sTarget))
            {
                alVals.remove(i);
                nCount++;
            }
            else
            {
                i++;
            }
        }
        return nCount;
       //throw new UnsupportedOperationException("TODO: removeAll");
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
        if (nUpper - nLower < nSize)
        {
            return null;
        }
        int[] naReturn = new int[nSize];

        for (int i = 0; i < naReturn.length;)
        {

            int nValue = (int) (Math.random() * (nUpper - nLower) + nLower);
            boolean isUsed = false;

            for (int nFilledCount = 0; nFilledCount < i; nFilledCount++)
            {
                if (naReturn[nFilledCount] == nValue)
                {
                    isUsed = true;
                }
            }
            if(!isUsed)
            {
                naReturn[i++] = nValue;
            }
        }
        return naReturn;
        // TODO: write this method (read the Javadoc and HINTs above first)
//        throw new UnsupportedOperationException("TODO: genRandomUnique");
    }

    /**
     * [Self-Made YAY]
     * Linear search on a 1D integer array, returns the index{i} of the searched value{nSearch}
     * returns -1 if the value does not exist in the array
     * @param naVals array being passed into the method
     * @param nSearch int value being passed into the method
     * @return {i} or {-1}
     */

    public static int linSearch(int[] naVals, int nSearch)
    {
        for (int i = 0; i < naVals.length; i++)
        {
            if (naVals[i] == nSearch)
            {
                return i;
            }
        }
        return -1;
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
//        int nIndexReturn = 0;
//        int nReturnRow = -1;
//        int nReturnCol = -1;
        for (int i = 0; i < saGrid.length; i++)
        {
            for (int j = 0; j < saGrid[i].length; j++)
            {
                if (saGrid[i][j].equals(sSearch))
                {
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {-1, -1};
        // TODO: write this method (read the Javadoc and HINTs above first)
//        throw new UnsupportedOperationException("TODO: linSearch");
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
        int nMax = naVals[0];
        int nPos = 0;
        for (int i = 1; i < naVals.length; i++)
        {
            if (nMax < naVals[i])
            {
                nMax = naVals[i];
                nPos = i;
            }
        }
        return nPos;
        // TODO: write this method (read the Javadoc and HINTs above first)
//        throw new UnsupportedOperationException("TODO: maxIndex");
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
        int[] naReturn = new int[naVals.length + 1];
        for (int i = 0; i < naVals.length; i++)
        {
            naReturn[i] = naVals[i];
        }
        naReturn[naVals.length] = nNewElem;
        return naReturn;
        // TODO: write this method (read the Javadoc and HINTs above first)
//        throw new UnsupportedOperationException("TODO: append");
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
        if (naVals.length < (nEnd - nStart))
        {
            return null;
        }
        int[] naReturn = new int[nEnd - nStart];
        for (int i = 0; i < naReturn.length; i++)
        {
            naReturn[i] = naVals[nStart++];
        }
        return naReturn;
        // TODO: write this method (read the Javadoc and HINTs above first)
//        throw new UnsupportedOperationException("TODO: subArray");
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
        int nIndex1 = 0, nIndex2 = 0, nIndexR = 0;
        while (nIndex1 < naVals1.length && nIndex2 < naVals2.length)
        {
            if (naVals1[nIndex1] >= naVals2[nIndex2])
            {
                naResult[nIndexR++] = naVals2[nIndex2++];
            }
            else
            {
                naResult[nIndexR++] = naVals1[nIndex1++];
            }
        }
        while (nIndex1 < naVals1.length)
        {
            naResult[nIndexR++] = naVals1[nIndex1++];
        }
        while (nIndex2 < naVals2.length)
        {
            naResult[nIndexR++] = naVals2[nIndex2++];
        }
        // TODO: write this method (read the Javadoc and HINTs above first)
//        throw new UnsupportedOperationException("TODO: merge");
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
        //base case:
        //if the length is equal to 0 or 1 the array is already sorted/has one element left (which means it is also sorted)
        if (naVals.length == 0 || naVals.length == 1)
        {
            //Void methods can return, just do not put a value beside it
            return;
        }
        //Split the array into two halfs
        int[] naHalf1 = subArray(naVals, 0, naVals.length / 2);
        int[] naHalf2 = subArray(naVals, naVals.length / 2, naVals.length);
        mergeSort(naHalf1);
        mergeSort(naHalf2);
        merge(naHalf1, naHalf2, naVals);
        //throw new UnsupportedOperationException("TODO: mergeSort");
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
        //Base Case:
        if (nVal < 10)
        {
            return nVal;
        }
        return nVal % 10 + recDigitSum(nVal / 10);
        //throw new UnsupportedOperationException("TODO: recDigitSum");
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
        if (sVal.length() == 1 || sVal.isEmpty())
        {
            return true;
        }
        // TODO: write this method (read the Javadoc and HINTs above first)
        return sVal.charAt(0) == sVal.charAt(sVal.length() - 1) && isPalindrome(sVal.substring(1, sVal.length() - 1));
        //throw new UnsupportedOperationException("TODO: isPalindrome");
    }
}
