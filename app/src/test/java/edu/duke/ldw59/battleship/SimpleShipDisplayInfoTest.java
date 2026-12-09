package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class SimpleShipDisplayInfoTest {
  @Test
  public void test_getInfo() {
    SimpleShipDisplayInfo<Character> info = new SimpleShipDisplayInfo<>('s', 'X');
    assertEquals('s', info.getInfo(null, false));
    assertEquals('X', info.getInfo(null, true));
  }

}
