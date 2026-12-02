# 15from3 — Java Console Card Game

A multi-player, object-oriented **Java** console card game (**15from3**) built for Software Engineering coursework, supporting human and computer players, multi-round play, card replacement, and file-backed high-score tracking.

---

## 1. Project Overview & Problem Solved

Located in `Card Game/`, **15from3** models a complete turn-based CLI card game using clean object-oriented classes—separating deck shuffling/dealing, card entities, player hands, automated computer turns, round score calculation, and persistent high scores.

---

## 2. Verified Features

Based strictly on the Java source files inside `Card Game/`:

- **Configurable Multi-Player & Multi-Round Sessions (`Main.java`):**
  - Supports **1–6 players** and **1–5 rounds** via console input (`Scanner`).
  - Automatically instantiates a **`ComputerPlayer`** when a player name equals `"Computer"` (case-insensitive), or a standard **`Player`** otherwise.
- **Turn-Based Card Replacement (`Game.java`, `Deck.java`, `Card.java`):**
  - Deals a hand to each player from a `Deck`.
  - Prompts players to select 2 or more cards by index (`0–4`) to discard and draws replacement cards from the deck.
- **Scoring & Persistent High Scores (`Score.java`, `HighScore.java`):**
  - Computes round scores via `Score.calculate(player.getHand())` and accumulates total player scores.
  - Displays final standings and persisted high scores backed by `high_scores.txt`.

---

## 3. Technology Stack

| Component | Technology |
| :--- | :--- |
| **Language** | Java (Standard Edition CLI, `java.util`, `java.io`) |
| **Persistence** | Local text file (`high_scores.txt`) |

---

## 4. Architecture & Directory Structure

```text
githello/
├── Card Game/
│   ├── Main.java              # CLI entry point (player count, rounds, game launch)
│   ├── Game.java              # Round loop, card removal/dealing, score tallying
│   ├── Deck.java              # Deck creation, shuffling, and dealing
│   ├── Card.java              # Playing card model
│   ├── Player.java            # Base player hand & score state
│   ├── ComputerPlayer.java    # Automated computer player subclass
│   ├── Score.java             # Hand score calculation logic
│   ├── HighScore.java         # High score persistence & display
│   └── high_scores.txt        # Stored high scores file
└── README.md
```

*(Note: Pre-compiled `.class` bytecode files are currently tracked in `Card Game/`.)*

---

## 5. Prerequisites & Installation

- **Java Development Kit (JDK)** (JDK 8 or newer)

```bash
git clone https://github.com/SheikhMahin/githello.git
cd githello
```

---

## 6. Configuration & Environment Setup

No environment variables or external services are required. High scores are read from and written to `Card Game/high_scores.txt`.

---

## 7. Running the Project

```bash
cd "Card Game"
javac *.java
java Main
```

---

## 8. Visual Previews

Terminal/console output only — no GUI screenshots are included in this repository.

---

## 9. Roadmap / Planned Enhancements

*The items below are cleanup and future improvement ideas not yet implemented:*

- Add a `.gitignore` excluding `*.class` files and untrack compiled bytecode from version control.
- Add input bounds validation for non-integer inputs and card index ranges.
- Add JUnit tests for `Score.calculate()` and `Deck` dealing edge cases.

---

## 10. License

No license file is currently included in this repository.
