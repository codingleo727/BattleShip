package edu.duke.ldw59.battleship;

public class NoCollisionRuleChecker<T> extends PlacementRuleChecker<T> {
    public NoCollisionRuleChecker(PlacementRuleChecker<T> next) {
        super(next);
    }

    /**
     * Checks if there is an another ship at the given coordinates
     */
    @Override 
    public String checkMyRule(Ship<T> theShip, Board<T> theBoard) {
        for (Coordinate c : theShip.getCoordinates()) {
            if (theBoard.whatIsAtForSelf(c) != null) {
                return "the ship overlaps another ship.";
            }
        }
        return null;
    }
}
