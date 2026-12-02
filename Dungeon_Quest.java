import java.util.Scanner;
public class Dungeon_Quest {
    public static void main(String[] args) {
    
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
            "#.k.M.M..#".toCharArray(),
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
        System.out.println("@ Player | # Wall | M Monster | B Boss");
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
    
}
