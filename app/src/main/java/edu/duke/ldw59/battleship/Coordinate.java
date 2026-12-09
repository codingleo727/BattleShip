package edu.duke.ldw59.battleship;

/**
 * This class represents a coordinate on the board
 */
public class Coordinate {
    private final int row;
    private final int col;

    /**
     * Initializes the coordinate given width and height
     * @param r is the row of the target
     * @param c is the column of the target
     * @throws IllegalArgumentException if either row or column is negative
     */
    public Coordinate(int r, int c) {
        row = r;
        col = c;
    }

    /**
     * Initializes the coordinate given an coordinate description
     * @param descr is a description of the coordinate
     * @throws IllegalArgumentException if descr's length exceeds 2 or descr contains invalid characters
     */
    public Coordinate(String descr) {
        if (descr.length() != 2) {
            throw new IllegalArgumentException("Coordinate description must be of length two. Current length is " + descr.length());
        }

        descr = descr.toUpperCase();
        char rowLetter = descr.charAt(0);
        char colNumber = descr.charAt(1);
        if (rowLetter < 'A' || rowLetter > 'Z') {
            throw new IllegalArgumentException("First letter must be alpabetical, but is " + rowLetter);
        }
        if (colNumber < '0' || colNumber > '9') {
            throw new IllegalArgumentException("Second letter must be a number, but is " + colNumber);
        }

        row = rowLetter - 'A';
        col = colNumber - '0';
    }

    /**
     * @return The row index of the target
     */
    public int getRow() {
        return row;
    }

    /**
     * @return The column index of the target
     */
    public int getColumn() {
        return col;
    }

    @Override
    public boolean equals(Object o) {
        if (o.getClass().equals(getClass())) {
            Coordinate c = (Coordinate) o;
            return row == c.row && col == c.col;
        }
        return false;
    }

    @Override 
    public int hashCode() {
        return toString().hashCode();
    }

    @Override
    public String toString() {
        return "(" + row + ", " + col + ")";
    }
}
