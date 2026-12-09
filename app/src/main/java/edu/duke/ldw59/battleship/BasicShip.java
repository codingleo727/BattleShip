package edu.duke.ldw59.battleship;

import java.util.HashMap;

/**
 * This class represents a basic implementation of a Ship
 */
public abstract class BasicShip<T> implements Ship<T>{
    /**
     * The coordinates occupied by this ship mapped to whether that part has been hit
     */
    protected HashMap<Coordinate, Boolean> myPieces;
    protected ShipDisplayInfo<T> myDisplayInfo;
    protected ShipDisplayInfo<T> enemyDisplayInfo;

    /**
     * Constructor for BasicShip
     * @param where is the set of coordinates occupied by this ship
     * @param myDisplayInfo is the display info for this ship
     * @param enemyDisplayInfo is the display info for this ship when viewed by the enemy
     */
    public BasicShip(Iterable<Coordinate> where, ShipDisplayInfo<T> myDisplayInfo, ShipDisplayInfo<T> enemyDisplayInfo) {
        myPieces = new HashMap<>();
        for (Coordinate c : where) {
            myPieces.put(c, false);
        }
        this.myDisplayInfo = myDisplayInfo;
        this.enemyDisplayInfo = enemyDisplayInfo;
    }

    /**
     * Checks that the given coordinate is part of this ship, and throws an IllegalArgumentException if it is not. This is used by all the methods in this class to check preconditions on the coordinate parameter.
     * @param c is the coordinate to check
     */
    protected void checkCoordinateInThisShip(Coordinate c) {
        if (!myPieces.containsKey(c)) {
            throw new IllegalArgumentException("This coordinate is not part of the ship");
        }
    }

    /**
     * Description in Ship interface
     */
    @Override
    public boolean occupiesCoordinates(Coordinate where) {
        return myPieces.containsKey(where);
    }

    /**
     * Description in Ship interface
     */
    @Override
    public boolean isSunk() {
        for (Boolean hit : myPieces.values()) {
            if (!hit) {
                return false;
            }
        }
        return true;
    }

    /**
     * Description in Ship interface
     */
    @Override
    public void recordHitAt(Coordinate where) {
        checkCoordinateInThisShip(where);
        myPieces.replace(where, true);
    }

    /**
     * Description in Ship interface
     */
    @Override
    public boolean wasHitAt(Coordinate where) {
        checkCoordinateInThisShip(where);
        return myPieces.get(where);
    }

    /**
     * Description in Ship interface
     */
    @Override
    public T getDisplayInfoAt(Coordinate where, boolean myShip) {
        checkCoordinateInThisShip(where);
        if (myShip) {
            return myDisplayInfo.getInfo(where, wasHitAt(where));
        } else {
            return enemyDisplayInfo.getInfo(where, wasHitAt(where));
        }
    }

    /**
     * Description in Ship interface
     */
    @Override 
    public Iterable<Coordinate> getCoordinates() {
        return myPieces.keySet();
    }
}
