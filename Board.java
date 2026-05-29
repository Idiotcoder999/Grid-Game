public class Board {
    private GamePiece[][] grid;

    public Board(int size) {
        grid = new GamePiece[size][size];
    }

    // Helpful utility for spawns AND for Piece movement logic
    public boolean isEmpty(int r, int c) {
        return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length && grid[r][c] == null;
    }

    /**
     * Logic to find a random empty spot and place the piece there.
     */
    public void spawnPiece(GamePiece p) {
        // If the coordinates passed in are already taken...
        while (!isEmpty(p.getR(), p.getC())) {
            // ...re-randomize the piece's location
            int newR = (int)(Math.random() * grid.length);
            int newC = (int)(Math.random() * grid[0].length);
            p.setLocation(newR, newC);
        }

        // Once we have a unique spot, put it in the array
        grid[p.getR()][p.getC()] = p;
    }

    public void step() {
        // 1. Reset 'hasMoved' status so pieces don't move twice in one turn
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                if (grid[r][c] != null) {
                    grid[r][c].setHasMoved(false);
                }
            }
        }

        // 2. Execute movement
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                GamePiece p = grid[r][c];
                if (p != null && !p.hasMoved()) {
                    p.setHasMoved(true);
                    p.move(grid); // Polymorphism in action
                }
            }
        }
    }

    public void display() {
        System.out.println("====================================");
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[r].length; c++) {
                GamePiece p = grid[r][c];

                if (p == null) {
                    // Space before the period to match the [ of the hazards
                    System.out.print(" . ");
                } else if (p.getTeam() == -1) {
                    // Already 3 characters: [A]
                    System.out.print("[" + p.getSymbol() + "]");
                } else if (p.getTeam() == 1) {
                    // Space before and after the symbol:  S
                    System.out.print(" " + p.getSymbol().toUpperCase() + " ");
                } else if (p.getTeam() == 2) {
                    // Space before and after the symbol:  s
                    System.out.print(" " + p.getSymbol().toLowerCase() + " ");
                } else if (p.getTeam() == 3) {
                    // Space before and after the symbol:  s
                    System.out.print(" " + p.getSymbol().toLowerCase() + " ");
                } else if (p.getTeam() == 4) {
                    // Space before and after the symbol:  s
                    System.out.print(" " + p.getSymbol() + " ");
                } 
            }
            System.out.println();
        }
        System.out.println("====================================");
    }
}