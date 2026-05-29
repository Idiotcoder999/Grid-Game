public abstract class GamePiece {
    private int r, c, teamID;
    private String symbol;
    private boolean hasMoved;

    public GamePiece(int r, int c, String symbol, int teamID) {
        this.r = r;
        this.c = c;
        this.symbol = symbol;
        this.teamID = teamID;
        this.hasMoved = false;
    }

    public int getR() {
        return r;
    }

    public int getC() {
        return c;
    }

    public int getTeam() {
        return teamID;
    }

    public String getSymbol() {
        return symbol;
    }

    public boolean hasMoved() {
        return hasMoved;
    }

    public void setHasMoved(boolean state) {
        this.hasMoved = state;
    }

    public void setLocation(int newR, int newC) {
        this.r = newR;
        this.c = newC;
    }

    public abstract void move(GamePiece[][] grid);

    protected boolean isValid(int r, int c, GamePiece[][] grid) {
        return r >= 0 && r < grid.length && c >= 0 && c < grid[0].length;
    }
}