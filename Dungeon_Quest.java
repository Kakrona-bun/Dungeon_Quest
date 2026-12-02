import java.util.Scanner;
public class Dungeon_Quest {
    public static void main(String[] args) {
        System.out.println("Find the key and escape the dungeon!");
        while (!finished) {
            showMap();
            System.out.print("Enter the input: ");
            if (!input.hasNextLine()) {
                System.out.println("Input ended. Game closed.");
                break;
            }
            String text = input.nextLine().trim();
            if (text.length() != 1) {
                System.out.println("Please enter one character.");
                continue;
            }
            char movement = Character.toUpperCase(text.charAt(0));
            if (movement == 'Q') {
                System.out.println("Game closed.");
                finished = true;
            } else if (movement == 'H') {
                usePotion();
            } else {
                movePlayer(movement);
            }
        }
    }
    //Bun Kakrona:Map, movement and items.
    static char[][] map = {
            "##########".toCharArray(),
            "#@...M...#".toCharArray(),
            "#..##....#".toCharArray(),
            "#..P..#..#".toCharArray(),
            "#.....#..#".toCharArray(),
            "#..#..M..#".toCharArray(),
            "#..#.....#".toCharArray(),
            "#.#KB.P..#".toCharArray(),
            "#..#....E#".toCharArray(),
            "##########".toCharArray()
    };
    static char[][] map2 = {
            "##########".toCharArray(),
            "#@...M..S#".toCharArray(),
            "#######..#".toCharArray(),
            "#..P...M.#".toCharArray(),
            "#..M..#..#".toCharArray(),
            "#.K.M.M..#".toCharArray(),
            "#..M.....#".toCharArray(),
            "##....P..#".toCharArray(),
            "#EB..#...#".toCharArray(),
            "##########".toCharArray()
    };
    static int row = 1;
    static int col = 1;
    static int mapNumber = 1;
    static int hp = 100;
    static int potions = 0;
    static int keys = 0;
    static int sword=0;
    static boolean finished = false;
    static boolean bossDefeated = false;
    static Scanner input = new Scanner(System.in);
    // Loads map 2
    public static void loadSecondMap() {
        map = map2;
        row = 1;
        col = 1;
        mapNumber = 2;
        keys = 0;
        bossDefeated = false;
        System.out.println("You entered map 2!");
    }
    // the map, player status and controls.
    public static void showMap() {
        System.out.println("===== DUNGEON QUEST ===== MAP: "+mapNumber);
        for (int r = 0; r < map.length; r++) {
            for (int c = 0; c < map[r].length; c++) {
                System.out.print(map[r][c] + " ");
            }
            System.out.println();
        }
        System.out.println("HP: " + hp + "/100 | Potions: " + potions + " | Keys: " + keys+" | Sword: " + sword);
        System.out.println("@ Player | # Wall | M Monster | B Boss | S Sword");
        System.out.println("P Potion | K Key | E Exit");
        System.out.println("W/A/S/D: Move | H: Use potion | Q: Quit");
    }
    // Reads a complete line for combat and handles the end of input.
    public static String readCommand() {
        return input.nextLine().toUpperCase();
    }
    //how to move to next position.
    public static void movePlayer(char movement) {
        int nextRow = row;
        int nextCol = col;

        if (movement == 'W') {
            nextRow--;
        } else if (movement == 'S') {
            nextRow++;
        } else if (movement == 'A') {
            nextCol--;
        } else if (movement == 'D') {
            nextCol++;
        } else {
            System.out.println("---------------------------");
            System.out.println("Enter W, A, S, D, H, or Q.");
            System.out.println("---------------------------");
            return;
        }
        enterSquare(nextRow, nextCol);
    }

    // moves the player.
    public static void enterSquare(int nextRow, int nextCol) {
        if (nextRow < 0 || nextRow >= map.length || nextCol < 0 || nextCol >= map[nextRow].length || map[nextRow][nextCol] == '#') {
            System.out.println("A wall blocks your way.");
            return;
        }
        char tile = map[nextRow][nextCol];
        if (tile == 'E' && keys == 0) {
            System.out.println("---------------------------------------");
            System.out.println("The exit is locked. Find the key first.");
            System.out.println("---------------------------------------");
            return;
        }
        if (tile == 'E' && !bossDefeated){
            System.out.println("---------------------------");
            System.out.println("Defeat the professor first.");
            System.out.println("---------------------------");
            return;
        }
        if (tile == 'M' && !fightMonster()) {
            return;
        }
        if (tile == 'B' && !fightBoss()) {
            return;
        }
        if (finished) {
            return;
        }
        collectItem(tile);
        map[row][col] = '.';
        row = nextRow;
        col = nextCol;
        map[row][col] = '@';
        if (tile == 'E') {
            if (mapNumber == 1) {
                System.out.println("==================");
                System.out.println("You escaped map 1!");
                System.out.println("==================");
                loadSecondMap();
            } else {
                System.out.println("===========================");
                System.out.println("You escaped map 2! You win!");
                System.out.println("===========================");
                finished = true;
            }
        }
    }

    // adds a potion or key or sword
    public static void collectItem(char tile) {
        if (tile == 'P') {
            potions++;
            System.out.println("You found a potion.");
        } else if (tile == 'K') {
            keys++;
            System.out.println(
                    "You found the key to unlock the exit, Escape now!"
            );
        } else if (tile == 'S') {
            sword++;
            System.out.println("You found the sword! You will deal more damage.");
        }
    }
    // Pha Lina: Potions, monsters and boss combat.

    // Uses one potion to restore up to 30 HP.
    public static void usePotion() {
        if (potions == 0) {
            System.out.println("You have no potions.");
        } else if (hp == 100) {
            System.out.println("Your HP is already full.");
        } else {
            potions--;
            hp = Math.min(100, hp + 30);

            System.out.println("Potion used. HP: " + hp + "/100.");
        }
    }

    // Returns random damage between the minimum and maximum values.
    public static int randomDamage(int minimum, int maximum) {
        return minimum
                + (int) (Math.random() * (maximum - minimum + 1));
    }

    // Makes the monster attack and checks if the player is defeated.
    public static void monsterAttack() {
        int damage = randomDamage(5, 12);

        hp = Math.max(0, hp - damage);

        System.out.println(
                "Monster deals " + damage + " damage. Your HP: " + hp
        );

        if (hp == 0) {
            System.out.println("You were defeated. Game over.");
            finished = true;
        }
    }

    // Runs a monster fight and returns true if the monster is defeated.
    public static boolean fightMonster() {
        int monsterHP = 25;
        System.out.println(
                "A monster appears! Monster HP: " + monsterHP
        );

        while (monsterHP > 0 && !finished) {
            System.out.print("F: Fight | R: Run | H: Potion > ");

            String choice = readCommand();
            if (finished) {
                return false;
            }
            if (choice.equals("R")) {
                System.out.println("You ran back. The monster remains.");
                return false;
            } else if (choice.equals("H")) {
                usePotion();

            } else if (choice.equals("F")) {
                monsterHP = attackMonster(monsterHP);
                if (monsterHP > 0) {
                    monsterAttack();
                }
            } else {
                System.out.println("Enter F, R, or H.");
            }
        }
        if (finished) {
            return false;
        }
        System.out.println("Monster defeated!");
        return true;
    }

    // Damages the monster and returns its remaining HP.
    public static int attackMonster(int monsterHP) {
        int damage = randomDamage(8, 15);
        if (sword==1){
            damage= randomDamage(13,23);
        }
        monsterHP = Math.max(0, monsterHP - damage);
        System.out.println(
                "You deal " + damage + " damage. Monster HP: " + monsterHP
        );
        return monsterHP;
    }

    // Runs the boss fight and returns true if the boss is defeated.
    public static boolean fightBoss() {
        int bossHP = 50;
        System.out.println("============================================================");
        System.out.println("The FINAL boss, My Professor appears! Professor HP: " + bossHP);
        System.out.println("============================================================");

        while (bossHP > 0 && !finished) {
            System.out.print("F: Fight | R: Run | H: Potion > ");
            String choice = readCommand();
            if (finished) {
                return false;
            }
            if (choice.equals("R")) {
                System.out.println("You ran away. The boss remains.");
                return false;

            } else if (choice.equals("H")) {
                usePotion();
            } else if (choice.equals("F")) {
                bossHP = attackBoss(bossHP);

                if (bossHP > 0) {
                    bossAttack();
                }

            } else {
                System.out.println("Enter F, R, or H.");
            }
        }

        if (finished) {
            return false;
        }

        bossDefeated = true;
        System.out.println("You defeated the boss!");

        return true;
    }

    // Damages the boss and returns its remaining HP.
    public static int attackBoss(int bossHP) {
        int damage = randomDamage(8, 15);
        if (sword==1){
            damage= randomDamage(13,23);
        }
        bossHP = Math.max(0, bossHP - damage);
        System.out.println("You deal " + damage + " damage. Boss HP: " + bossHP);
        return bossHP;
    }

    // Makes the boss attack and checks if the player is defeated.
    public static void bossAttack() {
        int damage = randomDamage(8, 16);
        hp = Math.max(0, hp - damage);
        System.out.println("Boss deals " + damage + " damage. Your HP: " + hp);
        if (hp == 0) {
            System.out.println("You were defeated. Game over.");
            finished = true;
        }
    }
}
