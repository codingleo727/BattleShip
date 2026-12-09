# Battleship

A Java console implementation of Battleship. Two players place their fleets, then take turns firing, moving ships, or using sonar until one fleet is sunk. Each player can be human or computer, supporting human vs. human, human vs. computer, and computer vs. computer games.

## Requirements

- JDK 21, matching the project's Java toolchain configuration.
- Internet access on the first build to download Gradle and dependencies.

The repository includes the Gradle 8.12 wrapper, so a separate Gradle installation is unnecessary. The build also configures automatic Java toolchain provisioning through Foojay.

## Build and run

Run these commands from the repository root. On Linux or macOS, invoke the wrapper with `bash` because the checked-in script is not executable:

```sh
bash gradlew build
bash gradlew --console=plain :app:run
```

On Windows:

```powershell
.\gradlew.bat build
.\gradlew.bat --console=plain :app:run
```

At startup, enter a name and select `H` (human) or `C` (computer) for each player. Human players share the same terminal and enter commands when prompted. Computer players place their ships and take turns automatically.

## How to play

Each player has a board with 20 rows (`A`–`T`) and 10 columns (`0`–`9`). Coordinates use the row letter followed by the column number, such as `A0` or `T9`.

### Place your fleet

The application uses `V2ShipFactory`, with the following fleet for each player:

| Ship | Count | Squares per ship | Orientations |
| --- | --- | --- | --- |
| Submarine | 2 | 2 | `H`, `V` |
| Destroyer | 3 | 3 | `H`, `V` |
| Battleship | 3 | 4 | `U`, `R`, `D`, `L` |
| Carrier | 2 | 7 | `U`, `R`, `D`, `L` |

Enter the coordinate of the upper-left corner of the ship's bounding box followed by its orientation, without spaces. For example, `A0H` places a submarine or destroyer horizontally; `D3U` places a battleship or carrier facing up. Ships must fit within the board and cannot overlap.

Submarines and destroyers are straight ships. Battleships and carriers use the patterns below in the `U` orientation (`.` denotes an empty square); `R`, `D`, and `L` rotate the pattern clockwise by 90, 180, and 270 degrees.

```text
Battleship    Carrier
.b.           c.
bbb           c.
              cc
              cc
              .c
```

### Take turns

Choose one action per turn:

| Command | Action |
| --- | --- |
| `F` | Fire at an enemy coordinate, such as `B4`. The game reports a hit or miss. |
| `M` | Select one of your ships by an occupied coordinate, then enter its new placement. Each player starts with two moves. |
| `S` | Enter a coordinate to scan a diamond-shaped area extending three squares from its center. Sonar reports the number of occupied squares by ship type. Each player starts with one scan. |

The first player to sink every ship in the opposing fleet wins.

Computer players use a fixed random seed (`42`), making their behavior repeatable for testing.

## Tests

Run the JUnit 5 test suite:

```sh
bash gradlew :app:test
```

The HTML test report is generated at `app/build/reports/tests/test/index.html`. Tests cover coordinates, placement rules, ship shapes and rotation, board rendering, firing, movement, sonar, and player behavior. Full-game tests compare human vs. human and computer vs. computer sessions against saved input/output fixtures.

To run the computer vs. computer fixture as a demo:

```sh
bash gradlew --console=plain :app:run < app/src/test/resources/cVcInput.txt
```

The root build also configures OpenClover for coverage instrumentation.

## Project structure

```text
app/
  build.gradle                  Application, Java toolchain, and test configuration
  src/main/java/edu/duke/ldw59/battleship/
                                Game implementation
  src/test/java/edu/duke/ldw59/battleship/
                                JUnit tests
  src/test/resources/            Full-game input/output fixtures
gradle/                         Gradle wrapper and dependency version catalog
build.gradle                    Shared build and OpenClover configuration
settings.gradle                 Project modules and toolchain provisioning
```

The game separates board and ship logic from terminal interaction. `App` coordinates setup and turns; `BattleShipBoard` manages placement, attacks, and victory checks; `HumanTextPlayer` and `ComputerTextPlayer` implement player interactions. `BoardTextView` renders the boards, and `SonarScanner` handles scans. Both the original rectangular `V1ShipFactory` and the patterned `V2ShipFactory` are included; the application starts with V2.
