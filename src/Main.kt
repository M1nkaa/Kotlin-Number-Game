import kotlin.random.Random

data class RoundResult(val attempts: Int, val won: Boolean)

data class GameStats(
    var gamesPlayed: Int = 0,
    var gamesWon: Int = 0,
    var totalAttempts: Int = 0,
    var bestScore: Int = Int.MAX_VALUE
) {
    val winRate: Int get() = if (gamesPlayed == 0) 0 else gamesWon * 100 / gamesPlayed
    val avgAttempts: String get() = if (gamesWon == 0) "—" else "%.1f".format(totalAttempts.toDouble() / gamesWon)
}

enum class Difficulty(val label: String, val range: IntRange, val maxAttempts: Int) {
    EASY("Easy",   1..50,  10),
    MEDIUM("Medium", 1..100, 7),
    HARD("Hard",  1..200, 6)
}

fun selectDifficulty(): Difficulty {
    println("Select difficulty:")
    Difficulty.entries.forEachIndexed { i, d ->
        println("  ${i + 1}. ${d.label}  (1–${d.range.last}, ${d.maxAttempts} attempts)")
    }
    while (true) {
        print("Your choice (1-3): ")
        val input = readLine()?.trim()?.toIntOrNull()
        val diff = Difficulty.entries.getOrNull((input ?: 0) - 1)
        if (diff != null) return diff
        println("Please enter 1, 2 or 3.")
    }
}

fun hint(guess: Int, secret: Int, range: IntRange): String {
    val distance = Math.abs(guess - secret)
    val span = range.last - range.first
    val direction = if (guess < secret) "↑ Too low" else "↓ Too high"
    val warmth = when {
        distance <= span / 20 -> "🔥 Burning hot!"
        distance <= span / 10 -> "♨️  Very warm"
        distance <= span / 5  -> "😐 Lukewarm"
        else                  -> "🧊 Cold"
    }
    return "$direction  —  $warmth"
}

fun playRound(difficulty: Difficulty): RoundResult {
    val secret = Random.nextInt(difficulty.range.first, difficulty.range.last + 1)
    val max = difficulty.maxAttempts
    var attempts = 0

    println("\n🎯 Guess a number between ${difficulty.range.first} and ${difficulty.range.last}.")
    println("You have $max attempts. Good luck!\n")

    while (attempts < max) {
        val remaining = max - attempts
        print("Attempt ${attempts + 1}/$max (${remaining} left): ")
        val input = readLine()?.trim()

        if (input?.lowercase() == "exit") return RoundResult(attempts, won = false)

        val guess = input?.toIntOrNull()
        if (guess == null) {
            println("Enter a valid number or 'exit'.")
            continue
        }
        if (guess !in difficulty.range) {
            println("Number must be between ${difficulty.range.first} and ${difficulty.range.last}.")
            continue
        }

        attempts++

        if (guess == secret) {
            val emoji = when {
                attempts == 1        -> "🏆 INCREDIBLE"
                attempts <= max / 2  -> "🎉 Great"
                else                 -> "✅ Got it"
            }
            println("\n$emoji! The number was $secret. You found it in $attempts attempt${if (attempts == 1) "" else "s"}!")
            return RoundResult(attempts, won = true)
        }

        println(hint(guess, secret, difficulty.range))
    }

    println("\n💀 Out of attempts! The number was $secret.")
    return RoundResult(max, won = false)
}

fun printStats(stats: GameStats) {
    println("┌─────────────────────────────┐")
    println("│         Your Stats          │")
    println("├─────────────────────────────┤")
    println("│  Games played : ${stats.gamesPlayed.toString().padEnd(12)}│")
    println("│  Win rate     : ${("${stats.winRate}%").padEnd(12)}│")
    println("│  Avg attempts : ${stats.avgAttempts.padEnd(12)}│")
    val best = if (stats.bestScore == Int.MAX_VALUE) "—" else stats.bestScore.toString()
    println("│  Best score   : ${best.padEnd(12)}│")
    println("└─────────────────────────────┘")
}

fun main() {
    println("╔══════════════════════════════╗")
    println("║     Guess the Number! 🔢     ║")
    println("╚══════════════════════════════╝\n")

    val stats = GameStats()

    while (true) {
        val difficulty = selectDifficulty()
        println()

        val result = playRound(difficulty)

        if (result.won) {
            stats.gamesWon++
            stats.totalAttempts += result.attempts
            if (result.attempts < stats.bestScore) stats.bestScore = result.attempts
        }
        stats.gamesPlayed++

        println()
        printStats(stats)
        println()

        print("Play again? (y/n): ")
        val again = readLine()?.trim()?.lowercase()
        if (again != "y" && again != "yes") break
        println()
    }

    println("\nThanks for playing! Final stats:")
    printStats(stats)
}
