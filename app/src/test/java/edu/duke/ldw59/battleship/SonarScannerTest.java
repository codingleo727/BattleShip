package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;

import org.junit.jupiter.api.Test;

public class SonarScannerTest {
  @Test
  public void test_scan() {
    Board<Character> board = new BattleShipBoard<Character>(10, 20, 'X');
    SonarScanner<Character> s = new SonarScanner<>();
    AbstractShipFactory<Character> f = new V2ShipFactory();
    Ship<Character> s1 = f.makeSubmarine(new Placement("A0H"));
    Ship<Character> s2 = f.makeDestroyer(new Placement("E1H"));
    board.tryAddShip(s1);
    board.tryAddShip(s2);
    HashMap<String, Integer> detectedShips = s.scan(new Coordinate("D3"), board);
    assertEquals(0, detectedShips.get("Submarine"));
    assertEquals(3, detectedShips.get("Destroyer"));

    HashMap<String, Integer> detectedShips2 = s.scan(new Coordinate("A2"), board);
    assertEquals(2, detectedShips2.get("Submarine"));
    assertEquals(0, detectedShips2.get("Destroyer"));
  }
}
