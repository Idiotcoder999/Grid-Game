public class Bomb extends GamePiece{
	public Bomb(int r, int c, int t) {
		super(r, c, "B", t);
	}
	
	@Override
	public void move(GamePiece[][] grid) {
		int rand = (int) (Math.random() * 10000) + 1;
		System.out.println(rand);
		if(rand == 1) {
			for(int r = 0; r < grid.length; r++) {
				for(int c = 0; c < grid[0].length; c++) {
					if(grid[r][c] != null && !(grid[r][c] instanceof Bomb))
						grid[r][c] = null;
					
				}
			}
			System.out.println("Boom");
		}
	}
}
