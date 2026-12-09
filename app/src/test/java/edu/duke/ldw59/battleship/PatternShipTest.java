package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;

public class PatternShipTest {
  @Test
  public void test_makeCoords() {
    Coordinate anchor = new Coordinate(1, 1);

    Coordinate c1 = new Coordinate(0, 1);
    Coordinate c2 = new Coordinate(1, 0);
    Coordinate c3 = new Coordinate(1, 1);
    Coordinate c4 = new Coordinate(1, 2);
    ArrayList<Coordinate> testShape = new ArrayList<>();
    testShape.add(c1);
    testShape.add(c2);
    testShape.add(c3);
    testShape.add(c4);
    Coordinate t1 = new Coordinate(1, 2);
    Coordinate t2 = new Coordinate(2, 1);
    Coordinate t3 = new Coordinate(2, 2);
    Coordinate t4 = new Coordinate(2, 3);
    HashSet<Coordinate> test = new HashSet<>();
    test.add(t1);
    test.add(t2);
    test.add(t3);
    test.add(t4);
    assertEquals(test, PatternShip.makeCoords(anchor, testShape, 0, 3, 2));
    assertEquals(test, PatternShip.makeCoords(anchor, testShape, 4, 3, 2));

    Coordinate t5 = new Coordinate(1, 1);
    Coordinate t6 = new Coordinate(2, 1);
    Coordinate t7 = new Coordinate(3, 1);
    Coordinate t8 = new Coordinate(2, 2);
    HashSet<Coordinate> test2 = new HashSet<>();
    test2.add(t5);
    test2.add(t6);
    test2.add(t7);
    test2.add(t8);
    assertEquals(test2, PatternShip.makeCoords(anchor, testShape, 1, 3, 2)); 
  }

  @Test 
  public void test_getName() {
    Coordinate upperLeft = new Coordinate(1, 1);

    Coordinate c1 = new Coordinate(0, 1);
    Coordinate c2 = new Coordinate(1, 0);
    Coordinate c3 = new Coordinate(1, 1);
    Coordinate c4 = new Coordinate(1, 2);
    ArrayList<Coordinate> testShape = new ArrayList<>();
    testShape.add(c1);
    testShape.add(c2);
    testShape.add(c3);
    testShape.add(c4);
    Ship<Character> ship = new PatternShip("BattleShip", upperLeft, 'U', testShape, 0, 3, 2, 'b', '*');
    assertEquals("BattleShip", ship.getName());
  }

  @Test 
  public void test_moveTo() {
    AbstractShipFactory<Character> f = new V2ShipFactory();
    Ship<Character> s1 = f.makeBattleship(new Placement("A0R"));
    Coordinate c1 = new Coordinate(0, 0);
    Coordinate c2 = new Coordinate(1, 0);
    Coordinate c3 = new Coordinate(2, 0);
    Coordinate c4 = new Coordinate(1, 1);
    HashSet<Coordinate> test = new HashSet<>();
    test.add(c1);
    test.add(c2);
    test.add(c3);
    test.add(c4);
    HashSet<Coordinate> coords = new HashSet<>();
    for (Coordinate c : s1.getCoordinates()) {
      coords.add(c);
    }
    s1.recordHitAt(new Coordinate("A0"));
    assertEquals(test, coords);
    assertTrue(s1.wasHitAt(new Coordinate("A0")));

    s1.moveTo(new Placement("C1U"));
    c1 = new Coordinate(3, 1);
    c2 = new Coordinate(3, 2);
    c3 = new Coordinate(3, 3);
    c4 = new Coordinate(2, 2);
    HashSet<Coordinate> test2 = new HashSet<>();
    test2.add(c1);
    test2.add(c2);
    test2.add(c3);
    test2.add(c4);
    HashSet<Coordinate> coords2 = new HashSet<>();
    for (Coordinate c : s1.getCoordinates()) {
      coords2.add(c);
    }
    assertEquals(test2, coords2);
    assertTrue(s1.wasHitAt(c1));

    s1.moveTo(new Placement("E6D"));
    c1 = new Coordinate(4, 6);
    c2 = new Coordinate(4, 7);
    c3 = new Coordinate(4, 8);
    c4 = new Coordinate(5, 7);
    HashSet<Coordinate> test4 = new HashSet<>();
    test4.add(c1);
    test4.add(c2);
    test4.add(c3);
    test4.add(c4);
    HashSet<Coordinate> coords4 = new HashSet<>();
    for (Coordinate c : s1.getCoordinates()) {
      coords4.add(c);
    }
    assertEquals(test4, coords4);
    assertTrue(s1.wasHitAt(c3));

    s1.moveTo(new Placement("D3L"));
    c1 = new Coordinate(3, 4);
    c2 = new Coordinate(4, 4);
    c3 = new Coordinate(5, 4);
    c4 = new Coordinate(4, 3);
    HashSet<Coordinate> test3 = new HashSet<>();
    test3.add(c1);
    test3.add(c2);
    test3.add(c3);
    test3.add(c4);
    HashSet<Coordinate> coords3 = new HashSet<>();
    for (Coordinate c : s1.getCoordinates()) {
      coords3.add(c);
    }
    assertEquals(test3, coords3);
    assertTrue(s1.wasHitAt(c3));

    assertThrows(IllegalArgumentException.class, () -> s1.moveTo(new Placement("A0X")));
  }
}

