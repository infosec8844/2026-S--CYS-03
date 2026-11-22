/** A food pellet. It never moves; Pacman collects it for points. */
public class Food {
    public static final char SYMBOL = '.';
    private static final int POINTS = 10;

    private int row;
    private int col;

    public Food(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public int getPoints() { return POINTS; }
}