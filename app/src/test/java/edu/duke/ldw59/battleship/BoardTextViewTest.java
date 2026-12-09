package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class BoardTextViewTest {
  @Test
  public void test_display_empty() {
    String expectedHeader = "  0|1  \n";
    String expectedBody = 
      "A  |  A\n" +
      "B  |  B\n";
    boardHelper(2, 2, expectedHeader, expectedBody, true);
    expectedHeader = "  0|1|2  \n";
    expectedBody = 
      "A  | |  A\n" +
      "B  | |  B\n";
    boardHelper(3, 2, expectedHeader, expectedBody, true);
    expectedBody =
      "A  | |  A\n" +
      "B  | |  B\n" +
      "C  | |  C\n" +
      "D  | |  D\n";
    boardHelper(3, 4, expectedHeader, expectedBody, true);
  }

  @Test 
  public void test_display_myBoard() {
    String expectedHeader = "  0|1|2|3  \n";
    String expectedBody =
      "A  |s| |  A\n" +
      "B  | | |  B\n" +
      "C  | | |  C\n";
    Coordinate c = new Coordinate("A1");
    Ship<Character> s1 = new RectangleShip<Character>(c, 's', '*');
    boardHelper(4, 3, expectedHeader, expectedBody, true, s1);
    
    Coordinate c2 = new Coordinate("C3");
    Ship<Character> s2 = new RectangleShip<Character>(c2, 's', '*');
    expectedBody =
      "A  |s| |  A\n" +
      "B  | | |  B\n" +
      "C  | | |s C\n";
    boardHelper(4, 3, expectedHeader, expectedBody, true, s1, s2);
  }

  @Test 
  public void test_display_enemy() {
    String expectedHeader = "  0|1|2|3  \n";
    String expectedBody =
      "A  | | |  A\n" +
      "B  | | |  B\n" +
      "C  | | |  C\n";
    Coordinate c1 = new Coordinate("A1");
    Ship<Character> s1 = new RectangleShip<Character>(c1, null, 's');
    boardHelper(4, 3, expectedHeader, expectedBody, false, s1);

    Coordinate c2 = new Coordinate("B3");
    Ship<Character> s2 = new RectangleShip<Character>(c2, null, 's');
    boardHelper(4, 3, expectedHeader, expectedBody, false, s1, s2);
  }

  @Test
  public void test_display_myBoardWithEnemy() {
    String expectedHeader = "     My Board                 Enemy Board\n";
    String expectedBody =
      "  0|1|2|3                    0|1|2|3  \n" +
      "A  |s| |  A                A  | | |  A\n" +
      "B  | | |  B                B  | | |  B\n" +
      "C  | | |  C                C  | | |  C\n" +
      "  0|1|2|3                    0|1|2|3  \n";
    Coordinate c1 = new Coordinate("A1");
    Ship<Character> s1 = new RectangleShip<Character>(c1, 's', 's');
    Coordinate c2 = new Coordinate("C3");
    Ship<Character> s2 = new RectangleShip<Character>(c2, null, 's');
    Board<Character> b1 = new BattleShipBoard<Character>(4, 3, 'X');
    b1.tryAddShip(s1);
    Board<Character> enemyBoard = new BattleShipBoard<Character>(4, 3, 'X');
    enemyBoard.tryAddShip(s2);
    BoardTextView view1 = new BoardTextView(b1);
    BoardTextView view2 = new BoardTextView(enemyBoard);
    assertEquals(expectedHeader + expectedBody, view1.displayMyBoardWithEnemyNextToIt(view2, "My Board", "Enemy Board"));
    enemyBoard.fireAt(new Coordinate("C2"));
    expectedBody = 
      "  0|1|2|3                    0|1|2|3  \n" +
      "A  |s| |  A                A  | | |  A\n" +
      "B  | | |  B                B  | | |  B\n" +
      "C  | | |  C                C  | |X|  C\n" +
      "  0|1|2|3                    0|1|2|3  \n";    
    assertEquals(expectedHeader + expectedBody, view1.displayMyBoardWithEnemyNextToIt(view2, "My Board", "Enemy Board"));
  }

  @SafeVarargs
  private void boardHelper(int w, int h, String expectedHeader, String expectedBody, boolean myShip, Ship<Character>... ships) {
    Board<Character> b1 = new BattleShipBoard<Character>(w, h, 'X');
    for (Ship<Character> s : ships) {
      b1.tryAddShip(s);
    }
    BoardTextView view = new BoardTextView(b1);
    assertEquals(expectedHeader, view.makeHeader());
    if (myShip) {
      assertEquals(expectedBody, view.makeBody((c) -> b1.whatIsAtForSelf(c)));
    }
    else {
      assertEquals(expectedBody, view.makeBody((c) -> b1.whatIsAtForEnemy(c)));
    }
    String expected =
      expectedHeader +
      expectedBody +
      expectedHeader;
    if (myShip) {
      assertEquals(expected, view.displayMyOwnBoard());
    }
    else {
      assertEquals(expected, view.displayEnemyBoard());
    }
  }

  @Test
  public void test_constructor() {
    assertThrows(IllegalArgumentException.class, () -> {
      Board<Character> b1 = new BattleShipBoard<Character>(11, 20, 'X');
      BoardTextView view = new BoardTextView(b1);
    });
    assertThrows(IllegalArgumentException.class, () -> {
      Board<Character> b1 = new BattleShipBoard<Character>(9, 30, 'X');
      BoardTextView view = new BoardTextView(b1);
    });   
  }

}
