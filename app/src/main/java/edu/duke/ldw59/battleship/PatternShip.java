package edu.duke.ldw59.battleship;

import java.util.List;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.BiFunction;

public class PatternShip<T> extends BasicShip<T> {
    final String name;
    private Coordinate upperLeft;
    private char orientation;
    private int width;
    private int height;

    /**
     * Constructor for PatternShip
     * @param name is the name of the ship
     * @param upperLeft is the upper left coordinate of the ship
     * @param orientation is the orientation of the ship, represented as 'U', 'R', 'D', or 'L'
     * @param baseShape is a list of coordinates representing the shape of the ship in its base orientation (0 rotations)
     * @param rotations is the number of 90 degree clockwise rotations to apply to the base shape to get the actual shape of the ship
     * @param width is the width of the bounding box of the ship in its base orientation, and height is the height of the bounding box of the ship in its base orientation. These are needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param height is the height of the bounding box of the ship in its base orientation
     * @param myShipInfo is the ShipDisplayInfo for this ship when displayed on the player's own board
     * @param enemyShipInfo is the ShipDisplayInfo for this ship when displayed on the enemy's board
     */
    public PatternShip(String name, Coordinate upperLeft, char orientation, List<Coordinate> baseShape, int rotations, int width, int height, ShipDisplayInfo<T> myShipInfo, ShipDisplayInfo<T> enemyShipInfo) {
        super(makeCoords(upperLeft, baseShape, rotations, width, height), myShipInfo, enemyShipInfo);
        this.name =  name;
        this.upperLeft = upperLeft;
        this.orientation = orientation;
        if (rotations % 2 == 1) {
            this.width = height;
            this.height = width;
        }
        else {
            this.width = width;
            this.height = height;
        }
    }

    /**
     * Constructor for PatternShip that defaults the myShipInfo to a SimpleShipDisplayInfo with the given data as the display character and onHit character, and defaults the enemyShipInfo to a SimpleShipDisplayInfo with null as the display character and the given data as the onHit character
     * @param name is the name of the ship
     * @param upperLeft is the upper left coordinate of the ship
     * @param orientation is the orientation of the ship, represented as 'U', 'R', 'D', or 'L'
     * @param baseShape is a list of coordinates representing the shape of the ship in its base orientation (0 rotations)
     * @param rotations is the number of 90 degree clockwise rotations to apply to the base shape to get the actual shape of the ship
     * @param width is the width of the bounding box of the ship in its base orientation, and height is the height of the bounding box of the ship in its base orientation. These are needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param height is the height of the bounding box of the ship in its base orientation
     * @param data is the character to display for this ship on the player's own board and the character to display on the enemy's board after this ship has been hit
     * @param onHit is the character to display for this ship on the player's own board after this ship has been hit
     */
    public PatternShip(String name, Coordinate upperLeft, char orientation, List<Coordinate> baseShape, int rotations, int width, int height, T data, T onHit) {
        this(name, upperLeft, orientation, baseShape, rotations, width, height, new SimpleShipDisplayInfo<T>(data, onHit), new SimpleShipDisplayInfo<T>(null, data));
    }

    /**
     * Helper method to calculate the coordinates of the ship based on the upper left coordinate, the base shape, and the number of rotations. The base shape is defined as a list of coordinates relative to the upper left coordinate, so for example if the base shape is [(0,0), (0,1), (1,0)], that means the ship occupies the upper left coordinate, the coordinate to the right of the upper left coordinate, and the coordinate below the upper left coordinate in its base orientation. If rotations is 1, then the ship would be rotated 90 degrees clockwise from that base orientation, so in that case the ship would occupy the upper left coordinate, the coordinate below the upper left coordinate, and the coordinate to the right of the upper left coordinate. The width and height parameters are needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param upperLeft is the upper left coordinate of the ship
     * @param baseShape is a list of coordinates representing the shape of the ship in its base orientation (0 rotations)
     * @param rotations is the number of 90 degree clockwise rotations to apply to the base shape to get the actual shape of the ship
     * @param width is the width of the bounding box of the ship in its base orientation, and height is the height of the bounding box of the ship in its base orientation. These are needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param height is the height of the bounding box of the ship in its base orientation
     * @return a HashSet of Coordinates representing the coordinates occupied by the ship based on the upper left coordinate, the base shape, and the number of rotations
     */
    static HashSet<Coordinate> makeCoords(Coordinate upperLeft, List<Coordinate> baseShape, int rotations, int width, int height) {
        List<Coordinate> rotatedCoords = rotateShape(baseShape, rotations, width, height);

        HashSet<Coordinate> finalCoords = new HashSet<>();
        for (Coordinate c : rotatedCoords) {
            int trueRow = upperLeft.getRow() + c.getRow();
            int trueCol = upperLeft.getColumn() + c.getColumn();
            finalCoords.add(new Coordinate(trueRow, trueCol));
        }

        return finalCoords;
    }

    /**
     * Helper method to rotate the base shape a given number of times and return the resulting coordinates. Each rotation is 90 degrees clockwise. The width and height parameters are needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param baseShape is a list of coordinates representing the shape of the ship in its base orientation (0 rotations)
     * @param height is the height of the bounding box of the ship in its base orientation, which is needed to correctly rotate the shape and calculate the coordinates after rotation
     * @return a list of coordinates representing the shape of the ship after rotation, relative to the upper left coordinate. So for example if the base shape is [(0,0), (0,1), (1,0)], that means the ship occupies the upper left coordinate, the coordinate to the right of the upper left coordinate, and the coordinate below the upper left coordinate in its base orientation. If rotations is 1, then the ship would be rotated 90 degrees clockwise from that base orientation, so in that case the ship would occupy the upper left coordinate, the coordinate below the upper left coordinate, and the coordinate to the right of the upper left coordinate
     */
    private static List<Coordinate> rotateOneTurn(List<Coordinate> baseShape, int height) {
        List<Coordinate> rotatedCoords = new ArrayList<>();
        for (Coordinate c : baseShape) {
            rotatedCoords.add(new Coordinate(c.getColumn(), height - 1 - c.getRow()));
        }
        return rotatedCoords;
    }

    /**
     * Helper method to rotate the base shape a given number of times and return the resulting coordinates. Each rotation is 90 degrees clockwise. The width and height parameters are needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param baseShape is a list of coordinates representing the shape of the ship in its base orientation (0 rotations)
     * @param rotations is the number of 90 degree clockwise rotations to apply to the base shape to get the actual shape of the ship
     * @param width is the width of the bounding box of the ship in its base orientation, which is needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param height is the height of the bounding box of the ship in its base orientation, which is needed to correctly rotate the shape and calculate the coordinates after rotation
     * @return a list of coordinates representing the shape of the ship after rotation, relative to the upper left coordinate. So for example if the base shape is [(0,0), (0,1), (1,0)], that means the ship occupies the upper left coordinate, the coordinate to the right of the upper left coordinate, and the coordinate below the upper left coordinate in its base orientation. If rotations is 1, then the ship would be rotated 90 degrees clockwise from that base orientation, so in that case the ship would occupy the upper left coordinate, the coordinate below the upper left coordinate, and the coordinate to the right of the upper left coordinate
     */
    public static List<Coordinate> rotateShape(List<Coordinate> baseShape, int rotations, int width, int height) {
        return rotateTarget(baseShape, rotations, width, height, (shape, h) -> rotateOneTurn(shape, h));
    }

    /**
     * Helper method to rotate a single coordinate a given number of times. Each rotation is 90 degrees clockwise. The width and height parameters are needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param target is the coordinate to rotate
     * @param height is the height of the bounding box of the ship in its base orientation, which is needed to correctly rotate the shape and calculate the coordinates after rotation
     * @return the coordinate resulting from rotating the target coordinate 90 degrees clockwise, which is calculated as (col, height - 1 - row)
     */
    private static Coordinate rotateCoordinateOnce(Coordinate target, int height) {
        int rotatedRow = target.getColumn();
        int rotatedCol = height - 1 - target.getRow();
        return new Coordinate(rotatedRow, rotatedCol);
    }

    /**
     * Helper method to rotate a single coordinate a given number of times. Each rotation is 90 degrees clockwise. The width and height parameters are needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param target is the coordinate to rotate
     * @param rotations is the number of 90 degree clockwise rotations to apply to the target coordinate
     * @param width is the width of the bounding box of the ship in its base orientation, which is needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param height is the height of the bounding box of the ship in its base orientation, which is needed to correctly rotate the shape and calculate the coordinates after rotation
     * @return the coordinate resulting from rotating the target coordinate the given number of times, where each rotation is 90 degrees clockwise. So for example if the target coordinate is (1,2) and rotations is 1, then the resulting coordinate would be (2, height - 1 - 1) = (2, height - 2). If rotations is 2, then the resulting coordinate would be (height - 1 - 1, width - 1 - 2) = (height - 2, width - 3). If rotations is 3, then the resulting coordinate would be (width - 1 - 2, height - 1 - (height - 2)) = (width - 3, 1)
     */
    public static Coordinate rotateCoordinate(Coordinate target, int rotations, int width, int height) {
        return rotateTarget(target, rotations, width, height, (shape, h) -> rotateCoordinateOnce(shape, h));
    }

    /**
     * Helper method to rotate a target (which can be either a single coordinate or a list of coordinates) a given number of times using the provided rotateFunc, which defines how to rotate the target once. Each rotation is 90 degrees clockwise. The width and height parameters are needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param <S> is the type of the target to rotate, which can be either a single coordinate or a list of coordinates
     * @param target is the target to rotate, which can be either a single coordinate or a list of coordinates
     * @param rotations is the number of 90 degree clockwise rotations to apply to the target
     * @param width is the width of the bounding box of the ship in its base orientation, which is needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param height is the height of the bounding box of the ship in its base orientation, which is needed to correctly rotate the shape and calculate the coordinates after rotation
     * @param rotateFunc is a BiFunction that defines how to rotate the target once, where the first parameter is the target to rotate and the second parameter is the height of the bounding box of the ship in its base orientation (which is needed to correctly rotate the shape and calculate the coordinates after rotation), and the return value is the result of rotating the target once
     * @return the result of rotating the target the given number of times using the provided rotateFunc, where each rotation is 90 degrees clockwise. So for example if the target is a coordinate (1,2) and rotations is 1, then the resulting coordinate would be (2, height - 1 - 1) = (2, height - 2). If rotations is 2, then the resulting coordinate would be (height - 1 - 1, width - 1 - 2) = (height - 2, width - 3). If rotations is 3, then the resulting coordinate would be (width - 1 - 2, height - 1 - (height - 2)) = (width - 3, 1)
     */
    private static <S> S rotateTarget(S target, int rotations, int width, int height, BiFunction<S, Integer, S> rotateFunc) {
        S rotatedTarget = target;
        int currWidth = width;
        int currHeight = height;

        for (int i = 0; i < rotations; i++) {
            rotatedTarget = rotateFunc.apply(rotatedTarget, currHeight);

            int temp = currWidth;
            currWidth = currHeight;
            currHeight = temp;
        }

        return rotatedTarget;
    }

    /**
     * Helper method to convert an orientation represented as 'U', 'R', 'D', or 'L' to the corresponding number of 90 degree clockwise rotations from the base orientation, where the base orientation is 'U'. So 'U' corresponds to 0 rotations, 'R' corresponds to 1 rotation, 'D' corresponds to 2 rotations, and 'L' corresponds to 3 rotations
     * @param orientation is the orientation represented as 'U', 'R', 'D', or 'L'
     * @return the corresponding number of 90 degree clockwise rotations from the base orientation, where the base orientation is 'U'. So 'U' corresponds to 0 rotations, 'R' corresponds to 1 rotation, 'D' corresponds to 2 rotations, and 'L' corresponds to 3 rotations
     */
    private int convertToRotations(char orientation) {
        switch (orientation) {
            case 'U':
                return 0;
            case 'R':
                return 1;
            case 'D':
                return 2;
            case 'L':
                return 3;
            default:
                throw new IllegalArgumentException("Invalid orientation.");
        }
    }

    /**
     * Description in Ship interface
     */
    @Override 
    public String getName() {
        return name;
    }

    /**
     * Descripion in Ship interface
     */
    @Override 
    public void moveTo(Placement where) {
        HashMap<Coordinate, Boolean> newPieces = new HashMap<>();

        Coordinate newUpperLeft = where.getWhere();
        char newOrientation = where.getOrientation();

        int oldRotations = convertToRotations(orientation);
        int newRotations = convertToRotations(newOrientation);
        int requiredRotations = (newRotations - oldRotations + 4) % 4;

        int oldRowAnchor = upperLeft.getRow();
        int oldColAnchor = upperLeft.getColumn();

        for (Coordinate c : myPieces.keySet()) {
            boolean wasHit = myPieces.get(c);

            int relRow = c.getRow() - oldRowAnchor;
            int relCol = c.getColumn() - oldColAnchor;

            Coordinate relCoord = new Coordinate(relRow, relCol);

            Coordinate rotatedCoord = rotateCoordinate(relCoord, requiredRotations, width, height);

            int newRow = rotatedCoord.getRow() + newUpperLeft.getRow();
            int newCol = rotatedCoord.getColumn() + newUpperLeft.getColumn();

            newPieces.put(new Coordinate(newRow, newCol), wasHit);
        }

        if (requiredRotations % 2 == 1) {
            int temp = width;
            width = height;
            height = temp;
        }

        upperLeft = newUpperLeft;
        orientation = newOrientation;
        myPieces = newPieces;
    }
}
