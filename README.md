# Malik's TETRIS

A Java-based Tetris game implementation with background music and sound effects.

## Features

- Classic Tetris gameplay
- Background music (piano_background.wav)
- Sound effects for game events (rotation, line clearing, game over)
- Pause functionality (SPACE key)
- Score tracking and level progression
- Line clearing with visual effects
- Game over detection

## Controls

- **W / UP Arrow**: Rotate piece
- **A / LEFT Arrow**: Move piece left  
- **S / DOWN Arrow**: Move piece down faster
- **D / RIGHT Arrow**: Move piece right
- **SPACE**: Pause/Unpause game

## How to Run

1. Make sure you have Java installed
2. Compile the project:
   ```
   javac main/*.java mino/*.java
   ```
3. Run the game:
   ```
   java main.Main
   ```

## Project Structure

- `main/` - Main game classes (GamePanel, PlayManager, KeyBinds, Sound)
- `mino/` - Tetris piece classes (Block, Mino, and all piece types)
- Audio files - Background music and sound effects in WAV format

## Requirements

- Java 8 or higher
- Audio files in WAV format (MP3 not supported by default Java audio)

## Author

Created by Malik