# Escape the Castle

A small text adventure written in Java. You wake up locked in a castle bedchamber and have to find a way out. Explore the rooms, collect loot, solve a couple of puzzles, and escape in as few turns as you can.

> 🚧 **Work in progress.** This README is a placeholder and will grow along with the game.

## How to play

1. Open the inner `TextGame` folder as a project in IntelliJ IDEA (JDK 24 or newer).
2. Run `Main.java`.
3. Pick an option by typing its number and pressing Enter.

Your goal: get out through the locked door in the Bedchamber. Fewer turns means a better score on the high-score table.

### The castle

```
Tower       Chapel      Armory
Library     Great Hall  Treasury
Kitchen     Bedchamber  Cellar      <- you start here
```

Walk North, South, East or West between rooms, and use **Show the map** to see where you are.

### Things you can do

- **Explore:** walk around, search rooms for loot, or ask where an item is hiding
- **Inventory:** check it, sort it (A to Z or by length), use an item, or drop junk
- **Stats:** check your status or rank your stats from best to worst
- **Puzzles:** a locked chest in the Treasury and a talking door in the Chapel (no spoilers here 😉)
- **Checkpoints:** save and load your progress during a run

## Project layout

All source code is in `TextGame/src/`.

| File | What it does |
|---|---|
| `Main.java` | Menu and game loop only. Every option calls a method in another class |
| `CastleMap.java` | The castle as a 2D array of rooms, player position, and loot placement |
| `Player.java` | Player stats, inventory, and checkpoint copies |
| `Stats.java` | Stat names and values kept in parallel arrays, plus ranking |
| `ScoreBoard.java` | High scores (turns per escape) |
| `Locks.java` | Puzzle logic for the chest and the magic door |
| `MasterUtils.java` | Shared sorting, searching and recursion helpers |
| `Item.java` | Item record (name and description) |
| `GameTester.java` | Run `main` to check every helper method (PASS / FAIL / TODO) |

## Ideas for later

- Give every item an effect (a torch to light the Cellar, a dagger that boosts strength, a scroll with a clue)
- Save checkpoints to a file so they survive quitting
- More rooms, enemies and puzzles

## Contributing

Classmates are welcome! Please fork the repo or work on your own branch, then open a pull request. Don't push straight to `master`.
