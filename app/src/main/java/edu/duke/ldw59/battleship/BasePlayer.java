package edu.duke.ldw59.battleship;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.function.Function;

public abstract class BasePlayer<T> implements Player<T> {
    final Board<T> theBoard;
    final AbstractShipFactory<T> shipFactory;
    String name;
    final ArrayList<String> shipsToPlace;
    final HashMap<String, Function<Placement, Ship<T>>> shipCreationFns;
    final HashMap<String, Integer> specialMoves; 
    SonarScanner<T> sonarScanner;

    /**
     * Constructor for BasePlayer
     * @param name is the name of the player
     * @param theBoard is the board of the player
     * @param shipFactory is the factory to create ships with
     */
    public BasePlayer(String name, Board<T> theBoard, AbstractShipFactory<T> shipFactory) {
        this.theBoard = theBoard;
        this.shipFactory = shipFactory;
        this.name = name;
        this.shipsToPlace = new ArrayList<>();
        this.shipCreationFns = new HashMap<>();
        this.specialMoves = new HashMap<>();
        this.sonarScanner = new SonarScanner<>();
        setupShipCreationMap();
        setupShipCreationList();
        setupSpecialMoves();
    }

    /**
     * Checks if the given coordinate is a valid coordinate to fire at, meaning it is in bounds and has not already been fired at
     * @param c is the coordinate to check
     * @param enemyBoard is the board of the enemy player, which this player will fire at
     * @return true if the given coordinate is a valid coordinate to fire at, and false otherwise
     */
    protected boolean checkValidCoordinate(Coordinate c, Board<Character> enemyBoard) {
        return c.getRow() >= 0 && c.getRow() < enemyBoard.getHeight() && c.getColumn() >= 0 && c.getColumn() < enemyBoard.getWidth();
    }

    /**
     * Fires at a coordinate on the enemy board
     * @param where is the coordinate to be fired at
     * @param enemyBoard is the enemy board
     * @return the ship that was hit, null if otherwise
     */
    protected Ship<T> fire(Coordinate where, Board<T> enemyBoard) {
        return enemyBoard.fireAt(where);
    }

    /**
     * Moves a ship to a different placement
     * @param target is the ship to be moved
     * @param where is the new placement
     * @return null if success, errorMsg otherwise
     */
    protected String moveShip(Ship<T> target, Placement where) {
        Ship<T> checkShip = null;
        String name = target.getName();
        switch (name) {
            case "Submarine":
                checkShip = shipFactory.makeSubmarine(where);
                break;
            case "Destroyer":
                checkShip = shipFactory.makeDestroyer(where);
                break;
            case "Battleship":
                checkShip = shipFactory.makeBattleship(where);
                break;
            case "Carrier":
                checkShip = shipFactory.makeCarrier(where);
                break;
            default:
                throw new IllegalArgumentException("Ship type does not exist.");
        }

        theBoard.removeShip(target);
        try {
            String errorMsg = theBoard.checkValidPlacement(checkShip);
            if (errorMsg != null) {
                return "That placement is invalid: " + errorMsg;
            }
            target.moveTo(where);
            return null;
        }
        finally {
            theBoard.tryAddShip(target);
        }
    }

    /**
     * Scans via a diamond pattern with a coordinate as the center
     * @param where the coordinate that is the center of the diamond
     * @param enemyBoard is the board to be scanned
     */
    protected HashMap<String, Integer> scan(Coordinate where, Board<T> enemyBoard) {
        return sonarScanner.scan(where, enemyBoard);
    }

    /**
     * Sets up the map from ship name to function that creates that ship given a placement
     */
    protected void setupShipCreationMap() {
        shipCreationFns.put("Submarine", (p) -> shipFactory.makeSubmarine(p));
        shipCreationFns.put("Destroyer", (p) -> shipFactory.makeDestroyer(p));
        shipCreationFns.put("Battleship", (p) -> shipFactory.makeBattleship(p));
        shipCreationFns.put("Carrier", (p) -> shipFactory.makeCarrier(p));
    }

    /**
     * Sets up the list of ships to place in the placement phase, in the order they should be placed
     */
    protected void setupShipCreationList() {
        shipsToPlace.addAll(Collections.nCopies(2, "Submarine"));
        shipsToPlace.addAll(Collections.nCopies(3, "Destroyer"));
        shipsToPlace.addAll(Collections.nCopies(3, "Battleship"));
        shipsToPlace.addAll(Collections.nCopies(2, "Carrier"));
    }

    /**
     * Sets up the special move for the player
     */
    protected void setupSpecialMoves() {
        specialMoves.put("M", 2);
        specialMoves.put("S", 1);
    }

    /**
     * Description in Player interface
     */
    public Board<T> getBoard() {
        return theBoard;
    }

    /**
     * Description in Player interface
     */
    public String getName() {
        return name;
    }
}
