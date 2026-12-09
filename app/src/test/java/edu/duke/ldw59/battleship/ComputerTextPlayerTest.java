package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.Test;

public class ComputerTextPlayerTest {
  @Test
  public void test_doPlacementPhase() {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    ComputerTextPlayer player = createComputerTextPlayer(10, 20, bytes);
    ComputerTextPlayer enemy = createComputerTextPlayer(10, 20, bytes);
    player.doPlacementPhase();
    enemy.doPlacementPhase();
    assertEquals(10, player.getBoard().getShips().size());
    for (int i = 0; i < 100; i++) {
      player.playOneTurn(enemy.getBoard(), enemy);
    }
    assertTrue(bytes.toString().contains("Player B used a special action!"));
    assertTrue(bytes.toString().contains("Player B used a special action!"));
    assertTrue(bytes.toString().contains("Player B hit a"));
    assertTrue(bytes.toString().contains("Player B missed!"));
  }

  private ComputerTextPlayer createComputerTextPlayer(int width, int height, ByteArrayOutputStream bytes) {
    Board<Character> board = new BattleShipBoard<>(width, height, 'X');
    PrintStream out = new PrintStream(bytes);
    AbstractShipFactory<Character> shipFactory = new V2ShipFactory();
    return new ComputerTextPlayer("B", board, out, shipFactory);
  }

  @Test 
  public void test_throws() {
    ByteArrayOutputStream bytes = new ByteArrayOutputStream();
    ComputerTextPlayer player = createComputerTextPlayer(1, 1, bytes);
    assertThrows(IllegalStateException.class, () -> player.doPlacementPhase());
  }
}
