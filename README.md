# Memory Game - Android App

**Course:** Programming Mobile Devices
**Faculty:** CST, SEE University  
**Semester:** 4th Semester (2023/2024)

## About the Project

The game is pretty straightforward - it's a classic memory card matching game where two players take turns flipping cards to find matching pairs. I implemented three difficulty levels (Easy, Medium, and Hard) with different grid sizes. The project taught me a lot about Android development, especially working with activities, animations, and SQLite databases.

## Features

- **Three Difficulty Levels**: Easy (3x4 grid), Medium (4x4 grid), and Hard (4x5 grid)
- **Two Player Mode**: Players take turns trying to match pairs
- **Score Tracking**: Uses SQLite to save high scores for both players
- **Flip Animations**: Added card flip animations to make it feel more realistic
- **Sound Effects**: Card flip sound when you tap a card
- **Help Menu**: Simple rules screen to explain how to play

## How It Works

The game logic is based on comparing card values. Each card has a unique ID, and there are two copies of each card in the deck. When a player flips two cards, the app checks if they match. If they do, the player gets a point and goes again. If not, it switches to the other player's turn.

I used a HashMap to map card IDs to their drawable resources, which made it easier to manage the different card images. The cards get shuffled at the start of each game using `Collections.shuffle()`.

## Technical Stuff

- **Language**: Java
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34
- **Database**: SQLite for storing high scores
- **Key Components**:
  - `MainActivity` - Main menu where you select difficulty
  - `ActivityMainEasy/Medium/Hard` - The actual game screens
  - `ScoreDatabaseHelper` - Handles database operations
  - `SoundManager` - Manages sound effects using SoundPool
  - `RulesActivity` - Shows game rules

## What I Learned

This was my first real Android app with a database, so I learned a lot about:
- Using SQLite in Android
- Creating smooth animations with ObjectAnimator
- Managing multiple activities and passing data between them
- Working with SoundPool for audio effects
- Handling UI updates based on game state
- Using handlers to delay operations (like flipping cards back)

The hardest part was getting the flip animation to work properly and making sure players couldn't click on cards that were already matched or while cards were being compared.

## Installation

Just clone the repo and open it in Android Studio. Make sure you have the Android SDK installed. The app should build without any issues since all dependencies are in the gradle files.

```
git clone <repository-url>
```

Then just run it on an emulator or physical device.

## Future Improvements

If I had more time, I would add:
- Single player mode with a timer
- More themes/card designs
- Sound toggle option
- Difficulty-specific high scores instead of just player-based ones
- Maybe some achievements or streak tracking

## License

This project was created for educational purposes as part of university coursework.

