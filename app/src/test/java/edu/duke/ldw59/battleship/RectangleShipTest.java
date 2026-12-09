package edu.duke.ldw59.battleship;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;

import org.junit.jupiter.api.Test;

public class RectangleShipTest {
    @Test 
    public void test_makeCoords() {
        Coordinate c1 = new Coordinate(1, 2);
        Coordinate c2 = new Coordinate(2, 2);
        Coordinate c3 = new Coordinate(3, 2);
        HashSet<Coordinate> test = new HashSet<>();
        test.add(c1);
        test.add(c2);
        test.add(c3);
        assertEquals(test, RectangleShip.makeCoords(c1, 1, 3));
        HashSet<Coordinate> test2 = new HashSet<>();
        test2.add(c1);
        assertEquals(test2, RectangleShip.makeCoords(c1, 1, 1));
        Coordinate c4 = new Coordinate(1, 1);
        Coordinate c5 = new Coordinate(2, 1);
        Coordinate c6 = new Coordinate(2, 2);
        HashSet<Coordinate> test3 = new HashSet<>();
        test3.add(c1);
        test3.add(c4);
        test3.add(c5);
        test3.add(c6);
        assertEquals(test3, RectangleShip.makeCoords(c4, 2, 2));
    }

    @Test 
    public void test_constructor() {
        Coordinate c1 = new Coordinate(1, 2);
        Ship<Character> ship = new RectangleShip<Character>("submarine", c1, 'V', 1, 3, 's', '*');
        assertTrue(ship.occupiesCoordinates(new Coordinate(1, 2)));
        assertTrue(ship.occupiesCoordinates(new Coordinate(2, 2)));
        assertTrue(ship.occupiesCoordinates(new Coordinate(3, 2)));
        assertFalse(ship.occupiesCoordinates(new Coordinate(4, 2)));
    }

    @Test 
    public void test_hit_functionality() {
        Coordinate c1 = new Coordinate(1, 2);
        Coordinate c2 = new Coordinate(3, 2);
        Ship<Character> ship = new RectangleShip<Character>("submarine", c1, 'V', 1, 3, 's', '*');
        assertFalse(ship.isSunk());
        assertFalse(ship.wasHitAt(new Coordinate(1, 2)));
        ship.recordHitAt(new Coordinate(1, 2));
        assertFalse(ship.isSunk());
        assertTrue(ship.wasHitAt(new Coordinate(1, 2)));
        ship.recordHitAt(new Coordinate(2, 2));
        assertFalse(ship.isSunk());
        assertTrue(ship.wasHitAt(new Coordinate(2, 2)));
        assertEquals('s', ship.getDisplayInfoAt(c2, true));
        assertEquals(null, ship.getDisplayInfoAt(c2, false));
        ship.recordHitAt(new Coordinate(3, 2));
        assertTrue(ship.isSunk());
        assertEquals('*', ship.getDisplayInfoAt(c1, true));
        assertThrows(IllegalArgumentException.class, () -> ship.getDisplayInfoAt(new Coordinate(4, 2), true));

        Coordinate c3 = new Coordinate(5, 3);
        assertThrows(IllegalArgumentException.class, () -> ship.recordHitAt(c3));
        assertThrows(IllegalArgumentException.class, () -> ship.wasHitAt(c3));
    }

    @Test 
    public void test_getName() {
        Coordinate c1 = new Coordinate(1, 2);
        Ship<Character> ship = new RectangleShip<Character>("submarine", c1, 'V', 1, 3, 's', '*');
        assertEquals("submarine", ship.getName());
    }

    @Test 
    public void test_getCoordinates_and_moveTo() {
        Coordinate c1 = new Coordinate(1, 2);
        Coordinate c2 = new Coordinate(2, 2);
        Coordinate c3 = new Coordinate(3, 2);
        HashSet<Coordinate> test = new HashSet<>();
        test.add(c1);
        test.add(c2);
        test.add(c3);
        Ship<Character> ship = new RectangleShip<Character>("submarine", c1, 'V', 1, 3, 's', '*');
        HashSet<Coordinate> shipCoords = new HashSet<>();
        for (Coordinate c : ship.getCoordinates()) {
            shipCoords.add(c);
        }
        assertEquals(test, shipCoords);
        assertFalse(ship.wasHitAt(c2));
        ship.recordHitAt(c2);

        ship.moveTo(new Placement("C2V"));
        Coordinate c4 = new Coordinate(2, 2);
        Coordinate c5 = new Coordinate(3, 2);
        Coordinate c6 = new Coordinate(4, 2);
        HashSet<Coordinate> test2 = new HashSet<>();
        test2.add(c4);
        test2.add(c5);
        test2.add(c6);
        HashSet<Coordinate> shipCoords2 = new HashSet<>();
        for (Coordinate c : ship.getCoordinates()) {
            shipCoords2.add(c);
        }
        assertEquals(test2, shipCoords2);
        assertTrue(ship.wasHitAt(c5));

        ship.moveTo(new Placement("C2H"));
        Coordinate c7 = new Coordinate(2, 2);
        Coordinate c8 = new Coordinate(2, 3);
        Coordinate c9 = new Coordinate(2, 4);
        HashSet<Coordinate> test3 = new HashSet<>();
        test3.add(c7);
        test3.add(c8);
        test3.add(c9);
        HashSet<Coordinate> shipCoords3 = new HashSet<>();
        for (Coordinate c : ship.getCoordinates()) {
            shipCoords3.add(c);
        }
        assertEquals(test3, shipCoords3);
        assertTrue(ship.wasHitAt(c8));
    }
}
