package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class NoCollisionRuleCheckerTest {
  AbstractShipFactory<Character> f = new V1ShipFactory();

  @Test
  public void test_checkMyRule() {
    PlacementRuleChecker<Character> checker = new NoCollisionRuleChecker<>(null);
    Board<Character> b = new BattleShipBoard<Character>(10, 20, checker, 'X');
    Ship<Character> s1 = f.makeSubmarine(new Placement("A0V"));
    Ship<Character> s2 = f.makeSubmarine(new Placement("A0H"));
    Ship<Character> s3 = f.makeSubmarine(new Placement("B3V"));
    Ship<Character> s4 = f.makeSubmarine(new Placement("B0H"));
    assertEquals(null, checker.checkPlacement(s1, b));
    b.tryAddShip(s1);
    assertEquals("the ship overlaps another ship.", checker.checkPlacement(s2, b));
    assertEquals(null, checker.checkPlacement(s3, b));
    assertEquals("the ship overlaps another ship.", checker.checkPlacement(s4, b));
  }

  @Test 
  public void test_multipleRules() {
    PlacementRuleChecker<Character> collisionChecker = new NoCollisionRuleChecker<>(null);
    PlacementRuleChecker<Character> boundChecker = new InBoundsRuleChecker<>(collisionChecker);
    Board<Character> b = new BattleShipBoard<Character>(10, 20, boundChecker, 'X');
    Ship<Character> s1 = f.makeSubmarine(new Placement("A0V"));
    Ship<Character> s2 = f.makeSubmarine(new Placement("B3V"));
    Ship<Character> s3 = f.makeSubmarine(new Placement("B0H"));
    Ship<Character> s4 = f.makeSubmarine(new Placement("Z3H"));
    b.tryAddShip(s1);
    assertEquals(null, boundChecker.checkPlacement(s2, b));
    assertEquals("the ship overlaps another ship.", boundChecker.checkPlacement(s3, b));
    assertEquals("the ship goes off the bottom of the board.", boundChecker.checkPlacement(s4, b));
  }

}
