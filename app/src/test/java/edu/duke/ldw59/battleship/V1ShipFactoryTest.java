package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class V1ShipFactoryTest {
  @Test
  public void test_createShip() {
    V1ShipFactory factory = new V1ShipFactory();

    Ship<Character> s1 = factory.makeSubmarine(new Placement("A0H"));
    checkShip(s1, "Submarine", 's', new Coordinate("A0"), new Coordinate("A1"));

    Ship<Character> s2 = factory.makeDestroyer(new Placement("B0V"));
    checkShip(s2, "Destroyer", 'd', new Coordinate("B0"), new Coordinate("C0"), new Coordinate("D0"));

    Ship<Character> s3 = factory.makeBattleship(new Placement("C1H"));
    checkShip(s3, "Battleship", 'b', new Coordinate("C1"), new Coordinate("C2"), new Coordinate("C3"), new Coordinate("C4"));

    Ship<Character> s4 = factory.makeCarrier(new Placement("D2V"));
    checkShip(s4, "Carrier", 'c', new Coordinate("D2"), new Coordinate("E2"), new Coordinate("F2"), new Coordinate("G2"), new Coordinate("H2"), new Coordinate("I2"));
  
    assertThrows(IllegalArgumentException.class, () -> factory.makeSubmarine(new Placement("A0X")));
  }

  private void checkShip(Ship<Character> testShip, String expectedName, char expectedLetter, Coordinate... expectedLocs) {
    for (Coordinate c : expectedLocs) {
      assertTrue(testShip.occupiesCoordinates(c));
    }
  }
}
