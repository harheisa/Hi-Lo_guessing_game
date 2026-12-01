# Hi-Lo Card Guessing Game

A Java-based desktop card game where the player guesses whether the next drawn card will be higher or lower than the current card. The game tracks consecutive correct guesses (streaks) during the session and saves the all-time high score locally.

<img width="304" height="486" alt="kuva" src="https://github.com/user-attachments/assets/2e5c6feb-9137-492e-900d-896e138606b2" />


## How to Play

1. **Make a guess:** Look at the current card shown on the screen and click the button to guess whether the next card will be **Higher** or **Lower**.
2. **Reveal and continue:** The next card is revealed. The previous card is shuffled back into the deck, and the newly revealed card becomes the active card for your next guess.
3. **Build your streak:** Consecutive correct guesses increase your current streak. The highest streak achieved during your current session is tracked and displayed in the interface.
4. **Save your record:** 
   * Click **Save and Close** to exit the game. If your best streak from the current session beats the existing All-Time Record, the new record is saved to a file. If not, the game simply closes.
   * Click the window's close button (**X**) in the top-right corner if you want to exit without overwriting the previous record.

## Project Architecture

The project consists of three Java classes:

* **`HiLoGame.java`** – Acts as the main game controller and handles:
  * The graphical user interface (GUI).
  * Card comparison logic.
  * Tracking current and best-in-session guess streaks.
  * File I/O operations for reading and overwriting the all-time record score.
* **`Card.java`** – Represents a single playing card entity containing a rank (Ace to King), a suit (Spades, Clubs, Hearts, Diamonds), and a numerical rank value (1 to 13). Includes an `equals` method/flag to prevent drawing the exact same card (same rank and suit) consecutively.
* **`Deck.java`** – Holds arrays of card ranks and suits. Its `draw()` method generates and returns a new `Card` object with a randomly selected rank and suit.

## Getting Started

### Prerequisites
* Java Development Kit (JDK) 8 or newer installed on your system.

### Running the Game
1. Clone the repository:
   ```bash
   git clone https://github.com/harheisa/Hi-Lo_guessing_game
   cd your-repo-name
   ```

**Option 1: Using an IDE (Recommended)**

2. Open the project folder in IntelliJ IDEA, Eclipse, or VS Code (the IDE will automatically recognize the `pom.xml` file).

3. Run `HiLoGame.java`.

**Option 2: Using the Command Line**

2. Navigate to the Java source root folder:
   ```bash
   cd your-repo-name/src/main/java
   ```

3. Compile and run the game using the package name:
   ```bash
   javac com/example/hilogame/*.java
   java com.example.hilogame.HiLoGame
   ```

## Future Improvements

* **Option for guessing a tie:** Allow players to guess the improbable event, where your next card has the same value as your current card.
* **Expanded statistics:** Display additional stats in the UI, such as the best streak from the previous session or total games played.
* **Visual enhancements:** Add a visible deck graphic showing the card backs, as well as animations for flipping cards onto the table and shuffling them back into the deck.
* **Alternative game mode:** Add a "Full Deck" mode where the deck is not reshuffled after every turn, challenging the player to get as many correct guesses as possible before running out of cards.
