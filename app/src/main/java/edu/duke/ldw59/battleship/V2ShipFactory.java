package edu.duke.ldw59.battleship;

import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class V2ShipFactory implements AbstractShipFactory<Character> {
    protected Ship<Character> createShip(Placement where, List<Coordinate> baseShape, int w, int h, char letter, String name) {
        char orientation = where.getOrientation();
        Coordinate upperLeft = where.getWhere();
        if (baseShape == null) {
            if (orientation == 'H') {
                return new RectangleShip<Character>(name, upperLeft, orientation, h, w, letter, '*');
            } 
            else if (orientation == 'V') {
                return new RectangleShip<Character>(name, upperLeft, orientation, w, h, letter, '*');
            }
            else {
                throw new IllegalArgumentException("Orientation is either vertical (v) or horizontal (h). Current orientation is " + orientation);
            }
        }
        else {
            switch (orientation) {
                case 'U':
                    return new PatternShip<Character>(name, upperLeft, orientation, baseShape, 0, w, h, letter, '*');
                case 'R':
                    return new PatternShip<Character>(name, upperLeft, orientation, baseShape, 1, w, h, letter, '*');
                case 'D':
                    return new PatternShip<Character>(name, upperLeft, orientation, baseShape, 2, w, h, letter, '*');
                case 'L':
                    return new PatternShip<Character>(name, upperLeft, orientation, baseShape, 3, w, h, letter, '*');
                default:
                    throw new IllegalArgumentException("Orientation is either up (u), right (r), down (d), or left (l). Current orientation is " + orientation);
            }
        }
    }

    /**
     * Description in AbstractShipFactory.java
     */
    @Override
    public Ship<Character> makeSubmarine(Placement where) {
        return createShip(where, null, 1, 2, 's', "Submarine");
    }

    /**
     * Description in AbstractShipFactory.java
     */
    @Override 
    public Ship<Character> makeDestroyer(Placement where) {
        return createShip(where, null, 1, 3, 'd', "Destroyer");
    }

    /**
     * Description in AbstractShipFactory.java
     */
    @Override 
    public Ship<Character> makeBattleship(Placement where) {
        Coordinate c1 = new Coordinate(0, 1);
        Coordinate c2 = new Coordinate(1, 0);
        Coordinate c3 = new Coordinate(1, 1);
        Coordinate c4 = new Coordinate(1, 2);
        List<Coordinate> baseShape = new ArrayList<>(Arrays.asList(c1, c2, c3, c4));
        return createShip(where, baseShape, 3, 2, 'b', "Battleship");
    }

    /**
     * Description in AbstractShipFactory.java
     */
    @Override
    public Ship<Character> makeCarrier(Placement where) {
        Coordinate c1 = new Coordinate(0, 0);
        Coordinate c2 = new Coordinate(1, 0);
        Coordinate c3 = new Coordinate(2, 0);
        Coordinate c4 = new Coordinate(3, 0);
        Coordinate c5 = new Coordinate(2, 1);
        Coordinate c6 = new Coordinate(3, 1);
        Coordinate c7 = new Coordinate(4, 1);
        List<Coordinate> baseShape = new ArrayList<>(Arrays.asList(c1, c2, c3, c4, c5, c6, c7));
        return createShip(where, baseShape, 2, 5, 'c', "Carrier");
    }
}
