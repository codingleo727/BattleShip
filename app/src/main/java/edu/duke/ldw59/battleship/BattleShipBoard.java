package edu.duke.ldw59.battleship;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.HashMap;

/**
 * This class represents the actual board of the Battleship game
 */
public class BattleShipBoard<T> implements Board<T> {
    private final int width;
    private final int height;
    final ArrayList<Ship<T>> myShips;
    private final PlacementRuleChecker<T> placementChecker;
    final T missInfo;
    private HashMap<Coordinate, T> enemyDisplay;

    /**
     * Constructs a BattleShipBoard with the given width and height and the given placement rule checker.
     * @param w is the width of the board
     * @param h is the height of the board
     * @param checker is the placement rule checker for this board
     * @throws IllegalArgumentException if width or height is less than or equal to 0
     */
    public BattleShipBoard(int w, int h, PlacementRuleChecker<T> checker, T missInfo) {
        if (w <= 0) {
            throw new IllegalArgumentException("Width must be positive but is " + w);
        }
        if (h <= 0) {
            throw new IllegalArgumentException("Height must be positive but is " + h);
        }

        this.width = w;
        this.height = h;
        myShips = new ArrayList<>();
        placementChecker = checker;
        this.missInfo = missInfo;
        enemyDisplay = new HashMap<>();
    }

    /**
     * Constructs a BattleShipBoard with the given width and height and an InBoundsRuleChecker as the default placement rule checker.
     * @param w is the width of the board
     * @param h is the height of the board
     */
    public BattleShipBoard(int w, int h, T missInfo) {
        this(w, h, new InBoundsRuleChecker<T>(new NoCollisionRuleChecker<T>(null)), missInfo);
    }

    /**
     * Description in Board interface
     */
    @Override 
    public Ship<T> fireAt(Coordinate c) {
        for (Ship<T> ship : myShips) {
            if (ship.occupiesCoordinates(c)) {
                ship.recordHitAt(c);
                enemyDisplay.put(c, ship.getDisplayInfoAt(c, false));
                return ship;
            }
        }
        enemyDisplay.put(c, missInfo);
        return null;
    }

    /**
     * Description in Board interface
     */
    @Override
    public String tryAddShip(Ship<T> toAdd) {
        String errorMsg = checkValidPlacement(toAdd);
        if (errorMsg != null) {
            return "That placement is invalid: " + errorMsg;
        }
        myShips.add(toAdd);
        return null;
    }

    /**
     * Description in Board interface
     */
    @Override 
    public boolean removeShip(Ship<T> toRemove) {
        return myShips.remove(toRemove);
    }

    /**
     * Description in Board interface
     */
    @Override
    public String checkValidPlacement(Ship<T> toCheck) {
        return placementChecker.checkPlacement(toCheck, this);
    }

    /**
     * Description in Board interface
     */
    @Override
    public T whatIsAtForSelf(Coordinate where) {
        return whatIsAt(where, true);
    }


    /**
     * Description in Board interface
     */
    @Override 
    public T whatIsAtForEnemy(Coordinate where) {
        if (enemyDisplay.containsKey(where)) {
            return enemyDisplay.get(where);
        }
        return null;
    }

    /**
     * Returns the display info at the given coordinate
     * @param where is the coordinate to check
     * @param isSelf is true if the view is for the owner of the ship, and false if the view is for the enemy of the ship
     * @return the display info at that coordinate, or null if no ship is there
     */
    protected T whatIsAt(Coordinate where, boolean isSelf) {
        for (Ship<T> ship : myShips) {
            if (ship.occupiesCoordinates(where)) {
                return ship.getDisplayInfoAt(where, isSelf);
            }
        }
        return null;
    }

    /**
     * Description in Board interface
     */
    @Override 
    public Ship<T> getShipAt(Coordinate where) {
        for (Ship<T> ship : myShips) {
            if (ship.occupiesCoordinates(where)) {
                return ship;
            }
        }
        return null;
    }

    /**
     * Description in Board interface
     */
    @Override
    public int getWidth() {
      return width;
    }

    /**
     * Description in Board interface
     */
    @Override
    public int getHeight() {
        return height;
    }

    /**
     * Description in Board interface
     */
    @Override
    public List<Ship<T>> getShips() {
        return myShips;
    }

    /**
     * Description in Board interface
     */
    @Override 
    public boolean allShipsSunk() {
        for (Ship<T> ship : myShips) {
            if (!ship.isSunk()) {
                return false;
            }
        }
        return true;
    }
}

