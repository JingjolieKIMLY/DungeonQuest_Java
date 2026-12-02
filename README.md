# DungeonQuest_Java
DUNGEON QUEST - ITM 201 Java Programming I
Group: Ket Rathnak Ponha, Then Vongviriya, JingJolie Kimly

HOW TO RUN

Requirements: a Java Development Kit (JDK) installed. Check with: javac -version

Option 1 - Mac/Linux:
  chmod +x run.sh
  ./run.sh

Option 2 - Windows:
  Double-click run.bat, or run it from the command prompt.

Option 3 - Manual (any OS), from this folder:
  javac *.java
  java DungeonQuest

The scripts compile and then run the game. If compilation fails, the error is printed and the game does not start.

HOW TO PLAY

Goal: find the key (K), unlock the exit (E), and escape alive.

The map symbols:
  @  you
  #  wall
  .  open floor
  M  monster
  P  potion
  K  key
  E  exit

Controls, typed at "Your move:" then press Enter:
  W  up
  A  left
  S  down
  D  right
  H  drink a potion (only if you have one and HP is below 100)

Walking onto a potion or the key collects it automatically.

Walking onto a monster asks "Fight or Run? (F/R):"
  F  fight. Costs one step. The battle runs automatically until one side is defeated.
  R  run. You stay on your previous tile, the monster stays where it is, and no step is counted.

Player damage per round is 10-25. Monster damage per round is 5-15.
Potions restore 30 HP, up to a maximum of 100.
The exit stays locked until you have the key.
If your HP reaches 0 the game ends in defeat.
Reaching the exit with the key ends the game in victory and shows your total steps.

Commands are not case-sensitive (w, W, and h all work).

KNOWN NOTES

- Monster battles are random, so the same actions can end differently.
- The map is fixed. Monsters, potions, and the key are in the same positions every game.
- Pressing Ctrl+D (Mac/Linux) or Ctrl+Z then Enter (Windows) at any prompt exits the game cleanly.

FILES

  DungeonQuest.java   main program (all game logic)
  run.sh              compile and run script for Mac/Linux
  run.bat             compile and run script for Windows
  README.txt          this file
