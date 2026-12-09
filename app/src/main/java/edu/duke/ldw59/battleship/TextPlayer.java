package edu.duke.ldw59.battleship;

import java.io.PrintStream;

public abstract class TextPlayer extends BasePlayer<Character> {
    final BoardView<Character> view; 
    final PrintStream out; // Shared

    /**
     * Constructor for TextPlayer
     * @param name the name of the player
     * @param theBoard the board of the player
     * @param out the PrintStream to output to
     * @param shipFactory the factory to create ships with
     */
    public TextPlayer(String name, Board<Character> theBoard, PrintStream out, AbstractShipFactory<Character> shipFactory) {
        super(name, theBoard, shipFactory);
        this.view = new BoardTextView(theBoard);
        this.out = out;
    }
}
