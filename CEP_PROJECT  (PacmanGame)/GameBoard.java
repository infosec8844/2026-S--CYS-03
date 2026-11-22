import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * The maze. It OWNS the grid (composition) and HOLDS Food objects (aggregation).
 */
public class GameBoard {
    public static final char WALL = '#';
    public static final char EMPTY = ' ';

    private int rows;
    private int cols;
    private char[][] grid;                          // composition: created here, dies with the board
    private List<Food> foods = new ArrayList<>();   // aggregation: Food objects are created outside

    public GameBoard(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        grid = new char[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                grid[r][c] = EMPTY;
            }
        }
    }

    /** Boundary check - this keeps ghosts (and Pacman) inside the board. */
    public boolean isInside(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }

    public char getTile(int row, int col) { return grid[row][col]; }

    public void setTile(int row, int col, char symbol) { grid[row][col] = symbol; }

    public void addFood(Food f) {
        foods.add(f);
        grid[f.getRow()][f.getCol()] = Food.SYMBOL;
    }

    /** If a Food object is at (row, col), remove it from the board and return it; otherwise null. */
    public Food collectFoodAt(int row, int col) {
        Iterator<Food> it = foods.iterator();
        while (it.hasNext()) {
            Food f = it.next();
            if (f.getRow() == row && f.getCol() == col) {
                it.remove();
                return f;
            }
        }
        return null;
    }

    public int getFoodRemaining() { return foods.size(); }

    /** Draws the maze in the console. */
    public void display() {
        for (int r = 0; r < rows; r++) {
            StringBuilder line = new StringBuilder();
            for (int c = 0; c < cols; c++) {
                line.append(grid[r][c]).append(' ');
            }
            System.out.println(line);
        }
    }
}