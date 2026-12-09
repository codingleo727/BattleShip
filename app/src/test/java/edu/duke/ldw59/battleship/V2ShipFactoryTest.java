package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class V2ShipFactoryTest {
  @Test
  public void test_createShip() {
    V2ShipFactory factory = new V2ShipFactory();

    Ship<Character> s1 = factory.makeSubmarine(new Placement("A0H"));
    checkShip(s1, "Submarine", 's', new Coordinate("A0"), new Coordinate("A1"));

    Ship<Character> s2 = factory.makeDestroyer(new Placement("B0V"));
    checkShip(s2, "Destroyer", 'd', new Coordinate("B0"), new Coordinate("C0"), new Coordinate("D0"));

    Ship<Character> s3 = factory.makeBattleship(new Placement("B1U"));
    checkShip(s3, "Battleship", 'b', new Coordinate("B2"), new Coordinate("C1"), new Coordinate("C2"), new Coordinate("C3"));

    Ship<Character> s4 = factory.makeCarrier(new Placement("B1R"));
    checkShip(s4, "Carrier", 'c', new Coordinate("B5"), new Coordinate("B4"), new Coordinate("B3"), new Coordinate("B2"), new Coordinate("C3"), new Coordinate("C2"), new Coordinate("C1"));
  
    Ship<Character> s5 = factory.makeBattleship(new Placement("B1D"));
    checkShip(s5, "Battleship", 'b', new Coordinate("B1"), new Coordinate("B2"), new Coordinate("B3"), new Coordinate("C2"));

    Ship<Character> s6 = factory.makeBattleship(new Placement("B1L"));
    checkShip(s6, "Battleship", 'b', new Coordinate("C1"), new Coordinate("C2"), new Coordinate("D2"), new Coordinate("B2"));
    
    assertThrows(IllegalArgumentException.class, () -> factory.makeSubmarine(new Placement("A0X")));
    assertThrows(IllegalArgumentException.class, () -> factory.makeCarrier(new Placement("A0X")));
  }

  private void checkShip(Ship<Character> testShip, String expectedName, char expectedLetter, Coordinate... expectedLocs) {
    for (Coordinate c : expectedLocs) {
      assertTrue(testShip.occupiesCoordinates(c));
    }
  }
}
