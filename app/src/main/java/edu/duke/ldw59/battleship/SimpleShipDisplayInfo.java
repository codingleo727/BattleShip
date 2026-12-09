package edu.duke.ldw59.battleship;

public class SimpleShipDisplayInfo<T> implements ShipDisplayInfo<T> {
  private T myData;
  private T onHit;

  /**
   * Constructor for SimpleShipDisplayInfo
   * @param data is the display info when not hit
   * @param onHit is the display info when hit
   */
  public SimpleShipDisplayInfo(T data, T onHit) {
    this.myData = data;
    this.onHit = onHit;
  }

  /**
   * Description in ShipDisplayInfo interface
   */
  @Override
  public T getInfo(Coordinate where, boolean hit) {
    if (!hit) {
      return myData;
    } else {
      return onHit;
    }
  }
}
