import java.util.ArrayList;

/**
 * GameTester: run main to check every [PRACTICE] method in the game.
 * Each line shows PASS, FAIL (with what went wrong) or TODO (not written yet).
 */
public class GameTester
{
    private static int nPass = 0;
    private static int nFail = 0;
    private static int nTodo = 0;

    private interface Check
    {
        void run();
    }

    private static void test(String sName, Check check)
    {
        try
        {
            check.run();
            nPass++;
            System.out.printf("PASS  %s%n", sName);
        }
        catch (UnsupportedOperationException e)
        {
            nTodo++;
            System.out.printf("TODO  %s%n", sName);
        }
        catch (AssertionError e)
        {
            nFail++;
            System.out.printf("FAIL  %s -> %s%n", sName, e.getMessage());
        }
        catch (Throwable e)
        {
            nFail++;
            System.out.printf("FAIL  %s -> crashed: %s%n", sName, e);
        }
    }

    private static String str(int[] naVals)
    {
        if (naVals == null)
        {
            return "null";
        }
        String s = "{";
        for (int i = 0; i < naVals.length; i++)
        {
            s += (i > 0 ? ", " : "") + naVals[i];
        }
        return s + "}";
    }

    private static void eq(String sWhat, Object expected, Object actual)
    {
        String sExp = String.valueOf(expected);
        String sAct = String.valueOf(actual);
        if (!sExp.equals(sAct))
        {
            throw new AssertionError(sWhat + ": expected " + sExp + " but got " + sAct);
        }
    }

    private static void yes(String sWhat, boolean bCondition)
    {
        if (!bCondition)
        {
            throw new AssertionError(sWhat);
        }
    }

    private static ArrayList<String> list(String... saVals)
    {
        ArrayList<String> al = new ArrayList<>();
        for (String s : saVals)
        {
            al.add(s);
        }
        return al;
    }

    public static void main(String[] args)
    {
        System.out.println("===== MasterUtils =====");
        test("insertionSort(ArrayList)", () ->
        {
            ArrayList<String> al = list("Torch", "Apple", "Key", "Apple");
            MasterUtils.insertionSort(al);
            eq("A to Z", "[Apple, Apple, Key, Torch]", al);
            ArrayList<String> alEmpty = list();
            MasterUtils.insertionSort(alEmpty);
        });
        test("sortByLenOrdered(ArrayList)", () ->
        {
            ArrayList<String> al = list("Torch", "Key", "Ale", "Dagger", "Axe");
            MasterUtils.sortByLenOrdered(al);
            eq("length, then A to Z", "[Ale, Axe, Key, Torch, Dagger]", al);
        });
        test("recBinSearch(ArrayList)", () ->
        {
            ArrayList<String> al = list("Gem", "Key", "Nail", "Potion", "Torch");
            for (int i = 0; i < al.size(); i++)
            {
                eq("find " + al.get(i), i, MasterUtils.recBinSearch(al, al.get(i)));
            }
            eq("missing", -1, MasterUtils.recBinSearch(al, "Sword"));
            eq("empty list", -1, MasterUtils.recBinSearch(list(), "Key"));
        });
        test("removeAll (the side-by-side trap)", () ->
        {
            ArrayList<String> al = list("Gem", "Rusty Nail", "Rusty Nail", "Key", "Rusty Nail");
            eq("count", 3, MasterUtils.removeAll(al, "Rusty Nail"));
            eq("list after", "[Gem, Key]", al);
        });
        test("genRandomUnique", () ->
        {
            for (int nTry = 0; nTry < 50; nTry++)
            {
                int[] na = MasterUtils.genRandomUnique(9, 0, 9);
                for (int nWant = 0; nWant < 9; nWant++)
                {
                    boolean bFound = false;
                    for (int n : na)
                    {
                        bFound = bFound || n == nWant;
                    }
                    yes("genRandomUnique(9, 0, 9) is missing " + nWant + ": " + str(na), bFound);
                }
            }
            yes("too-small range returns null", MasterUtils.genRandomUnique(5, 0, 3) == null);
        });
        test("linSearch(String[][])", () ->
        {
            String[][] sa = {{"", "Torch"}, {"", ""}, {"Gem", "Torch"}};
            eq("Torch", "{0, 1}", str(MasterUtils.linSearch(sa, "Torch")));
            eq("Gem", "{2, 0}", str(MasterUtils.linSearch(sa, "Gem")));
            eq("missing", "{-1, -1}", str(MasterUtils.linSearch(sa, "Key")));
        });
        test("maxIndex", () ->
        {
            eq("{1, 9, 4, 9}", 1, MasterUtils.maxIndex(new int[] {1, 9, 4, 9}));
            eq("{-3, -1}", 1, MasterUtils.maxIndex(new int[] {-3, -1}));
            eq("{100, 1, 5}", 0, MasterUtils.maxIndex(new int[] {100, 1, 5}));
        });
        test("append(int[], int)", () ->
        {
            int[] na = {4, 2};
            eq("append", "{4, 2, 7}", str(MasterUtils.append(na, 7)));
            eq("original unchanged", "{4, 2}", str(na));
            eq("to empty", "{1}", str(MasterUtils.append(new int[0], 1)));
        });
        test("subArray", () ->
        {
            int[] na = {10, 20, 30, 40};
            eq("1..3", "{20, 30}", str(MasterUtils.subArray(na, 1, 3)));
            eq("bad range", "null", str(MasterUtils.subArray(na, 2, 9)));
        });
        test("merge", () ->
        {
            int[] naOut = new int[5];
            MasterUtils.merge(new int[] {1, 5, 9}, new int[] {2, 6}, naOut);
            eq("merge", "{1, 2, 5, 6, 9}", str(naOut));
        });
        test("mergeSort", () ->
        {
            int[] na = {12, 7, 30, 7, 2, 19};
            MasterUtils.mergeSort(na);
            eq("sort", "{2, 7, 7, 12, 19, 30}", str(na));
            int[] naOne = {5};
            MasterUtils.mergeSort(naOne);
            int[] naNone = {};
            MasterUtils.mergeSort(naNone);
        });
        test("recDigitSum", () ->
        {
            eq("489", 21, MasterUtils.recDigitSum(489));
            eq("7", 7, MasterUtils.recDigitSum(7));
            eq("1000", 1, MasterUtils.recDigitSum(1000));
        });
        test("isPalindrome", () ->
        {
            eq("level", true, MasterUtils.isPalindrome("level"));
            eq("noon", true, MasterUtils.isPalindrome("noon"));
            eq("lever", false, MasterUtils.isPalindrome("lever"));
            eq("empty", true, MasterUtils.isPalindrome(""));
        });

        System.out.println("\n===== Game classes =====");
        test("CastleMap.move", () ->
        {
            CastleMap map = new CastleMap();
            eq("start", "Bedchamber", map.getRoomName());
            eq("South off the edge returns", false, map.move("South"));
            eq("still in", "Bedchamber", map.getRoomName());
            eq("North returns", true, map.move("North"));
            eq("after North", "Great Hall", map.getRoomName());
            eq("East returns", true, map.move("East"));
            eq("after East", "Treasury", map.getRoomName());
            eq("East off the edge returns", false, map.move("East"));
            map.move("North");
            eq("North again", "Armory", map.getRoomName());
            eq("North off the top returns", false, map.move("North"));
            map.move("West");
            map.move("West");
            eq("two Wests", "Tower", map.getRoomName());
            eq("West off the edge returns", false, map.move("West"));
        });
        test("CastleMap.mapToString", () ->
        {
            CastleMap map = new CastleMap();
            String sExpected = "Tower       Chapel      Armory      \n"
                + "Library     Great Hall  Treasury    \n"
                + "Kitchen     [X]         Cellar      \n";
            eq("map with player in Bedchamber", sExpected, map.mapToString());
        });
        test("CastleMap loot placement (uses genRandomUnique)", () ->
        {
            MasterUtils.genRandomUnique(1, 0, 9);   // TODO until you write it
            CastleMap map = new CastleMap();
            int nCount = 0;
            for (String[] saRow : map.getItems())
            {
                for (String s : saRow)
                {
                    if (!s.isEmpty())
                    {
                        nCount++;
                    }
                }
            }
            eq("every loot item in its own room", CastleMap.LOOT.length, nCount);
            yes("whereIs finds the Torch", map.whereIs("Torch") != null);
        });
        test("Stats.rank (parallel arrays)", () ->
        {
            Player p = new Player();
            Stats stats = new Stats(p);
            stats.rank();
            int[] na = stats.getValues();
            String[] sa = stats.getNames();
            for (int i = 0; i < na.length - 1; i++)
            {
                yes("values not highest-first at " + i + ": " + str(na), na[i] >= na[i + 1]);
            }
            eq("top stat name", "Health", sa[0]);
            eq("second stat name", "Mind", sa[1]);
            for (int i = 0; i < sa.length; i++)
            {
                if (sa[i].equals("Dexterity"))
                {
                    eq("Dexterity's value moved with its name", 3, na[i]);
                }
                if (sa[i].equals("Strength") || sa[i].equals("Agility"))
                {
                    eq(sa[i] + "'s value moved with its name", 1, na[i]);
                }
            }
        });
        test("ScoreBoard.addScore", () ->
        {
            ScoreBoard sb = new ScoreBoard();
            sb.addScore(12);
            sb.addScore(7);
            eq("scores kept (did you save append's result?)", "{12, 7}", str(sb.getScores()));
        });
        test("ScoreBoard.top5", () ->
        {
            ScoreBoard sb = new ScoreBoard();
            eq("empty", "No escapes yet.\n", sb.top5());
            int[] naAdd = {30, 9, 14, 22, 9, 40, 11};
            for (int n : naAdd)
            {
                sb.addScore(n);
            }
            eq("top 5 of 7", "1. 9 turns\n2. 9 turns\n3. 11 turns\n4. 14 turns\n5. 22 turns\n", sb.top5());
            ScoreBoard sb2 = new ScoreBoard();
            sb2.addScore(5);
            eq("only 1 score", "1. 5 turns\n", sb2.top5());
        });
        test("Player.makeCheckpoint (deep copy)", () ->
        {
            Player p = new Player();
            p.inventory.add("Torch");
            p.health = 80;
            Player save = p.makeCheckpoint();
            yes("must be a NEW Player", save != p);
            eq("health copied", 80, save.health);
            eq("inventory copied", "[Torch]", save.inventory);
            yes("inventory must be a NEW ArrayList (this is the shallow-copy trap)", save.inventory != p.inventory);
            p.inventory.add("Gem");
            p.health = 10;
            eq("save must not change when the player does", "[Torch]", save.inventory);
            eq("save health unchanged", 80, save.health);
        });
        test("Locks (uses recDigitSum and isPalindrome)", () ->
        {
            eq("489 opens", true, Locks.chestOpens(489));
            eq("123 does not", false, Locks.chestOpens(123));
            eq("Level accepted", true, Locks.doorAccepts("Level"));
            eq("aa too short", false, Locks.doorAccepts("aa"));
        });

        System.out.printf("%n===== %d PASS, %d FAIL, %d TODO =====%n", nPass, nFail, nTodo);
    }
}
