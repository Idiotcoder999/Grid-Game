public class Infection extends GamePiece {
	public Infection(int r, int c, int t) {
		super(r, c, "3", t);
	}
	
	@Override
	public void move(GamePiece[][] grid) {
		int rChange = (int) (Math.random() * 7) - 3;
		int cChange = (int) (Math.random() * 7) - 3;
		int oldR = getR();
		int oldC = getC();
		int newR = this.getR() + rChange;
		int newC = this.getC() + cChange;
		if(isValid(newR, newC, grid) && grid[newR][newC] == null) {
			setLocation(newR, newC);
			grid[newR][newC] = this;
			grid[oldR][oldC] = null;
		}
		
		int randR = (int) (Math.random() * grid.length);
		int randC = (int) (Math.random() * grid[0].length);
		int chance = (int) (Math.random() * 2) + 1;
		if(chance == 1 && grid[randR][randC] != null && !(grid[randR][randC] instanceof Infection)) {
			if(grid[randR][randC] instanceof SliderStriker) {
				grid[randR][randC] = new SliderStriker(randR, randC, 3);
				System.out.println(grid[randR][randC].getSymbol() +" at (" + randR + ", " + randC + ")" + " has changed to team 3");
			} else if(grid[randR][randC] instanceof HopperSwapper) {
				grid[randR][randC] = new HopperSwapper(randR, randC, 3);
				System.out.println(grid[randR][randC].getSymbol() +" at (" + randR + ", " + randC + ")" + " has changed to team 3");
			}
		}
	}
}