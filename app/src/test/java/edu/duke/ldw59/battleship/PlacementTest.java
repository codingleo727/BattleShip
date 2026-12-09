package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class PlacementTest {
  Coordinate c1 = new Coordinate("A3");
  Coordinate c2 = new Coordinate("B6");
  Coordinate c3 = new Coordinate("C2");
  Coordinate c4 = new Coordinate("A1");
  Coordinate c5 = new Coordinate("A3");
  @Test
  public void test_placement() {
    char orientation = 'H';
    Placement p1 = new Placement(c1, orientation);
    assertEquals(c1, p1.getWhere());
    assertEquals('H', p1.getOrientation());

    Placement p2 = new Placement("A3V");
    assertEquals(c1, p2.getWhere());
    assertEquals('V', p2.getOrientation());
    assertThrows(IllegalArgumentException.class, () -> new Placement(""));
    assertThrows(IllegalArgumentException.class, () -> new Placement("A03V"));
    assertThrows(IllegalArgumentException.class, () -> new Placement("03G"));
    assertThrows(IllegalArgumentException.class, () -> new Placement("AAV"));
    assertThrows(IllegalArgumentException.class, () -> new Placement("A03"));
  }

  @Test
  public void test_equals() {
    char o1 = 'H';
    char o2 = 'V';
    Placement p1 = new Placement(c1, o1);
    Placement p2 = new Placement(c1, o1);
    Placement p3 = new Placement(c2, o1);
    Placement p4 = new Placement(c1, o2);
    Placement p5 = new Placement(c1, 'V');
    Placement p6 = new Placement(c5, 'v');
    assertEquals(p5, p6);
    assertEquals(p1, p1);
    assertEquals(p1, p2);
    assertNotEquals(p1, p3);
    assertNotEquals(p1, p4);
    assertNotEquals(p1, c1);
  }

  @Test 
  public void test_toString() {
    char o1 = 'H';
    Placement p1 = new Placement(c1, o1);
    assertEquals("(0, 3) H", p1.toString());
  }

  @Test 
  public void test_hashCode() {
    char o1 = 'H';
    char o2 = 'V';
    Placement p1 = new Placement(c1, o1);
    Placement p2 = new Placement(c1, o1);
    Placement p3 = new Placement(c2, o1);
    Placement p4 = new Placement(c1, o2);
    assertEquals(p1.hashCode(), p2.hashCode());
    assertNotEquals(p1.hashCode(), p3.hashCode());
    assertNotEquals(p1.hashCode(), p4.hashCode());
  }
}
