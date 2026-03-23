# Tic Tac Toe — LLD Practice

A clean Java implementation of Tic Tac Toe
demonstrating Low Level Design principles.

## Design
```
Main
 └── GameController     — controls game loop, handles I/O
      └── Game          — core game logic, win/draw detection
           ├── Board    — grid state management
           │    └── Cell — individual cell state
           ├── Player   — player identity and symbol
           ├── Symbol   — X, O, EMPTY (enum)
           └── GameStatus — NOT_STARTED, IN_PROGRESS, ENDED (enum)
```

## Key design decisions

- **Separation of concerns**: Game logic lives in Game,
  I/O lives in GameController — neither knows about the other's internals
- **Enums over strings**: Symbol and GameStatus use enums —
  type-safe, no magic strings
- **Extensible board**: Board size is configurable —
  works for 3×3, 5×5, or any n×n grid
- **Single responsibility**: each class has one job

## How to run
```bash
git clone https://github.com/krdiptesh-coder/tic-tac-toe
cd tic-tac-toe
javac src/org/TicTacToe/src/*.java
java org.TicTacToe.src.Main
```

## What I would add next

- Support for more than 2 players
- AI opponent (minimax algorithm)
- JUnit tests for win/draw detection
- Web API layer using Spring Boot
