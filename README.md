# Rock_Paper_Scissor_Game
A simple console-based Rock, Paper, Scissors game in Java with an interactive follower suggestion screen.
# 🪨📄✂️ Rock, Paper, Scissors Game in Java (Console-Based)

Welcome to **SelfCode Studio**! This is a beginner-friendly, interactive, console-based **Rock, Paper, Scissors** game built using core Java. Players can input their choices and compete live against an automated computer opponent.

## 🚀 Features
* **Looping Gameplay:** Play as many rounds as you want without restarting the application.
* **Input Validation:** Built-in verification prevents crashes if a user inputs an invalid option.
* **Randomized AI:** The computer choices are dynamically generated using the `java.util.Random` library.
* **Follower Interactive Screen:** Prints a special engagement section at the end of the program, prompting viewers/users to drop new project ideas.

---

## 🎮 How the Game Logic Works (Core Logic)
The game maps inputs to integers for clean, lightweight procedural code execution:
* **1** = Rock
* **2** = Paper
* **3** = Scissors
* **4** = Exit Game

### Game Rules Matrix:
1. **Tie:** Checked globally via `(user == computer)`.
2. **User Victory Conditions:** 
   * Rock beats Scissors `(1 vs 3)`
   * Paper beats Rock `(2 vs 1)`
   * Scissors beats Paper `(3 vs 2)`
3. **Computer Victory:** Caught smoothly under a final fallback `else` block.

---

## 🛠️ How to Run the Project Local Setup

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   ```

2. **Navigate into the folder:**
   ```bash
   cd RockPaperScissorGame
   ```

3. **Compile the Java file:**
   ```bash
   javac RockPaperScissorGame.java
   ```

4. **Run the application:**
   ```bash
   java RockPaperScissorGame
   ```

---

## 📢 Note to SelfCode Studio Viewers
If you are visiting from my **YouTube Shorts**, run the code locally and test your skills! 
Feel free to **Fork** this repository, add new features (like a win/loss score tracker), and submit a Pull Request.

**Don't forget to drop your next project ideas in the video comments!** Let's build the next challenge together. 💻✨
