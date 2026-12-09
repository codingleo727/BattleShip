package edu.duke.ldw59.battleship;

public interface ShipDisplayInfo<T> {
  /**
   * Get the display info for this ship at the given coordinate
   * @param where is the coordinate being queried
   * @param hit is whether this coordinate has been hit
   * @return the display info for this coordinate
   */
  public T getInfo(Coordinate where, boolean hit);
}
