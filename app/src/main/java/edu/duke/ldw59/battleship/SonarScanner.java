package edu.duke.ldw59.battleship;

import java.util.HashMap;

public class SonarScanner<T> {
    /**
     * Scans the area around the given coordinate on the enemy board and counts the number of squares occupied by each type of ship within a radius of 3.
     * @param where the center coordinate of the scan area, where the sonar is activated
     * @param enemyBoard the board of the enemy, which contains the ships and their positions to be scanned
     * @return a HashMap where the keys are ship names and the values are the counts of how many squares occupied by that ship type were detected within the scan area
     */
    public HashMap<String, Integer> scan(Coordinate where, Board<T> enemyBoard) {
        HashMap<String, Integer> detectedShips = initializeDetectionMap(enemyBoard);

        int radius = 3;
        int centerRow = where.getRow();
        int centerCol = where.getColumn();
        for (int r = -radius; r <= radius; r++) {
            int columnRange = radius - Math.abs(r);
            int targetRow = centerRow + r;
            if (targetRow < 0 || targetRow >= enemyBoard.getHeight()) {
                continue;
            }
            for (int c = -columnRange; c <= columnRange; c++) {
                int targetCol = centerCol + c;
                if (targetCol < 0 || targetCol >= enemyBoard.getWidth()) {
                    continue;
                }
                Coordinate target = new Coordinate(targetRow, targetCol);

                Ship<T> ship = enemyBoard.getShipAt(target);
                if (ship != null) {
                    detectedShips.put(ship.getName(), detectedShips.getOrDefault(ship.getName(), 0) + 1);
                }
            }
        }

        return detectedShips;
    }

    /**
     * Initializes the detection map with all ship names from the enemy board, setting their counts to 0.
     * @param enemyBoard the board of the enemy, used to retrieve the ships and their names
     * @return a HashMap where the keys are ship names and the values are initialized to 0, indicating no detections yet
     */
    private HashMap<String, Integer> initializeDetectionMap(Board<T> enemyBoard) {
        HashMap<String, Integer> detectedShips = new HashMap<>();

        for (Ship<T> ship : enemyBoard.getShips()) {
            detectedShips.put(ship.getName(), 0);
        }
        
        return detectedShips;
    }
    
}
