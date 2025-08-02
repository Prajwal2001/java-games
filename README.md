# Java Board Game Framework

This project is a modular Java framework for board games, with a focus on extensibility and clean architecture. It includes a sample implementation of the classic Snake and Ladder game.

## Features
- **Modular Design:** Easily extend or add new board games.
- **Command-Line Interface:** User input is handled via a robust CLI system.
- **Custom Exception Handling:** Centralized error management for CLI operations.
- **Logging:** Simple logging utility for debugging and information.
- **Object-Oriented:** Clear separation of concerns (game logic, moves, players, positions, etc.).

## Project Structure
```
com.subex
│
├── Main.java                  # Entry point
├── cli/                      # CLI utilities
│   ├── CLIException.java
│   ├── input/
│   │   ├── CommandLineInput.java
│   │   └── InputType.java
│   └── log/
│       └── Log.java
├── game/                     # Game logic
│   ├── BoardGame.java
│   ├── move/
│   │   ├── Move.java
│   │   └── snakenladder/
│   │       └── SnakeNLadderMove.java
│   ├── objects/
│   │   ├── Dice.java
│   │   └── snakenladder/
│   │       ├── Ladder.java
│   │       └── Snake.java
│   ├── player/
│   │   ├── Player.java
│   │   └── snakenladder/
│   │       └── SnakeNLadderPlayer.java
│   ├── position/
│   │   ├── Position.java
│   │   └── snakenladder/
│   │       └── SnakeNLadderPosition.java
│   └── snakenladder/
│       └── SnakeNLadderGame.java
```

## Getting Started

### Prerequisites
- Java 8 or higher
- Maven (for build and dependency management)

### Build & Run
1. **Clone the repository:**
   ```sh
   git clone <repo-url>
   cd java-games
   ```
2. **Build the project:**
   ```sh
   mvn clean install
   ```
3. **Run the application:**
   ```sh
   mvn exec:java -Dexec.mainClass="com.subex.Main"
   ```

### Running Tests
```sh
mvn test
```

## Extending the Framework
- To add a new game, implement the `BoardGame` interface and provide custom logic for moves, players, and positions.
- Use the CLI utilities for user input and error handling.

## License
This project is licensed under the MIT License.

