package edu.duke.ldw59.battleship;

import java.util.function.Function;

/**
 * This class handles textual display of a Board (i.e., converting it to a string to show to the user).
 * It supports two ways to display the Board:
 * one for the player's own board, and one for the enemy's board.
 */
public class BoardTextView implements BoardView<Character>{
    /**
     * The Board to display
     */
    private final Board<Character> toDisplay;

    /**
     * Constructs a BoardView, given the board it will display.
     * @param toDisplay the Board to display
     * @throws IllegalArgumentException if the board is larger than 10x26
     */
    public BoardTextView(Board<Character> toDisplay) {
        this.toDisplay = toDisplay;
        if (toDisplay.getWidth() > 10 || toDisplay.getHeight() > 26) {
            throw new IllegalArgumentException("Board must be no larger than 10x26, but is " + toDisplay.getWidth() + "x" + toDisplay.getHeight());
        }
    }

    /**
     * Displays the given board, using the given function to get the character to display for each square.
     * @param getSquareFn a function that takes a Coordinate and returns the Character to display at that coordinate
     * @return the String that is the given board
     */
    protected String displayAnyBoard(Function<Coordinate, Character> getSquareFn) {
        String ans =
            makeHeader() +
            makeBody(getSquareFn) +
            makeHeader();
        return ans;
    }

    /**
     * Displays the playing board
     * @return the String that is the given board
     */
    public String displayMyOwnBoard() {
        return displayAnyBoard((c) -> toDisplay.whatIsAtForSelf(c));
    }

    /**
     * Displays the enemy's board
     * @return the String that is the given board
     */
    public String displayEnemyBoard() {
        return displayAnyBoard((c) -> toDisplay.whatIsAtForEnemy(c));
    }

    /**
     * Displays the player's own board and the enemy's board next to each other, with the given headers above each.
     * @param enemyView the BoardTextView for the enemy's board
     * @param myHeader the header to display above the player's own board
     * @param enemyHeader the header to display above the enemy's board
     * @return the String that is the player's own board and the enemy's board next to each other, with the given headers above each
     */
    public String displayMyBoardWithEnemyNextToIt(BoardView<Character> enemyView, String myHeader, String enemyHeader) {
        StringBuilder ans = new StringBuilder("     ");
        ans.append(myHeader);
        for (int i = ans.length(); i < 2 * toDisplay.getWidth() + 22; i++) {
            ans.append(" ");
        }
        ans.append(enemyHeader);
        ans.append("\n");
        
        String[] myBoardSplit = displayMyOwnBoard().split("\n");
        String[] enemyBoardSplit = enemyView.displayEnemyBoard().split("\n");
        for (int i = 0; i < toDisplay.getHeight() + 2; i++) {
            ans.append(myBoardSplit[i]);
            for (int j = 0; j < 16; j++) {
                ans.append(" ");
            }
            ans.append(enemyBoardSplit[i]);
            ans.append("\n");
        }
        return ans.toString();
    }

    /**
     * This makes the header line, e.g. 0|1|2|3|4\n
     * @return the String that is the header line for the given board
     */
    String makeHeader() {
        StringBuilder ans = new StringBuilder("  ");
        String sep = "";
        for (int col = 0; col < toDisplay.getWidth(); col++) {
            ans.append(sep);
            ans.append(col);
            sep = "|";
        }
        ans.append("  \n");
        return ans.toString();
    }

    /**
     * This makes the body of the board's display (i.e., everything except the header line)
     * @return the String that is the body for the given board
     */
    String makeBody(Function<Coordinate, Character> getSquareFn) {
        StringBuilder ans = new StringBuilder();
        char startChar = 'A';
        for (int row = 0; row < toDisplay.getHeight(); row++) {
            String sep = " ";
            char incrementedChar = (char) (startChar + row);
            ans.append(incrementedChar);
            for (int col = 0; col < toDisplay.getWidth(); col++) {
                ans.append(sep);
                Character ship = getSquareFn.apply(new Coordinate(row, col));
                if (ship != null) {
                    ans.append(ship);
                }
                else {
                    ans.append(" ");
                }
                sep = "|";
            }
            sep = " ";
            ans.append(sep);
            ans.append(incrementedChar);
            ans.append("\n");
        }
        return ans.toString();
    }
}
