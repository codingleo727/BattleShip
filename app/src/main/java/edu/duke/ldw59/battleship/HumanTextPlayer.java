package edu.duke.ldw59.battleship;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.HashMap;
import java.util.function.Function;

public class HumanTextPlayer extends TextPlayer {
    final BufferedReader inputReader;

    /**
     * Constructor for HumanTextPlayer
     * @param name is the player's name
     * @param theBoard is the player's board
     * @param inputReader is the source for reading input
     * @param out is the source for printing output
     * @param shipFactory is the factory for creating ships
     */
    public HumanTextPlayer(String name, Board<Character> theBoard, BufferedReader inputReader, PrintStream out, AbstractShipFactory<Character> shipFactory) {
        super(name, theBoard, out, shipFactory);
        this.inputReader = inputReader;
    }

    /**
     * Reads a placement from the input source
     * @param prompt is the prompt to show the user
     * @return the Placement read from the input source
     * @throws IOException
     */
    Placement readPlacement(String prompt) throws IOException {
        out.print(prompt);
        String s = inputReader.readLine();
        if (s == null) {
            throw new IOException("End of input");
        }
        return new Placement(s);
    }

    /**
     * Does one placement of a ship on the board, reading from the input source and printing to the output source
     * @shipName is the type of ship to be created
     * @createFn is the function to create the ship
     * @throws IOException
     */
    void doOnePlacement(String shipName, Function<Placement, Ship<Character>> createFn) throws IOException {
        while (true) {
            try {
                Placement p = readPlacement("Player " + name + ", where would you like to put your " + shipName + "? ");
                Ship<Character> s = createFn.apply(p);
                String addMsg = theBoard.tryAddShip(s);
                if (addMsg == null) {
                    out.print(view.displayMyOwnBoard());
                    return; // Only returns if the ship is successfully added to the board
                }
                else {
                    out.println(addMsg + " Please try again.");
                }
            }
            catch (IllegalArgumentException e) {
                out.println("That placement is invalid: it does not have the correct format.");
            }
        }
    }

    /**
     * Description in Player interface
     */
    @Override
    public void doPlacementPhase() throws IOException {
        out.println("---------------------------------------------------------------------------");
        out.println("Current ocean:");
        out.print(view.displayMyOwnBoard());
        out.println("---------------------------------------------------------------------------");
        String msg = "--------------------------------------------------------------------------------\n" +
        "Player " + name + ": you are going to place the following ships. " + 
        "For each ship, type the coordinate of the upper left side of the ship, " +
        "followed by either H (for horizontal) or V (for vertical) for Submarines and Destroyers, " +
        "and U (for Upper), R (for Right), D (for Down), or L (for Left) for Battleships and Carriers.\n" +
        "You have \n" +
        "2 \"Submarines\" ships that are 1x2 \n" +
        "3 \"Destroyers\" that are 1x3\n" +
        "3 \"Battleships\" that has a width and height of 3x2 or 2x3 depending on the orientation\n" +
        "2 \"Carriers\" that has a width and height of 5x2 or 2x5 depending on the orientation\n" +
        "--------------------------------------------------------------------------------";
        out.println(msg);
        for (String shipName : shipsToPlace) {
            doOnePlacement(shipName, shipCreationFns.get(shipName));
        }
    }

    /**
     * Reads a coordinate from the input source
     * @param prompt is the prompt to show the user
     * @return the coordinate read from the input source
     * @throws IOException
     */
    Coordinate readCoordinate(String prompt) throws IOException {
        out.print(prompt);
        String s = inputReader.readLine();
        if (s == null) {
            throw new IOException("End of input");
        }
        return new Coordinate(s);
    }

    /**
     * Displays the prompts and UI for firing
     * @param enemyBoard is the enemy board
     * @param enemyView is the enemy board view
     * @param enemyPlayer is the enemy player
     * @throws IOException
     */
    private void handleFireUI(Board<Character> enemyBoard, BoardView<Character> enemyView, Player<Character> enemyPlayer) throws IOException{
        while (true) {
            try {
                String myHeader = name + "'s ocean";
                String enemyHeader = "Player " + enemyPlayer.getName() + "'s ocean";
                out.println("---------------------------------------------------------------------------");
                out.print(view.displayMyBoardWithEnemyNextToIt(enemyView, myHeader, enemyHeader));
                out.println("---------------------------------------------------------------------------");

                Coordinate target = readCoordinate("Player " + name + ", which coordinate would you like to fire at? ");
                while (!checkValidCoordinate(target, enemyBoard)) {
                    target = readCoordinate("Invalid coordinate. Please try again.");  
                }
                Ship<Character> ship = fire(target, enemyBoard);
                if (ship != null) {
                    out.println("---------------------------------------------------------------------------");
                    out.println("You hit a " + ship.getName().toLowerCase() + "!");
                    out.println("---------------------------------------------------------------------------");
                }
                else {
                    out.println("---------------------------------------------------------------------------");
                    out.println("You missed!");
                    out.println("---------------------------------------------------------------------------");            
                }
                return;
            }
            catch (IllegalArgumentException e) {
                out.println("Invalid coordinate: " + e.getMessage() + ". Please try again.");
            }
        }
    }

    /**
     * Displays the prompts and UI for moving a ship
     * @return true if successfully moved, false otherwise
     * @throws IOException
     */
    private boolean handleMoveUI() throws IOException {
        if (specialMoves.get("M") > 0) {
            Coordinate shipCoord = readCoordinate("Which ship would you like to move?");
            Ship<Character> target = theBoard.getShipAt(shipCoord);
            if (target != null) {
                Placement p = readPlacement("Where would you like to move your ship?");
                moveShip(target, p);
                specialMoves.put("M", specialMoves.get("M") - 1);
                return true;
            }
            else {
                out.println("Selected coordinate does not have a ship. Please try again.");
                return false;
            }
        }
        else {
            out.println("You are out of Moves. Please select another action.");
            return false;
        }
    }

    /**
     * Displays the prompts and UI for scanning a ship
     * @return true if successfully scanned, false otherwise
     * @throws IOException
     */
    private boolean handleScanUI(Board<Character> enemyBoard) throws IOException{
        if (specialMoves.get("S") > 0) {
            Coordinate scanCoor = readCoordinate("Where would you like to scan?");
            HashMap<String, Integer> detectedShips = scan(scanCoor, enemyBoard);
            printScanResults(detectedShips);
            specialMoves.put("S", specialMoves.get("S") - 1);
            return true;
        }
        else {
            out.println("You are out of Scans. Please select another action.");
            return false;
        }
    }

    private void printScanResults(HashMap<String, Integer> detectedShips) {
        out.println("---------------------------------------------------------------------------");
        detectedShips.forEach((shipName, detectedAmount) -> {
            out.println(shipName + "s occupy " + detectedAmount + " squares");
        });
        out.println("---------------------------------------------------------------------------");
    }

    /**
     * Description in Player interface
     */
    @Override
    public void playOneTurn(Board<Character> enemyBoard, Player<Character> enemyPlayer) throws IOException {
        BoardView<Character> enemyView = new BoardTextView(enemyBoard);

        out.println("Player " + getName() + "'s turn:\n");
        while (true) {
            out.println("---------------------------------------------------------------------------");
            String msg = "Possible actions for Player " + getName() + ":\n"
            + "\n"
            + " F Fire at a square\n"
            + " M Move a ship to another to another square (" + specialMoves.get("M") + " remaining)\n"
            + " S Sonar scan (" + specialMoves.get("S") + " remaining)";
            out.println(msg);
            out.println("---------------------------------------------------------------------------");

            String action = inputReader.readLine();
            if (action == null) {
                throw new IOException("End of input");
            }
            action = action.toUpperCase();
            switch (action) {
                case "F":
                    handleFireUI(enemyBoard, enemyView, enemyPlayer);
                    return;
                case "M":
                    if (handleMoveUI()) {
                        return;
                    } 
                    break;
                case "S":
                    if(handleScanUI(enemyBoard)) {
                        return;
                    }
                    break;
                default:
                    out.println("That is not a valid action. Please try again.");
            }
        }
    }
}
