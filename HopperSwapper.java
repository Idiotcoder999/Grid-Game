public class HopperSwapper extends GamePiece {
    public HopperSwapper(int r, int c, int team) {
        super(r, c, "H", team);
    }

    @Override
    public void move(GamePiece[][] grid) {
        int targetR = (int)(Math.random() * grid.length);
        int targetC = (int)(Math.random() * grid[0].length);
        GamePiece victim = grid[targetR][targetC];

        // Only swap if the target is an ENEMY (Team 1 vs 2)
        // OR if the target is a HAZARD (Negative Team ID)
        if (victim != null && victim.getTeam() != this.getTeam()) {
            int oldR = getR(), oldC = getC();

            // Console Message for the Swap
            System.out.println("SWAP: [" + this.getSymbol() + "] at (" + oldR + "," + oldC +
                    ") traded with [" + victim.getSymbol() + "] at (" + targetR + "," + targetC + ")");

            // Perform the physical swap in the array
            grid[targetR][targetC] = this;
            this.setLocation(targetR, targetC);

            grid[oldR][oldC] = victim;
            victim.setLocation(oldR, oldC);
        } else if (victim == null) {
            // Normal move if the spot is empty
            grid[getR()][getC()] = null;
            this.setLocation(targetR, targetC);
            grid[targetR][targetC] = this;
        }
    }
}