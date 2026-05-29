import java.util.Scanner;

public class GameRunner {
    public static void main(String[] args) throws InterruptedException {
        // Initialize a 10x10 board
        int boardSize = 10;
        Board b = new Board(boardSize);
        Scanner sc = new Scanner(System.in);

        int numFast = 2;
        int numRest = 5;
        
        int newR = (int) (Math.random() * boardSize);
        int newC = (int) (Math.random() * boardSize);
        b.spawnPiece(new Bomb(newR, newC, 1));

        for (int i = 0; i < numFast+numRest; i++) {
            // Inline randomization for R and C
            int r = (int)(Math.random() * boardSize);
            int c = (int)(Math.random() * boardSize);

            if (i < numFast){
                b.spawnPiece(new FastAngler(r, c));
            }
            else {
                b.spawnPiece(new Angler(r, c));

                r = (int) (Math.random() * boardSize);
                c = (int) (Math.random() * boardSize);
                b.spawnPiece(new SliderStriker(r, c, 1));

                r = (int) (Math.random() * boardSize);
                c = (int) (Math.random() * boardSize);
                b.spawnPiece(new HopperSwapper(r, c, 2));
                
                r = (int) (Math.random() * boardSize);
                c = (int) (Math.random() * boardSize);
                b.spawnPiece(new Infection(r, c, 3));
            }
           
        }

        System.out.println("Press Enter to Step, or type 'sim' for 500ms simulation:\n");

        b.display();

        String mode = sc.nextLine();

        if (mode.equalsIgnoreCase("sim")) {
            while (true) {
                b.step();
                b.display();
                Thread.sleep(500);
            }
        } else {
            // Manual step mode
            while (true) {
                b.display();
                System.out.println("\n[Press Enter for Next Turn]");
                sc.nextLine();
                b.step();
            }
        }
    }
}