import java.util.Scanner;
import java.util.Random;

public class DungeonQuest {

    // Player statistics
    static int playerHP = 100;
    static int potions = 0;
    static int steps = 0;
    static boolean hasKey = false;

    // Random number generator
    static Random random = new Random();

    // Monster statistics using parallel arrays
    static int[] monsterRows = {1, 3, 5, 7};
    static int[] monsterCols = {4, 5, 8, 1};
    static int[] monsterHP = {40, 50, 60, 45};

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create the dungeon map (10 x 10)
        String[] rows = {
                "##########",
                "#...M...E#",
                "#.##.##..#",
                "#P...M...#",
                "###.##.#.#",
                "#...K...M#",
                "#.##.##..#",
                "#M...P...#",
                "#...##...#",
                "##########"
        };

        // Convert String rows into a 2D character array
        char[][] map = new char[10][10];

        for (int i = 0; i < 10; i++) {
            map[i] = rows[i].toCharArray();
        }

        // Starting player position
        int playerRow = 1;
        int playerCol = 1;

        boolean gameRunning = true;
        boolean gameWon = false;

        System.out.println("================================");
        System.out.println("       WELCOME TO DUNGEON QUEST");
        System.out.println("================================");

        System.out.println("Find the key, defeat monsters,");
        System.out.println("collect potions and escape!");

        // Main game loop
        while (gameRunning) {

            // Display map and player status
            printMap(map, playerRow, playerCol);
            printStatus();

            System.out.println("\nControls:");
            System.out.println("W = Up");
            System.out.println("A = Left");
            System.out.println("S = Down");
            System.out.println("D = Right");
            System.out.println("H = Drink Potion");

            System.out.print("Your move: ");

            String command = readLine(input).toUpperCase();

            // Drink potion
            if (command.equals("H")) {

                if (potions > 0) {

                    if (playerHP == 100) {
                        System.out.println("Your HP is already full!");
                    } else {
                        potions--;

                        playerHP += 30;

                        if (playerHP > 100) {
                            playerHP = 100;
                        }

                        System.out.println("You drank a potion!");
                        System.out.println("HP restored.");
                    }

                } else {
                    System.out.println("You have no potions!");
                }

                continue;
            }

            // Calculate new player position
            int newRow = playerRow;
            int newCol = playerCol;

            switch (command) {

                case "W":
                    newRow--;
                    break;

                case "S":
                    newRow++;
                    break;

                case "A":
                    newCol--;
                    break;

                case "D":
                    newCol++;
                    break;

                default:
                    System.out.println("Invalid command!");
                    continue;
            }

            // Check whether the player hits a wall
            if (map[newRow][newCol] == '#') {

                System.out.println("You cannot walk through walls!");
                continue;
            }

            // Check whether the player reaches the exit
            if (map[newRow][newCol] == 'E') {

                if (hasKey) {

                    playerRow = newRow;
                    playerCol = newCol;
                    steps++;

                    gameWon = true;
                    gameRunning = false;

                    break;

                } else {

                    System.out.println("The exit is locked!");
                    System.out.println("Find the key first.");

                    continue;
                }
            }

            // Check whether the player encounters a monster
            if (map[newRow][newCol] == 'M') {

                int monsterIndex = findMonster(newRow, newCol);

                System.out.println("\nA monster appeared!");
                System.out.println("Monster HP: " +
                        monsterHP[monsterIndex]);

                System.out.print("Fight or Run? (F/R): ");

                String choice = readLine(input).toUpperCase();

                if (choice.equals("R")) {

                    // Player stays on the previous tile; no steps counted
                    System.out.println("You ran away! The monster stays put.");

                    continue;

                } else if (choice.equals("F")) {

                    playerRow = newRow;
                    playerCol = newCol;
                    steps++;

                    boolean defeated = fightMonster(monsterIndex, input);

                    if (!defeated) {

                        gameRunning = false;
                        break;
                    }

                    // Remove defeated monster from the map
                    map[newRow][newCol] = '.';

                    System.out.println("Monster defeated!");

                } else {

                    System.out.println("Invalid choice!");
                    continue;
                }

            } else {

                // Normal movement
                playerRow = newRow;
                playerCol = newCol;
                steps++;
            }

            // Collect potion
            if (map[playerRow][playerCol] == 'P') {

                potions++;

                map[playerRow][playerCol] = '.';

                System.out.println("You collected a potion!");
            }

            // Collect key
            if (map[playerRow][playerCol] == 'K') {

                hasKey = true;

                map[playerRow][playerCol] = '.';

                System.out.println("You found the KEY!");
                System.out.println("The exit is now unlocked!");
            }

            // Check player health
            if (playerHP <= 0) {

                gameRunning = false;
            }
        }

        // Final game result
        printMap(map, playerRow, playerCol);
        printStatus();

        if (gameWon) {

            System.out.println("\n================================");
            System.out.println("       CONGRATULATIONS!");
            System.out.println("       YOU ESCAPED THE DUNGEON!");
            System.out.println("================================");

            System.out.println("Total steps taken: " + steps);

        } else {

            System.out.println("\nGAME OVER!");

            if (playerHP <= 0) {
                System.out.println("You were defeated by a monster.");
            }

            System.out.println("Thanks for playing Dungeon Quest!");
        }

        input.close();
    }

    // Read a line of input, exiting cleanly if input has closed (Ctrl+D / Ctrl+Z)
    public static String readLine(Scanner input) {

        if (!input.hasNextLine()) {
            System.out.println("\nInput closed. Exiting.");
            System.exit(0);
        }

        return input.nextLine();
    }

    // Display the dungeon map
    public static void printMap(char[][] map, int playerRow, int playerCol) {

        System.out.println("\n========== DUNGEON MAP ==========");

        for (int i = 0; i < map.length; i++) {

            for (int j = 0; j < map[i].length; j++) {

                if (i == playerRow && j == playerCol) {

                    System.out.print("@");

                } else {

                    System.out.print(map[i][j]);
                }
            }

            System.out.println();
        }

        System.out.println("================================");
    }

    // Display player status
    public static void printStatus() {

        System.out.println("\n========== PLAYER STATUS ==========");

        System.out.println("HP: " + Math.max(playerHP, 0));
        System.out.println("Potions: " + potions);
        System.out.println("Key: " + (hasKey ? "Yes" : "No"));
        System.out.println("Steps: " + steps);

        System.out.println("===================================");
    }

    // Find the monster using its coordinates
    public static int findMonster(int row, int col) {

        for (int i = 0; i < monsterRows.length; i++) {

            if (monsterRows[i] == row &&
                    monsterCols[i] == col) {

                return i;
            }
        }

        return -1;
    }

    // Monster combat system
    public static boolean fightMonster(int monsterIndex, Scanner input) {

        System.out.println("\n========== BATTLE START ==========");

        while (playerHP > 0 && monsterHP[monsterIndex] > 0) {

            // Player attacks monster
            int playerDamage = random.nextInt(16) + 10;

            monsterHP[monsterIndex] -= playerDamage;

            System.out.println("\nYou attacked the monster!");
            System.out.println("Damage: " + playerDamage);

            if (monsterHP[monsterIndex] <= 0) {
                break;
            }

            // Monster attacks player
            int monsterDamage = random.nextInt(11) + 5;

            playerHP -= monsterDamage;

            System.out.println("Monster attacked you!");
            System.out.println("Damage: " + monsterDamage);

            System.out.println("\nYour HP: " + Math.max(playerHP, 0));
            System.out.println("Monster HP: " +
                    monsterHP[monsterIndex]);
        }

        if (playerHP <= 0) {

            System.out.println("\nYou lost the battle!");

            return false;

        } else {

            System.out.println("\nYou defeated the monster!");

            return true;
        }
    }
}
