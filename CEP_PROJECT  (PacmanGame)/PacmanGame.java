import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PacmanGame {

    // P = Pacman start, G = Ghost start = Food, # = Wall
    private static final String[] LAYOUT = {
            "###############",
            "#P............#",
            "#.###.....###.#",
            "#.............#",
            "#.....###.....#",
            "#.............#",
            "#.###.....###.#",
            "#............G#",
            "###############"
    };

    private GameBoard board;
    private Pacman pacman;
    private List<Ghost> ghosts = new ArrayList<>();
    private String state = "RUNNING";     // RUNNING, WON, GAME OVER or QUIT
    private String message = "Eat all the food and avoid the ghost!";

    public PacmanGame() {
        setup();
    }

    /** Reads LAYOUT and creates the GameBoard, Pacman, Ghost and Food objects. */
    private void setup() {
        board = new GameBoard(LAYOUT.length, LAYOUT[0].length());

        for (int r = 0; r < LAYOUT.length; r++) {
            for (int c = 0; c < LAYOUT[r].length(); c++) {
                char ch = LAYOUT[r].charAt(c);
                if (ch == '#') {
                    board.setTile(r, c, GameBoard.WALL);
                } else if (ch == '.') {
                    board.addFood(new Food(r, c));
                } else if (ch == 'P') {
                    pacman = new Pacman(r, c);
                    board.setTile(r, c, Pacman.SYMBOL);
                } else if (ch == 'G') {
                    Ghost g = new Ghost(r, c);
                    ghosts.add(g);
                    board.setTile(r, c, Ghost.SYMBOL);
                }
            }
        }
    }

    /** The game loop: show -> read input -> update -> repeat. */
    public void run() {
        Scanner scanner = new Scanner(System.in);
        render();

        while (state.equals("RUNNING")) {
            System.out.print("Move (U=Up, D=Down, R=Right, L=Left, Q=Quit): ");
            if (!scanner.hasNextLine()) break;
            String input = scanner.nextLine().trim().toUpperCase();

            if (input.equals("Q")) {
                state = "QUIT";
                message = "You quit the game.";
            } else if (input.equals("U") || input.equals("D") || input.equals("R") || input.equals("L")) {
                playTurn(input.charAt(0));
            } else {
                message = "Invalid key! Use U, D, R, L or Q.";
            }
            render();
        }
        System.out.println("Final score: " + pacman.getScore());
        scanner.close();
    }

    private void playTurn(char key) {
        if (!pacman.move(key, board)) {
            message = "Blocked by a wall!";
            return;                                   // blocked move does not give the ghosts a turn
        }
        message = "";

        if (ghostCaughtPacman()) {
            state = "GAME OVER";
            message = "A ghost caught you!";
            return;
        }
        if (board.getFoodRemaining() == 0) {
            state = "WON";
            message = "You ate all the food!";
            return;
        }

        for (Ghost g : ghosts) {
            g.chase(pacman, board);
            if (ghostCaughtPacman()) {
                state = "GAME OVER";
                message = "A ghost caught you!";
                return;
            }
        }
    }

    private boolean ghostCaughtPacman() {
        for (Ghost g : ghosts) {
            if (g.getRow() == pacman.getRow() && g.getCol() == pacman.getCol()) {
                return true;
            }
        }
        return false;
    }

    private void render() {
        clearScreen();
        System.out.println("=== PACMAN (CLI) ===");
        board.display();
        System.out.println("Score: " + pacman.getScore()
                + " | Food left: " + board.getFoodRemaining()
                + " | State: " + state);
        if (!message.isEmpty()) System.out.println(message);
    }

    private void clearScreen() {
        if (System.console() != null) {            // real terminal: ANSI clear works
            System.out.print("\033[H\033[2J");
            System.out.flush();
        } else {                                   // IntelliJ Run window ignores ANSI: print blank lines
            for (int i = 0; i < 30; i++) System.out.println();
        }
    }

    public static void main(String[] args) {
        new PacmanGame().run();
    }
}