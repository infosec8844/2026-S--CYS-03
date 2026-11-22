/** The player character. */
public class Pacman {
    public static final char SYMBOL = 'P';

    private int row;
    private int col;
    private int score = 0;

    public Pacman(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public int getScore() { return score; }

    /**
     * key is W (up), A (left), S (down) or D (right).
     * Returns false if blocked (wall / outside board / wrong key).
     * Eats food automatically if the new cell has some.
     */
    public boolean move(char key, GameBoard board) {
        int newRow = row;
        int newCol = col;

        if (key == 'U') newRow--;          // A = Above (upar)
        else if (key == 'D') newRow++;     // B = Bottom (neeche)
        else if (key == 'R') newCol++;     // L = Left
        else if (key == 'L') newCol--;     // R = Right
        else return false;

        if (!board.isInside(newRow, newCol) || board.getTile(newRow, newCol) == GameBoard.WALL) {
            return false;
        }

        Food eaten = board.collectFoodAt(newRow, newCol);
        if (eaten != null) {
            score += eaten.getPoints();
        }

        board.setTile(row, col, GameBoard.EMPTY);   // leave old cell empty
        row = newRow;
        col = newCol;
        board.setTile(row, col, SYMBOL);            // draw at new cell
        return true;
    }
}