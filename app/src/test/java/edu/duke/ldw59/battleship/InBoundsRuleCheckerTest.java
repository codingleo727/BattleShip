package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class InBoundsRuleCheckerTest {
  AbstractShipFactory<Character> f = new V1ShipFactory();

  @Test
  public void test_checkMyRule() {
    PlacementRuleChecker<Character> checker = new InBoundsRuleChecker<>(null);
    Board<Character> b = new BattleShipBoard<Character>(10, 20, checker, 'X');
    Coordinate w1 = new Coordinate(2, 11);
    Coordinate w2 = new Coordinate(-1, 0);
    Coordinate w3 = new Coordinate(0, -1);
    Ship<Character> s1 = f.makeSubmarine(new Placement("A0V"));
    Ship<Character> s2 = f.makeSubmarine(new Placement("Z9H"));
    Ship<Character> s3 = f.makeSubmarine(new Placement(w1, 'H'));
    Ship<Character> s4 = f.makeSubmarine(new Placement(w2, 'H'));
    Ship<Character> s5 = f.makeSubmarine(new Placement(w3, 'H'));
    assertEquals(null, checker.checkPlacement(s1, b));
    assertEquals("the ship goes off the bottom of the board.", checker.checkPlacement(s2, b));
    assertEquals("the ship goes off the right of the board.", checker.checkPlacement(s3, b));
    assertEquals("the ship goes off the top of the board.", checker.checkPlacement(s4, b));
    assertEquals("the ship goes off the left of the board.", checker.checkPlacement(s5, b));
  } 
}
