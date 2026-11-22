/**
 * Enemy. It remembers (1) its previous position and (2) the tile that was under it,
 * so it never eats food: when it leaves a cell, it puts back exactly what was there.
 */
public class Ghost {
    public static final char SYMBOL = 'G';

    private int row;
    private int col;
    private int prevRow;                              // previous position (where I came from)
    private int prevCol;
    private char underTile = GameBoard.EMPTY;         // what was in the cell I'm standing on ('.' or ' ')

    public Ghost(int row, int col) {
        this.row = row;
        this.col = col;
        this.prevRow = row;
        this.prevCol = col;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }

    /** Distance formula: sqrt((r1-r2)^2 + (c1-c2)^2) */
    private double distance(int r1, int c1, int r2, int c2) {
        int dr = r1 - r2;
        int dc = c1 - c2;
        return Math.sqrt(dr * dr + dc * dc);
    }

    /** Move one step toward Pacman using the distance formula. */
    public void chase(Pacman target, GameBoard board) {
        int[] dRows = {-1, 1, 0, 0};   // up, down, left, right
        int[] dCols = {0, 0, -1, 1};

        int bestRow = -1;
        int bestCol = -1;
        double bestDistance = Double.MAX_VALUE;
        int backRow = -1;              // used only if there is no other choice
        int backCol = -1;

        for (int i = 0; i < 4; i++) {
            int nextRow = row + dRows[i];
            int nextCol = col + dCols[i];

            if (!board.isInside(nextRow, nextCol)) continue;            // never leave the board
            char tile = board.getTile(nextRow, nextCol);
            if (tile == GameBoard.WALL || tile == SYMBOL) continue;     // no walls, no other ghosts

            if (nextRow == prevRow && nextCol == prevCol) {             // avoid jittering back and forth
                backRow = nextRow;
                backCol = nextCol;
                continue;
            }

            double dist = distance(nextRow, nextCol, target.getRow(), target.getCol());
            if (dist < bestDistance) {
                bestDistance = dist;
                bestRow = nextRow;
                bestCol = nextCol;
            }
        }

        if (bestRow == -1) {           // dead end: allowed to reverse
            bestRow = backRow;
            bestCol = backCol;
        }
        if (bestRow == -1) return;     // completely blocked: stay

        moveTo(bestRow, bestCol, board);
    }

    private void moveTo(int newRow, int newCol, GameBoard board) {
        board.setTile(row, col, underTile);                 // 1) restore what I was standing on
        char tile = board.getTile(newRow, newCol);
        underTile = (tile == Pacman.SYMBOL) ? GameBoard.EMPTY : tile;  // 2) remember what is under my new cell
        prevRow = row;                                      // 3) remember where I came from
        prevCol = col;
        row = newRow;
        col = newCol;
        board.setTile(row, col, SYMBOL);                    // 4) draw myself
    }
}