public class FastAngler extends Angler {
    public FastAngler(int r, int c) {
        super(r, c, "F");
    }

    @Override
    public void move(GamePiece[][] grid) {
        int dir = (int) (Math.random() * 4);
        // Move twice in the same diagonal direction
        super.move(grid, dir);
        super.move(grid, dir);
        super.move(grid, dir);
    }
}