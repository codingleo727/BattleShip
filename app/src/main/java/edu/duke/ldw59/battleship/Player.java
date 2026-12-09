package edu.duke.ldw59.battleship;

import java.io.IOException;

public interface Player<T> {
    /**
     * Does one turn of this player
     * @param enemyBoard is the board of the enemy player, which this player will fire at
     * @param enemyPlayer is the enemy player, which this player will use to display the enemy's name
     * @throws IOException
     */
    public void playOneTurn(Board<T> enemyBoard, Player<T> enemyPlayer) throws IOException;

    /**
     * Does the entire placement phase for this player
     * @throws IOException
     */
    public void doPlacementPhase() throws IOException;

    /**
     * Returns the player's board
     * @return the board
     */
    public Board<T> getBoard();

    /**
     * Returns the player's name
     * @return the player's name
     */
    public String getName();
}
