package program;

import java.util.ArrayList;
import java.util.List;

public class Model {

    private final int width;
    private final int height;
    private final Cell[][] board;
    private List<Ship> ships = new ArrayList<>();
    private int shipsCells = 0;

    public Model(int width, int height) {
        this.width = width;
        this.height = height;

        board = new Cell[width][height];
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < height; j++) {
                board[i][j] = Cell.EMPTY;
            }
        }
    }

    public Cell getCell(int x, int y) {
        checkCoordinates(x, y);
        return board[x][y];
    }

    public boolean addShip(Ship ship, int x, int y, boolean horizontal) {
        checkCoordinates(x, y);

        //@TODO: Implement ship placement logic, checking for overlaps and boundaries

        ships.add(ship);
        shipsCells += ship.getSize();
        return true;
    }

    public boolean hit(int x, int y) {
        checkCoordinates(x, y);

        boolean result = (board[x][y] == Cell.SHIP);
        if (result) {
            board[x][y] = Cell.WRECK;
            shipsCells--;

            // @TODO: Implement logic to check if a ship is completely destroyed and update the board accordingly
        }
        return result;
    }

    public boolean isGameOver() {
        return shipsCells == 0;
    }

    private void checkCoordinates(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            throw new IllegalArgumentException("Coordinates out of bounds");
        }
    }
}
