# Final practice inside Escape the Castle

This branch turns TextGame into COSC180 final practice. The game runs from the start, and every feature you haven't written yet prints `[TODO] ... is not written yet` instead of crashing. Write a method, run the game or `GameTester`, and watch the feature come alive.

- `final-practice`: the methods are blanked (this is the one to work in).
- `final-practice-solutions`: the same code with every method written. Only look after you've tried it yourself.

## How the code is organized

**Rule: `Main` only runs the menu.** Each menu option calls one method in another class, and that method is where the work happens.

| File | Job | Final topic | Methods to write |
|---|---|---|---|
| `Main.java` | Menu and game loop, nothing else | | none |
| `MasterUtils.java` | Your sorts, searches and recursion, the same ones as FinalPrep | everything | 14, listed below |
| `CastleMap.java` | `String[][]` rooms, where you are, loot | 2D arrays | `move`, `mapToString` |
| `Stats.java` | `String[] saNames` + `int[] naValues`, kept matched up | parallel arrays, selection sort | `rank` |
| `ScoreBoard.java` | `int[]` of escape turn counts | append, merge sort | `addScore`, `top5` |
| `Player.java` | Stats + inventory `ArrayList` | deep vs shallow copy | `makeCheckpoint` |
| `Locks.java` | Treasury chest and Chapel magic door | recursion (via MasterUtils) | none, it calls `recDigitSum` and `isPalindrome` |
| `GameTester.java` | Run `main` for PASS / FAIL / TODO on every method | | none |

The castle map (`arr[row][col]`, North = row - 1, East = col + 1):

```
          col 0     col 1        col 2
row 0     Tower     Chapel       Armory
row 1     Library   Great Hall   Treasury
row 2     Kitchen   Bedchamber   Cellar      <- you start at (2, 1)
```

## Order to work in (easiest first)

1. **Map** (`CastleMap.move`, `mapToString`): unlocks walking and "Show the map".
2. **Loot** (`MasterUtils.genRandomUnique`, `linSearch(String[][])`): items get scattered at random, and "Find an item on the map" works.
3. **Inventory sorting** (`insertionSort(ArrayList)`, `sortByLenOrdered(ArrayList)`): the two sort options.
4. **Use an item** (`recBinSearch(ArrayList)`, both versions): drinking the Healing Potion. This is old-final Q1 on an ArrayList.
5. **Stats** (`maxIndex`, `Stats.rank`): "Rank my stats". Make sure the names move with the numbers.
6. **High scores** (`append`, `subArray`, `merge`, `mergeSort`, `ScoreBoard.addScore`, `top5`): shown after each escape.
7. **Locks** (`recDigitSum`, `isPalindrome`): the chest code (digits add to 21) and the palindrome door.
8. **Drop all of an item** (`removeAll`): the chest gives you two Rusty Nails side by side, which is exactly the remove-while-looping trap.
9. **Checkpoint** (`Player.makeCheckpoint`): save, pick something up, load. If the new item is still there, you made a shallow copy.

## Other changes from master

- Spirit Resist now shows 5.0% (was `* 10`, now `* 100`).
- Using the key to escape removes it from the inventory.
- After you escape, your turn count goes on the score board and you can play again.
