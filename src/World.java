public class World {

    public static final int ROWS = 90;
    public static final int COLS = 160;
    public static final int CELL_SIZE = 10;

    public static final int AIR = 0;
    public static final int SAND = 1;
    public static final int STONE = 2;

    public int[][] grid = new int[ROWS][COLS];

    public World() {

        // Create a stone floor
        for (int col = 0; col < COLS; col++) {
            grid[ROWS - 1][col] = STONE;
        }

    }

}