package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class BattleShipBoardTest {
  @Test
  public void test_width_and_height() {
    Board<Character> board = new BattleShipBoard<Character>(10, 20, 'X');
    assertEquals(10, board.getWidth());
    assertEquals(20, board.getHeight());
  }

  @Test
  public void test_invalid_dimensions() { 
    assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(10, 0, 'X'));
    assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(0, 20, 'X'));
    assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(10, -5, 'X'));
    assertThrows(IllegalArgumentException.class, () -> new BattleShipBoard<Character>(-8, 20, 'X'));
  }

  @Test
  public void test_tryAddShip_and_whatIsAt() {
    Board<Character> board = new BattleShipBoard<Character>(10, 20, 'X');
    Character[][] expected = new Character[20][10];
    checkWhatIsAtBoard(board, expected, true);
    Coordinate c = new Coordinate(1, 1);
    Ship<Character> s1 = new RectangleShip<Character>(c, 's', '*');
    assertEquals(null, board.tryAddShip(s1));
    expected[1][1] = 's';
    checkWhatIsAtBoard(board, expected, true);

    Board<Character> enemyBoard = new BattleShipBoard<Character>(10, 20, 'X');
    assertEquals(null, enemyBoard.tryAddShip(s1));
    expected[1][1] = null;
    checkWhatIsAtBoard(enemyBoard, expected, false);
    assertSame(s1, enemyBoard.fireAt(c));
    expected[1][1] = 's';
    checkWhatIsAtBoard(enemyBoard, expected, false);
  }

  private <T> void checkWhatIsAtBoard(Board<T> b, T[][] expected, boolean myShip) {
    for (int r = 0; r < b.getHeight(); r++) {
      for (int c = 0; c < b.getWidth(); c++) {
        Coordinate where = new Coordinate(r, c);
        if (myShip) {
          assertEquals(expected[r][c], b.whatIsAtForSelf(where));
        } else {
          assertEquals(expected[r][c], b.whatIsAtForEnemy(where));
        }
      }
    }
  }

  @Test 
  public void test_tryAddShip_collision_and_outOfBounds() {
    Board<Character> board = new BattleShipBoard<Character>(10, 20, 'X');
    AbstractShipFactory<Character> f = new V1ShipFactory();
    Ship<Character> s1 = f.makeSubmarine(new Placement("A0V"));
    Ship<Character> s2 = f.makeSubmarine(new Placement("A0H"));
    Ship<Character> s3 = f.makeSubmarine(new Placement("Z0H"));
    assertEquals(null, board.tryAddShip(s1));
    assertEquals("That placement is invalid: the ship overlaps another ship.", board.tryAddShip(s2));
    assertEquals("That placement is invalid: the ship goes off the bottom of the board.", board.tryAddShip(s3));
    Character[][] expected = new Character[20][10];
    expected[0][0] = 's';
    expected[1][0] = 's';
    checkWhatIsAtBoard(board, expected, true);
  }

  @Test 
  public void test_fireAt() {
    Board<Character> board = new BattleShipBoard<Character>(10, 20, 'X');
    AbstractShipFactory<Character> f = new V1ShipFactory();
    Ship<Character> s1 = f.makeSubmarine(new Placement("A0V"));
    Ship<Character> s2 = f.makeSubmarine(new Placement("C0V"));
    assertSame(null, board.tryAddShip(s1));
    assertSame(null, board.tryAddShip(s2));
    assertSame(s1, board.fireAt(new Coordinate(0, 0)));
    assertFalse(s1.isSunk());
    assertSame(s1, board.fireAt(new Coordinate(1, 0)));
    assertTrue(s1.isSunk());
    assertFalse(board.allShipsSunk());
    assertSame(s2, board.fireAt(new Coordinate(2, 0)));
    assertFalse(s2.isSunk());
    assertSame(s2, board.fireAt(new Coordinate(3, 0)));
    assertTrue(s2.isSunk());
    assertSame(null, board.fireAt(new Coordinate(4, 0)));
    assertTrue(board.allShipsSunk());
  }

  @Test 
  public void test_getShip() {
    AbstractShipFactory<Character> f = new V2ShipFactory();
    Ship<Character> s1 = f.makeSubmarine(new Placement("A0V"));
    Board<Character> board = new BattleShipBoard<Character>(10, 20, 'X');
    board.tryAddShip(s1);
    assertEquals(s1, board.getShipAt(new Coordinate("A0")));
    assertEquals(null, board.getShipAt(new Coordinate("C0")));
  }
}
