package edu.duke.ldw59.battleship;

import java.util.Set;
import java.util.List;

/**
 * This interface represents any type of Board
 */
public interface Board<T> {
    /**
     * @return The width of the Board
     */
    public int getWidth();

    /**
     * @return The height of the Board
     */
    public int getHeight();

    /**
     * @return the list of ships on this board
     */
    public List<Ship<T>> getShips();

    /**
     * Attempts to add a ship to the board
     * @param toAdd is the ship to add
     * @return null if the ship was added successfully, an error message otherwise
     */
    public String tryAddShip(Ship<T> toAdd);

    /**
     * Removes a ship from the board
     * @param toRemove is the ship to remove
     * @return true if the ship was removed successfully, false otherwise
     */
    public boolean removeShip(Ship<T> toRemove);

    /**
     * Check if the ship placement is valid
     * @param toCheck is the ship to check
     * @return null if the ship is valid, an error message otherwise
     */
    public String checkValidPlacement(Ship<T> toCheck);

    /**
     * Returns the display info at the given coordinate
     * @param where is the coordinate to check
     * @return the display info at that coordinate, or null if no ship is there
     */
    public T whatIsAtForSelf(Coordinate where);

    /**
     * Returns the display info at the given coordinate for the enemy view
     * @param where is the coordinate to check
     * @return the display info at that coordinate, or null if no ship is there
     */
    public T whatIsAtForEnemy(Coordinate where);

    /**
     * Returns the ship info at the given coordinate
     * @param where is the coordinate to check
     * @return the ship located at that coordinate
     */
    public Ship<T> getShipAt(Coordinate where);

    /**
     * Fires at the given coordinate and returns the ship that was hit, or null if there was no ship there
     * @param c is the coordinate to fire at
     * @return the ship that was hit, or null if there was no ship there
     */
    public Ship<T> fireAt(Coordinate c);

    /**
     * Returns true if all ships on the board have been sunk, and false otherwise
     * @return true if all ships on the board have been sunk, and false otherwise
     */
    public boolean allShipsSunk();
}
