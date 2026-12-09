package edu.duke.ldw59.battleship;

public interface BoardView<T> {
    /**
     * Displays the playing board
     * @return the String that is the given board
     */
    public String displayMyOwnBoard();

    /**
     * Displays the enemy's board
     * @return the String that is the given board
     */
    public String displayEnemyBoard();

    /**
     * Displays the player's own board and the enemy's board next to each other, with the given headers above each.
     * @param enemyView the BoardView for the enemy's board
     * @param myHeader the header to display above the player's own board
     * @param enemyHeader the header to display above the enemy's board
     * @return the String that is the player's own board and the enemy's board next to each other, with the given headers above each
     */
    public String displayMyBoardWithEnemyNextToIt(BoardView<T> enemyView, String myHeader, String enemyHeader);
}
