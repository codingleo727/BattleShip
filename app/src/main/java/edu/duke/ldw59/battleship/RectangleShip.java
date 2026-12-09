package edu.duke.ldw59.battleship;

import java.util.HashSet;
import java.util.HashMap;

public class RectangleShip<T> extends BasicShip<T> {
    final String name;
    private Coordinate upperLeft;
    private char orientation;

    /**
     * Constructor for RectangleShip
     * @param upperLeft is the starting coordinate of this ship
     * @param width is how wide the ship is
     * @param height is how tall the ship is
     * @param info is the display info for this ship
     */
    public RectangleShip(String name, Coordinate upperLeft, char orientation, int width, int height, ShipDisplayInfo<T> myShipInfo, ShipDisplayInfo<T> enemyShipInfo) {
        super(makeCoords(upperLeft, width, height), myShipInfo, enemyShipInfo);
        this.name = name;
        this.upperLeft = upperLeft;
        this.orientation = orientation;
    }

    /**
     * Constructor for RectangleShip
     * @param upperLeft is the starting coordinate of this ship
     * @param width is how wide the ship is
     * @param height is how tall the ship is
     * @param data is the display info when not hit
     * @param onHit is the display info when hit
     */
    public RectangleShip(String name, Coordinate upperLeft, char orientation, int width, int height, T data, T onHit) {
        this(name, upperLeft, orientation, width, height, new SimpleShipDisplayInfo<T>(data, onHit), new SimpleShipDisplayInfo<T>(null, data));
    }

    /**
     * Constructor for RectangleShip with width and height of 1
     * @param upperLeft is the starting coordinate of this ship
     * @param data is the display info when not hit
     * @param onHit is the display info when hit
     */
    public RectangleShip(Coordinate upperLeft, T data, T onHit) {
        this("testship", upperLeft, 'H', 1, 1, data, onHit);
    }

    /**
     * Make the set of coordinates that this ship will occupy
     */
    static HashSet<Coordinate> makeCoords(Coordinate upperLeft, int width, int height) {
        HashSet<Coordinate> coords = new HashSet<>();
        int startRow = upperLeft.getRow();
        int startCol = upperLeft.getColumn();
        for (int i = 0; i < width; i++) {  
            for (int j = 0; j < height; j++) {
                Coordinate shipBody = new Coordinate(startRow + j, startCol);
                coords.add(shipBody);
            }
            startCol++;
        }
        return coords;
    }

    /**
     * Description in Ship interface
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Description in Ship interface
     */
    @Override 
    public void moveTo(Placement where) {
        HashMap<Coordinate, Boolean> newPieces = new HashMap<>();

        Coordinate newUpperLeft = where.getWhere();
        char newOrientation = where.getOrientation();

        int oldRowAnchor = upperLeft.getRow();
        int oldColAnchor = upperLeft.getColumn();

        for (Coordinate c : myPieces.keySet()) {
            boolean wasHit = myPieces.get(c);
            int relRow = c.getRow() - oldRowAnchor;
            int relCol = c.getColumn() - oldColAnchor;

            int rotatedRow = 0;
            int rotatedCol = 0;

            if (newOrientation != orientation) {
                rotatedRow = relCol;
                rotatedCol = relRow;
            }
            else {
                rotatedRow = relRow;
                rotatedCol = relCol;
            }

            int newRow = rotatedRow + newUpperLeft.getRow();
            int newCol = rotatedCol + newUpperLeft.getColumn();
            newPieces.put(new Coordinate(newRow, newCol), wasHit);
        }

        orientation = newOrientation;
        upperLeft = newUpperLeft;
        myPieces = newPieces;
    }
}
