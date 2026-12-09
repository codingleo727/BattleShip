package edu.duke.ldw59.battleship;

public class V1ShipFactory implements AbstractShipFactory<Character> {
    /**
     * Helper method to create ships
     * @param where is the placement of the ship
     * @param w is the width of the ship
     * @param h is the height of the ship
     * @param letter is the letter to represent the ship
     * @param name is the name of the ship
     * @return The ship created
     */
    protected Ship<Character> createShip(Placement where, int w, int h, char letter, String name) {
        char orientation = where.getOrientation();
        Coordinate upperLeft = where.getWhere();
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
    
    /**
     * Description in AbstractShipFactory.java
     */
    @Override
    public Ship<Character> makeSubmarine(Placement where) {
        return createShip(where, 1, 2, 's', "Submarine");
    }

    /**
     * Description in AbstractShipFactory.java
     */
    @Override 
    public Ship<Character> makeDestroyer(Placement where) {
        return createShip(where, 1, 3, 'd', "Destroyer");
    }

    /**
     * Description in AbstractShipFactory.java
     */
    @Override 
    public Ship<Character> makeBattleship(Placement where) {
        return createShip(where, 1, 4, 'b', "Battleship");
    }

    /**
     * Description in AbstractShipFactory.java
     */
    @Override
    public Ship<Character> makeCarrier(Placement where) {
        return createShip(where, 1, 6, 'c', "Carrier");
    }
}
