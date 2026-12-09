package edu.duke.ldw59.battleship;

import java.io.PrintStream;
import java.util.function.Function;
import java.util.Random;

public class ComputerTextPlayer extends TextPlayer {
    private final Random rng;

    /**
     * Constructor for ComputerTextPlayer
     * @param name is the player's name
     * @param theBoard is the player's board
     * @param out is the PrintStream to display messages
     * @param shipFactory is the factory to create ships
     */
    public ComputerTextPlayer(String name, Board<Character> theBoard, PrintStream out, AbstractShipFactory<Character> shipFactory) {
        super(name, theBoard, out, shipFactory);
        this.rng = new Random(42); // Normally we would use new Random() here, but we seed it in order to make the computer player's behavior deterministic for testing purposes
    }

    /**
     * Generates a random Coordinate
     * @param boardWidth is the board width
     * @param boardHeight is the board height
     * @return a random coordinate
     */
    private Coordinate generateRandomCoordinate(int boardWidth, int boardHeight) {
        int row = rng.nextInt(boardHeight);
        int col = rng.nextInt(boardWidth);
        return new Coordinate(row, col);
    }

    /**
     * Generates a random placement
     * @param boardWidth is the board width
     * @param boardHeight is the board height
     * @param isV2 determines if it is a v2 ship
     * @return a random placement
     */
    private Placement generateRandomPlacement(int boardWidth, int boardHeight, boolean isV2) {
        Coordinate coor = generateRandomCoordinate(boardWidth, boardHeight);
        char orientation;
        if (isV2) {
            char[] directions = {'U', 'R', 'D', 'L'};
            orientation = directions[rng.nextInt(4)];
        }
        else {
            orientation = rng.nextBoolean() ? 'H' : 'V';
        }

        return new Placement(coor, orientation);
    }

    /**
     * Places a ship at a random placement
     * @param shipName is the ship to be placed
     * @param createFn the function that is used to create the ship
     * @return true if the ship is successfully added to the board, false otherwise
     */
    boolean doOneRandomPlacement(String shipName, Function<Placement, Ship<Character>> createFn) {
        boolean V2 = shipName.equals("Battleship") || shipName.equals("Carrier");
        Placement p = generateRandomPlacement(theBoard.getWidth(), theBoard.getHeight(), V2);
        Ship<Character> ship = createFn.apply(p);
        return theBoard.tryAddShip(ship) == null;
    }

    /**
     * Description in Player interface
     */
    @Override 
    public void doPlacementPhase() {
        for (String shipName : shipsToPlace) {
            int retries = 0;
            int maxRetries = 1000;
            while (!doOneRandomPlacement(shipName, shipCreationFns.get(shipName))) {
                retries++;
                if (retries >= maxRetries) {
                    throw new IllegalStateException("Unable to place a ship: Board is full.");
                }
            }
        }
    }

    /**
     * Displays the result after firing
     * @param where is the coordinate to fire at
     * @param enemyBoard is the enemy's board
     */
    private void handleFire(Coordinate where, Board<Character> enemyBoard) {
        Ship<Character> firedShip = fire(where, enemyBoard);
        if (firedShip != null) {
            out.println("---------------------------------------------------------------------------");
            out.println("Player " + name + " hit a " + firedShip.getName().toLowerCase() + "!");
            out.println("---------------------------------------------------------------------------");
        }
        else {
            out.println("---------------------------------------------------------------------------");
            out.println("Player " + name + " missed!");
            out.println("---------------------------------------------------------------------------");    
        }
    }

    /**
     * Displays the result after moving
     * @param target is ship to be moved
     * @param where is the new placement
     * @return true if successfully moved, false otherwise
     */
    private boolean handleMove(Ship<Character> target, Placement where) {
        if (specialMoves.get("M") > 0) {
            String errMsg = moveShip(target, where);
            if (errMsg == null) {
                specialMoves.put("M", specialMoves.get("M") - 1);
                out.println("---------------------------------------------------------------------------");
                out.println("Player " + name + " used a special action!");
                out.println("---------------------------------------------------------------------------");
                return true;
            }
        }
        return false;
    }

    /**
     * Displays the result after scanning
     * @param where is the coordinate to be scanned
     * @param enemyBoard is the enemy's board
     * @return true if successfully scanned, false otherwise
     */
    private boolean handleScan(Coordinate where, Board<Character> enemyBoard) {
        if (specialMoves.get("S") > 0) {
            scan(where, enemyBoard);
            specialMoves.put("S", specialMoves.get("S") - 1);
            out.println("---------------------------------------------------------------------------");
            out.println("Player " + name + " used a special action!");
            out.println("---------------------------------------------------------------------------");
            return true;
        }
        return false;
    }

    /**
     * Description in Player interface
     */
    @Override 
    public void playOneTurn(Board<Character> enemyBoard, Player<Character> enemyPlayer) {
        int enemyBoardWidth = enemyBoard.getWidth();
        int enemyBoardHeight = enemyBoard.getHeight();
        int myBoardWidth = theBoard.getWidth();
        int myBoardHeight = theBoard.getHeight();

        out.println("Player " + name + "'s turn:");
        String action;
        String[] actions = {"F", "M", "S"};
        while (true) {
            Coordinate targetCoord = generateRandomCoordinate(enemyBoardWidth, enemyBoardHeight);
            action = actions[rng.nextInt(3)];
            switch (action) {
                case "F":
                    handleFire(targetCoord, enemyBoard);
                    return;
                case "M":
                    Coordinate myTargetCoord = generateRandomCoordinate(myBoardWidth, myBoardHeight);
                    Ship<Character> target = theBoard.getShipAt(myTargetCoord);
                    if (target == null) {
                        break;
                    }
                    boolean V2 = target.getName().equals("Battleship") || target.getName().equals("Carrier");
                    Placement where = generateRandomPlacement(myBoardWidth, myBoardHeight, V2);
                    if (handleMove(target, where)) {
                        return;
                    }
                    break;
                case "S":
                    if (handleScan(targetCoord, enemyBoard)) {
                        return;
                    }
                    break;
                default: 
                    throw new AssertionError("Impossible action: " + action); // This is unreachable, so test cases cannot trigger this
            }
        }
    }
}
