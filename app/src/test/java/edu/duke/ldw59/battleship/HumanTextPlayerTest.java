package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringReader;
import java.util.HashMap;

import org.junit.jupiter.api.Test;

public class HumanTextPlayerTest {
  AbstractShipFactory<Character> f = new V2ShipFactory();

  @Test
  public void test_read_placement() throws IOException {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    HumanTextPlayer player = createHumanTextPlayer(10, 20, "B2V\nC8H\na4v\n", bytes);

    String prompt = "Please enter a location for a ship: ";
    Placement[] expected = new Placement[3];
    expected[0] = new Placement(new Coordinate("B2"), 'V');
    expected[1] = new Placement(new Coordinate("C8"), 'H');
    expected[2] = new Placement(new Coordinate("a4"), 'v');

    for (int i = 0; i < expected.length; i++) {
      Placement p = player.readPlacement(prompt);
      assertEquals(p, expected[i]); // did we get the right Placement back
      assertEquals(prompt, bytes.toString()); // should have printed prompt and newline
      bytes.reset(); // clear out bytes for next time around
    }

    assertThrows(IOException.class, () -> player.readPlacement(""));
  }

  @Test
  public void test_do_one_placement() throws IOException {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    V1ShipFactory shipFactory = new V1ShipFactory();
    HumanTextPlayer player = createHumanTextPlayer(10, 6, "A0H\n", bytes);

    player.doOnePlacement("Destroyer", (p) -> shipFactory.makeDestroyer(p));
    assertEquals("Player A, where would you like to put your Destroyer? " +
        "  0|1|2|3|4|5|6|7|8|9  \n" +
        "A d|d|d| | | | | | |  A\n" +
        "B  | | | | | | | | |  B\n" +
        "C  | | | | | | | | |  C\n" +
        "D  | | | | | | | | |  D\n" +
        "E  | | | | | | | | |  E\n" +
        "F  | | | | | | | | |  F\n" +
        "  0|1|2|3|4|5|6|7|8|9  \n", bytes.toString());

    bytes.reset();

    HumanTextPlayer p2 = createHumanTextPlayer(10, 6, "A0932\nG0H\nB0H", bytes);
    p2.doOnePlacement("Destroyer", (p) -> shipFactory.makeDestroyer(p));
    assertTrue(bytes.toString().contains("That placement is invalid: it does not have the correct format."));
    assertTrue(bytes.toString().contains("That placement is invalid: the ship goes off the bottom of the board."));
  }

  @Test
  public void test_do_placement_phase() throws IOException {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    HumanTextPlayer player = createHumanTextPlayer(10, 6, "A0V\nA1V\nA2V\nA3V\nA4V\nA5V\nA6V\nA7V\nA8V\nA9V\n", bytes);

    player.doPlacementPhase();
    String output = bytes.toString();
    String emptyBoard = "  0|1|2|3|4|5|6|7|8|9  \n" +
        "A  | | | | | | | | |  A\n" +
        "B  | | | | | | | | |  B\n" +
        "C  | | | | | | | | |  C\n" +
        "D  | | | | | | | | |  D\n" +
        "E  | | | | | | | | |  E\n" +
        "F  | | | | | | | | |  F\n" +
        "  0|1|2|3|4|5|6|7|8|9  \n";

    assertTrue(output.contains(emptyBoard));
    assertTrue(output.contains("Player A, where would you like to put your Submarine?"));
    assertTrue(output.contains("Player A, where would you like to put your Destroyer?"));
    assertTrue(output.contains("Player A, where would you like to put your Battleship?"));
    assertTrue(output.contains("Player A, where would you like to put your Carrier?"));
  }

  private HumanTextPlayer createHumanTextPlayerV2(int w, int h, String inputData, OutputStream bytes) {
    BufferedReader input = new BufferedReader(new StringReader(inputData));
    PrintStream output = new PrintStream(bytes, true);
    Board<Character> board = new BattleShipBoard<Character>(w, h, 'X');
    AbstractShipFactory<Character> shipFactory = new V2ShipFactory();
    return new HumanTextPlayer("A", board, input, output, shipFactory);
  }

  private HumanTextPlayer createHumanTextPlayer(int w, int h, String inputData, OutputStream bytes) {
    BufferedReader input = new BufferedReader(new StringReader(inputData));
    PrintStream output = new PrintStream(bytes, true);
    Board<Character> board = new BattleShipBoard<Character>(w, h, 'X');
    V1ShipFactory shipFactory = new V1ShipFactory();
    return new HumanTextPlayer("A", board, input, output, shipFactory);
  }

  @Test
  public void test_getters() {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    HumanTextPlayer p = createHumanTextPlayer(3, 4, "A0h", bytes);
    assertEquals(p.theBoard, p.getBoard());
  }

  @Test
  public void test_read_coordinate() throws IOException {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    HumanTextPlayer player = createHumanTextPlayer(10, 20, "B2", bytes);
    Coordinate c = player.readCoordinate("Please enter a coordinate: ");
    assertEquals(new Coordinate("B2"), c);
    bytes.reset();
    assertThrows(IOException.class, () -> player.readCoordinate(" "));
  }

  @Test
  public void test_check_valid_coordinate() {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    HumanTextPlayer player = createHumanTextPlayer(10, 20, "", bytes);
    HumanTextPlayer enemyPlayer = createHumanTextPlayer(10, 20, "A0", bytes);
    assertFalse(player.checkValidCoordinate(new Coordinate("Z2"), enemyPlayer.getBoard())); // out of bounds
    assertFalse(player.checkValidCoordinate(new Coordinate(1, 22), enemyPlayer.getBoard())); // out of bounds
    assertFalse(player.checkValidCoordinate(new Coordinate(1, -1), enemyPlayer.getBoard())); // out of bounds
    assertFalse(player.checkValidCoordinate(new Coordinate(-1, 1), enemyPlayer.getBoard())); // out of bounds

    /* enemyPlayer.getBoard().fireAt(new Coordinate("B2"));
    assertFalse(player.checkValidCoordinate(new Coordinate("B2"), enemyPlayer.getBoard())); // already fired at and
                                                                                            // missed

    Ship<Character> s = new RectangleShip<Character>(new Coordinate("C3"), null, 's');
    enemyPlayer.getBoard().tryAddShip(s);
    enemyPlayer.getBoard().fireAt(new Coordinate("C3"));
    assertFalse(player.checkValidCoordinate(new Coordinate("C3"), enemyPlayer.getBoard())); // already fired at and hit

    Ship<Character> s2 = new RectangleShip<Character>("submarine", new Coordinate("D4"), 'V', 2, 1, null, 's');
    player.getBoard().tryAddShip(s2);
    player.getBoard().fireAt(new Coordinate("D4"));
    assertTrue(player.checkValidCoordinate(new Coordinate("D5"), enemyPlayer.getBoard())); // occupies but not hit, so
                                                                                           // should be valid 
    
    I commented this out because this test was used for testing version 1's check valid coordinate, which also checks if the 
    coordinate has already been fired at before. However, due to the requirement changes in version 2, we now only check if
    the selected coordinate is in bounds */
  }

  @Test 
  public void test_fire() {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    HumanTextPlayer player = createHumanTextPlayer(10, 20, "", bytes);
    Ship<Character> s = new RectangleShip<>(new Coordinate("A0"), null, 's');
    player.getBoard().tryAddShip(s);
    Ship<Character> hitShip = player.fire(new Coordinate("A0"), player.getBoard());
    assertEquals(s, hitShip);
  }

  @Test 
  public void test_scan() {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    HumanTextPlayer player = createHumanTextPlayer(10, 20, "", bytes);
    Ship<Character> s = new RectangleShip<Character>(new Coordinate("A0"), null, 's');
    player.getBoard().tryAddShip(s);
    HashMap<String, Integer> detectedShips = player.scan(new Coordinate("A1"), player.getBoard());
    assertEquals(1, detectedShips.get("testship"));

    Ship<Character> s1 = f.makeBattleship(new Placement("H3R"));
    player.getBoard().tryAddShip(s1);
    HashMap<String, Integer> detectedShips2 = player.scan(new Coordinate("H3"), player.getBoard());
    assertEquals(0, detectedShips2.get("testship"));
    assertEquals(4, detectedShips2.get("Battleship"));
  }
  
  @Test 
  public void test_moveShip() {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    HumanTextPlayer player = createHumanTextPlayerV2(10, 20, "", bytes);
    Ship<Character> s = f.makeBattleship(new Placement("A0U"));
    player.getBoard().tryAddShip(s);
    String msg = player.moveShip(s, new Placement("Z2R"));
    assertTrue(msg.contains("That placement is invalid: the ship goes off the bottom of the board"));

    player.moveShip(s, new Placement("B3L"));
    assertEquals(s, player.getBoard().getShipAt(new Coordinate("B4")));

    Ship<Character> s2 = f.makeSubmarine(new Placement("A0H"));
    player.getBoard().tryAddShip(s2);
    player.moveShip(s2, new Placement("D0H"));

    Ship<Character> s3 = f.makeDestroyer(new Placement("A0H"));
    player.getBoard().tryAddShip(s3);
    msg = player.moveShip(s3, new Placement("B4H"));
    assertTrue(msg.contains("That placement is invalid: the ship overlaps another ship."));

    Ship<Character> s4 = f.makeCarrier(new Placement("A0U"));
    msg = player.getBoard().tryAddShip(s4);
    assertTrue(msg.contains("That placement is invalid: the ship overlaps another ship."));

    Ship<Character> s5 = f.makeCarrier(new Placement("E0U"));
    player.getBoard().tryAddShip(s5);
    player.moveShip(s5, new Placement("E1U"));
    assertEquals(s5, player.getBoard().getShipAt(new Coordinate("E1")));

    Ship<Character> s6 = new RectangleShip<>(new Coordinate("A9"), 'm', '*');
    player.getBoard().tryAddShip(s6);
    assertThrows(IllegalArgumentException.class, () -> player.moveShip(s6, new Placement("A0U")));
  }

  @Test 
  public void test_playOneTurn() throws IOException {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    HumanTextPlayer player = createHumanTextPlayerV2(10, 20, "F\nA0\nF\nB3\nF\nZ0\nF\nA33\nF\nA0", bytes);
    HumanTextPlayer enemy = createHumanTextPlayerV2(10, 20, "", bytes);
    Ship<Character> s = f.makeSubmarine(new Placement("A0H"));
    enemy.getBoard().tryAddShip(s);

    Ship<Character> s1 = f.makeSubmarine(new Placement("A0H"));

    player.playOneTurn(enemy.getBoard(), enemy); // Test fire and hit
    assertTrue(bytes.toString().contains("You hit a submarine!"));
    assertTrue(enemy.getBoard().getShipAt(new Coordinate("A0")).wasHitAt(new Coordinate("A0")));
    player.playOneTurn(enemy.getBoard(), enemy); // Test hit
    assertTrue(bytes.toString().contains("You missed!"));
    player.playOneTurn(enemy.getBoard(), enemy); // Test out of bounds and invalid description
    assertTrue(bytes.toString().contains("Invalid coordinate. Please try again"));
    assertTrue(bytes.toString().contains("Invalid coordinate: Coordinate description must be of length two. Current length is 3"));

    bytes.reset();
    player = createHumanTextPlayerV2(10, 20, "M\nA0\nB1H\nM\nB3\nM\nB1\nA0H\nM\nF\nA0", bytes);
    player.getBoard().tryAddShip(s1);
    player.playOneTurn(enemy.getBoard(), enemy); // Test move
    assertEquals(s1, player.getBoard().getShipAt(new Coordinate("B1")));
    player.playOneTurn(enemy.getBoard(), enemy); // Test move invalid coordinates and move again
    assertTrue(bytes.toString().contains("Selected coordinate does not have a ship. Please try again."));
    assertEquals(s1, player.getBoard().getShipAt(new Coordinate("A0")));
    player.playOneTurn(enemy.getBoard(), enemy); // Test out of moves
    assertTrue(bytes.toString().contains("You are out of Moves. Please select another action."));

    bytes.reset();
    player = createHumanTextPlayerV2(10, 20, "S\nB2\nS\nC\nF\nA0", bytes);
    player.playOneTurn(enemy.getBoard(), enemy);
    assertTrue(bytes.toString().contains("Submarines occupy 2 squares"));
    player.playOneTurn(enemy.getBoard(), enemy); // Test out of scan and invalid action
    assertTrue(bytes.toString().contains("You are out of Scans. Please select another action."));

    HumanTextPlayer p = createHumanTextPlayerV2(10, 20, "", bytes);
    HumanTextPlayer e = createHumanTextPlayerV2(10, 20, "", bytes);
    assertThrows(IOException.class, () -> p.playOneTurn(e.getBoard(), e));
  }
}
