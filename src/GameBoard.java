import java.util.Random;
import java.util.ArrayList;

public class GameBoard {
    private Ship[][] grid = new Ship[10][10];
    private ArrayList<Ship> ships = new ArrayList<>();
    private Random rand = new Random();

    public GameBoard() {
        ships.add(new Ship(5, "Carrier"));
        ships.add(new Ship(4, "Battleship"));
        ships.add(new Ship(3, "Submarine"));
        ships.add(new Ship(3, "Cruiser"));
        ships.add(new Ship(2, "Destroyer"));

        placeAllShips();
    }

    private void placeAllShips() {
        for (Ship ship : ships) {
            boolean placed = false;
            while (!placed) {
                int row = rand.nextInt(10);
                int col = rand.nextInt(10);
                boolean horizontal = rand.nextBoolean(); // [cite: 66]

                if (canPlaceShip(ship, row, col, horizontal)) {
                    for (int i = 0; i < ship.getLength(); i++) {
                        if (horizontal) grid[row][col + i] = ship;
                        else grid[row + i][col] = ship;
                    }
                    placed = true;
                }
            }
        }
    }

    private boolean canPlaceShip(Ship ship, int row, int col, boolean horizontal) {
        int len = ship.getLength();
        if (horizontal && col + len > 10) return false;
        if (!horizontal && row + len > 10) return false;

        for (int i = 0; i < len; i++) {
            if (horizontal) {
                if (grid[row][col + i] != null) return false;
            } else {
                if (grid[row + i][col] != null) return false;
            }
        }
        return true;
    }

    public Ship getShipAt(int r, int c) { return grid[r][c]; }
}