
# Blackjack Score Tracker

A Java command-line application that tracks blackjack scores for multiple players. It records the result of each hand, maintains running totals, and allows users to save and resume sessions using CSV files.

Developed by Aarav Bora as a CS 193 final project at Purdue University.

## Problem Statement

Manually tracking scores during a long blackjack session can become tedious and lead to calculation errors. This application simplifies the process by automatically calculating points, tracking player statistics, and storing session data.

## Features

- Add multiple players to a session.
- Record wins, losses, pushes, and blackjacks.
- Automatically calculate points based on hand results.
- Display a scoreboard with running player statistics.
- Save and load sessions using CSV files.
- Resume sessions from the last recorded hand.
- Validate player names, hand results, and menu inputs.
- Handle invalid or corrupted CSV files.
- Test scoring, session management, and CSV persistence using JUnit.

## Scoring Rules

Each hand assumes a fixed bet of one point.

| Result | Points |
|--------|--------|
| Win | +1.0 |
| Loss | -1.0 |
| Push | 0.0 |
| Blackjack | +1.5 |

A blackjack also counts as a win in the player's running statistics.

## Tech Stack

- **Language:** Java (JDK 17 or newer)
- **Libraries:** Java standard library
- **Testing:** JUnit 5
- **Interface:** Command-line interface
- **Storage:** CSV
- **Version Control:** Git and GitHub
- **Build Tools:** javac and java

## Getting Started

### Prerequisites

- Java Development Kit (JDK 17 or newer)
- Git

### Clone the Repository

```bash
git clone https://github.com/aaravbora22/blackjack-score-tracker.git
cd blackjack-score-tracker
```

### Compile

```bash
javac -d /tmp/blackjack-build src/*.java
```

### Run

```bash
java -cp /tmp/blackjack-build Main
```

## Usage

When the application starts, the following menu is displayed:

```text
===== Blackjack Score Tracker =====

1. Add Player
2. Record Hand
3. Show Scoreboard
4. Save Session
5. Load Session
6. Quit

Enter your choice:
```

1. Add players by entering their names.
2. Record a hand by entering the result for each player.
3. View the scoreboard to see running totals.
4. Save the session before exiting the application.
5. Load a previously saved session to continue playing.
6. Quit the application.

## Example Scoreboard

```text
===== Scoreboard =====

Player              Wins   Losses   Pushes     Points
Aarav                  1        1        1        0.5
Alex                   2        1        0        1.5
```

## Data Storage

Sessions are saved locally in a file called `session.csv`.

The CSV file contains four columns:

- hand_number
- player
- result
- points

Example:

```csv
hand_number,player,result,points
0,Aarav,player,0.0
0,Alex,player,0.0
1,Aarav,blackjack,1.5
1,Alex,loss,-1.0
2,Aarav,loss,-1.0
2,Alex,win,1.0
```

Rows with a hand number of zero store player information so that players without recorded hands can also be restored.

When loading a session, the application validates the saved data and reconstructs each player's statistics using the recorded hand results.

## Project Structure

```text
blackjack-score-tracker/
├── src/
│   ├── Main.java
│   ├── Player.java
│   ├── Hand.java
│   ├── Scoring.java
│   ├── Session.java
│   └── CsvStorage.java
├── tests/
│   ├── ScoringTest.java
│   ├── SessionTest.java
│   └── CsvStorageTest.java
├── docs/
│   ├── Eisenhower_Matrix_Aarav_Bora_CS_193.pdf
│   └── Aarav_Bora_CS_193_System_Diagram.pdf
├── .gitignore
└── README.md
```

## System Components

| Class | Responsibility |
|-------|----------------|
| Main | Handles the terminal menu and user interaction |
| Player | Stores individual player statistics |
| Hand | Represents a recorded hand result |
| Scoring | Calculates points for each result |
| Session | Manages players and recorded hands |
| CsvStorage | Handles saving and loading CSV files |

## Testing

JUnit 5 is used to test the scoring rules, player validation, session management, and CSV persistence.

### Download JUnit

```bash
mkdir -p /tmp/blackjack-libs

curl -L https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar \
-o /tmp/blackjack-libs/junit.jar
```

### Compile the Tests

```bash
javac -cp /tmp/blackjack-libs/junit.jar \
-d /tmp/blackjack-build src/*.java tests/*.java
```

### Run the Tests

```bash
java -jar /tmp/blackjack-libs/junit.jar execute \
--class-path /tmp/blackjack-build \
--scan-class-path
```

The tests cover:

- Scoring rules and blackjack payouts.
- Invalid and empty hand results.
- Duplicate and invalid player names.
- Unknown players.
- CSV save and load operations.
- Sessions containing multiple players.
- Players without recorded hands.
- Invalid CSV headers and incorrect points.

## Planning Documents

- [Design Document](https://docs.google.com/document/d/1MOBPCkWn5Ah0N0Gck78ruwtPZ5Pc8ga9BSoAj6tw7t8/edit)
- [Eisenhower Matrix](docs/Eisenhower_Matrix_Aarav_Bora_CS_193.pdf)
- [System Diagram](docs/Aarav_Bora_CS_193_System_Diagram.pdf)

## Development Process

The project was developed incrementally using a chunked build plan:

1. Set up the Git repository and project structure.
2. Implement the Player class.
3. Implement the Hand record.
4. Implement scoring rules and tests.
5. Implement session management.
6. Build the terminal menu.
7. Implement CSV persistence.
8. Add input validation, additional tests, and documentation.

The final step was divided into smaller commits. Additional testing and documentation were developed on a separate Git branch.

## Current Limitations

- The application does not deal or simulate cards.
- All hand results must be entered manually.
- Variable bet amounts are not supported.
- Player names cannot contain commas or quotation marks.
- Only one saved session is supported at a time.

## Future Improvements

- Undo the last recorded hand.
- Blackjack basic strategy recommendations.
- Additional session statistics.
- Support for variable bet amounts.
- Support for multiple saved sessions.

## Youtube Video
https://www.youtube.com/watch?v=aZv9S1xgwtI


## Status

MVP implementation complete.

## Author

Aarav Bora

Purdue University

CS 193 Final Project
