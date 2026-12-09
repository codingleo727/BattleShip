package edu.duke.ldw59.battleship;

public class InBoundsRuleChecker<T> extends PlacementRuleChecker<T> {
    public InBoundsRuleChecker(PlacementRuleChecker<T> next) {
        super(next);
    }
    
    /**
     * Check if the placement is in bound of the board
     */
    @Override 
    protected String checkMyRule(Ship<T> theShip, Board<T> theBoard) {
        int width = theBoard.getWidth();
        int height = theBoard.getHeight();
        for (Coordinate c : theShip.getCoordinates()) {
            int coor_y = c.getRow();
            int coor_x = c.getColumn();
            if (coor_y < 0) {
                return "the ship goes off the top of the board.";
            }
            else if (coor_y >= height) {
                return "the ship goes off the bottom of the board.";
            }
            else if (coor_x < 0) {
                return "the ship goes off the left of the board.";
            }
            else if (coor_x >= width) {
                return "the ship goes off the right of the board.";
            }
        }
        return null;
    }
}
