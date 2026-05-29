public class SliderStriker extends GamePiece {
    public SliderStriker(int r, int c, int team) {
        super(r, c, "S", team);
    }

    @Override
    public void move(GamePiece[][] grid) {
        int dir = (int)(Math.random() * 4);
        int nextR = getR() + (dir == 0 ? -1 : dir == 1 ? 1 : 0);
        int nextC = getC() + (dir == 2 ? -1 : dir == 3 ? 1 : 0);

        if (isValid(nextR, nextC, grid)) {
            GamePiece occupant = grid[nextR][nextC];

            if (occupant != null && occupant.getTeam() != this.getTeam()) {
                // This allows striking Team 2 AND Team -1
                System.out.println("STRIKE :( : [" + this.getSymbol() + "] removed [" + occupant.getSymbol() + "]");
                grid[getR()][getC()] = null;
                setLocation(nextR, nextC);
                grid[nextR][nextC] = this;
            } else if (occupant == null) {
                // Just move if empty
                grid[getR()][getC()] = null;
                setLocation(nextR, nextC);
                grid[nextR][nextC] = this;
            }
        }
    }
}