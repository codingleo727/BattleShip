package edu.duke.ldw59.battleship;

/**
 * This class represents the placement of ships on the board
 */
public class Placement {
    private final Coordinate where;
    private final char orientation;

    /**
     * Intializes the Placement given a Coordinate and an orientation
     * @param where is the coordinate of the ship
     * @param orientation is the orientation of the ship
     */
    public Placement(Coordinate where, char orientation) {
        char upper_orientation = Character.toUpperCase(orientation);
        this.where = where;
        this.orientation = upper_orientation;
    }

    /**
     * Initializes the Placement given a description of a Coordinate and an orientation
     * @param descr is the description of the placement of the ship
     * @throws IllegalArgumentException if descr is not length 3 or the coordinate/orientation is not of correct format
     */
    public Placement(String descr) {
        if (descr.length() != 3) {
            throw new IllegalArgumentException("Placement description must be of length three. Current length is " + descr.length());
        }
        
        descr = descr.toUpperCase();
        where = new Coordinate(descr.substring(0, 2));

        orientation = descr.charAt(2);
        if (orientation < 'A' || orientation > 'Z') {
            throw new IllegalArgumentException("Orientation must be alphabetical, but is " + orientation);
        }
    }

    /**
     * @return The Coordinate of this placement
     */
    public Coordinate getWhere() {
        return where;
    }

    /**
     * @return The orientation of this placement
     */
    public char getOrientation() {
        return orientation;
    }

    @Override
    public boolean equals(Object o) {
        if (o.getClass().equals(getClass())) {
            Placement p = (Placement) o;
            return where.equals(p.where) && orientation == p.orientation;
        }
        return false;
    }

    @Override
    public String toString() {
        return where.toString() + " " + orientation;
    }

    @Override
    public int hashCode() {
        return toString().hashCode();
    }
}
