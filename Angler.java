public class Angler extends GamePiece {

    public Angler(int r, int c){
        this(r, c, "A");
    }
    public Angler(int r, int c, String symbol) {
        super(r, c, symbol, -1); // -1 is the designated Neutral/Hazard team
    }

    @Override
    public void move(GamePiece[][] grid) {
        int dir = (int) (Math.random() * 4);
        move(grid, dir);
    }

    public void move(GamePiece[][] grid, int dir) {
        int nextR = getR(), nextC = getC();

        // Directional logic...
        if (dir == 0) {
            nextR--;
            nextC--;
        }      // NW
        else if (dir == 1) {
            nextR--;
            nextC++;
        } // NE
        else if (dir == 2) {
            nextR++;
            nextC--;
        } // SW
        else if (dir == 3) {
            nextR++;
            nextC++;
        } // SE

        // The "Neutral" (Hazard) rule: They still don't attack,
        // they just wander into null spaces.
        if (isValid(nextR, nextC, grid) && grid[nextR][nextC] == null) {
            grid[getR()][getC()] = null;
            setLocation(nextR, nextC);
            grid[nextR][nextC] = this;
        }
    }
}