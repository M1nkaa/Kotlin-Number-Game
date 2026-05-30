# kotlin-number-game

A console number-guessing game with difficulty levels, hot/cold hints, and per-session statistics.

## Features

- Three difficulty levels: Easy (1–50, 10 attempts), Medium (1–100, 7), Hard (1–200, 6)
- Hot/cold hints after every wrong guess (`🔥 Burning hot!`, `♨️ Very warm`, `🧊 Cold`)
- Directional hints: `↑ Too low` / `↓ Too high`
- Special message for a 1-attempt win
- Per-session stats: games played, win rate, average attempts, best score
- Type `exit` at any time to abandon the round

## Sample session

```
Select difficulty:
  1. Easy    (1–50,  10 attempts)
  2. Medium  (1–100, 7 attempts)
  3. Hard    (1–200, 6 attempts)
Your choice (1-3): 2

🎯 Guess a number between 1 and 100.
You have 7 attempts. Good luck!

Attempt 1/7 (7 left): 50
↑ Too low  —  🧊 Cold

Attempt 2/7 (6 left): 75
↓ Too high  —  ♨️  Very warm

Attempt 3/7 (5 left): 70
↑ Too low  —  🔥 Burning hot!

Attempt 4/7 (4 left): 72
🎉 Great! The number was 72. You found it in 4 attempts!

┌─────────────────────────────┐
│         Your Stats          │
├─────────────────────────────┤
│  Games played : 1           │
│  Win rate     : 100%        │
│  Avg attempts : 4.0         │
│  Best score   : 4           │
└─────────────────────────────┘
```

## How to run

**Requirements:** JDK 17+, Kotlin compiler (`kotlinc`)

```bash
# Compile
kotlinc src/main/kotlin/Main.kt -include-runtime -d number-game.jar

# Run
java -jar number-game.jar
```

## Concepts practiced

- `enum class` with properties (`Difficulty`)
- `data class` for structured state (`GameStats`, `RoundResult`)
- `kotlin.random.Random`
- `when` expression with range conditions
- Extension properties (`val winRate`, `val avgAttempts`)
- `Int.MAX_VALUE` as sentinel value
- Null-safe input parsing with `toIntOrNull()`
- `padEnd()` for aligned console output
- `forEachIndexed` and `getOrNull`
