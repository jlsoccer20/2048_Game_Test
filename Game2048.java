import java.util.*;

public class Game2048{

    // Board size
    static final int SIZE = 4;

    // Game board (0 means empty tile)
    static int[][] grid = new int[SIZE][SIZE];

    // Use Scanner to read player input
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
    
        // 2 starting tiles
        spawnTile();
        spawnTile();

        // Main game loop
        while(true) {  

            // Display the board
            printGrid();

            // prompt user for a move
            System.out.print("Move (W/A/S/D): ");
            char move = sc.next().toUpperCase().charAt(0);

            if (!canMove(move)){
                System.out.println("Move not possible. Try a different direction.");
                continue;
            }

            // decide which move to make
            switch(move) {
                case 'W': moveUp(); break;
                case 'S': moveDown(); break;
                case 'A': moveLeft(); break;
                case 'D': moveRight(); break;
            }

            // Adds a new tile (value of 2) after each move
            spawnTile();    
        }
    }

    // adds a new tile (value of 2) in a random empty spot
    static void spawnTile(){

        // store all empty positions
        List<int[]> empty = new ArrayList<>();

        // Find empty cells
        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE; c++)
                if (grid[r][c] == 0)
                    empty.add(new int[]{r, c});
        
        // if space is not empty, do nothing
        if (empty.size() == 0) return;

        // random empty spot
        int[] spot = empty.get(new Random().nextInt(empty.size()));

        // place value of 2 in that spot
        grid[spot[0]][spot[1]] = 2;
    }

    // move all tiles left and merge equal numbers
    static void moveLeft() {
        
        // slide everything left
        for (int r = 0; r < SIZE; r++)
            for (int c = 1; c < SIZE; c++)
                while (c > 0 && grid[r][c] != 0 && grid[r][c - 1] == 0) {
                    grid[r][c - 1] = grid[r][c];
                    grid[r][c] = 0;
                    c--;
                }

        // merge equal tiles
        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE - 1; c++)
                if (grid[r][c] != 0 && grid[r][c] == grid[r][c + 1]) {
                    grid[r][c] *= 2;
                    grid[r][c + 1] = 0;
                }

        // slide again after merging
        for (int r = 0; r < SIZE; r++)
            for (int c = 1; c < SIZE; c++)
                while (c > 0 && grid[r][c] != 0 && grid[r][c - 1] == 0) {
                    grid[r][c - 1] = grid[r][c];
                    grid[r][c] = 0;
                    c--;
                }

    }

    // Move right by rotating board and reusing moveLeft()
    static void moveRight() {
        rotate();
        rotate();
        moveLeft();
        rotate();
        rotate();
    }

    // move up by rotating board
    static void moveUp(){
        rotate();
        rotate();
        rotate();
        moveLeft();
        rotate();
    }

    // move down by rotating board
    static void moveDown(){
        rotate();
        moveLeft();
        rotate();
        rotate();
        rotate();
    }

    // rotate grid 90 degrees clockwise
    static void rotate(){
        int[][] newGrid = new int[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE; c++)
                newGrid[c][SIZE - 1 - r] = grid[r][c];
        // replace old grid with rotated grid
        grid = newGrid;
    }

    // print board to console
    static void printGrid(){
        System.out.println();

        for (int[] row : grid){
            for (int val : row)
                System.out.printf("%4d", val);
            System.out.println();
        }
        
        System.out.println();
    }

    // prevents user from moving in a direction when there are no empty tiles available in that direction
    static boolean canMove(char dir) {
        int[][] copy = new int[SIZE][SIZE];
        for (int r = 0; r < SIZE; r++)
            copy[r] = grid[r].clone();

        switch(dir) {
            case 'W': moveUp(); break;
            case 'S': moveDown(); break;
            case 'A': moveLeft(); break;
            case 'D': moveRight(); break;
            default: return false;
        }

        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE; c++)
                if (copy[r][c] != grid[r][c]) {
                    grid = copy;
                    return true;
                }

        grid = copy;
        return false;
    }

}
