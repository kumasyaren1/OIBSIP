# Number Guessing Game

A Java console application developed as part of the **Oasis Infobyte Java Development Internship**. The computer picks a random number and the player tries to guess it, receiving "Too High!" or "Too Low!" hints after each guess.

## Features

- Random number generation using `java.util.Random`
- Hints after every guess: `Too High!`, `Too Low!` or `Correct!`
- Attempt counter shown when the number is found
- Maximum attempts limit; when attempts run out, the game prints `You Lost!` and reveals the number
- Three difficulty levels (Easy, Medium, Hard)
- Play Again option after each round
- Round summary printed when the program ends
- Input validation: non-numeric or out-of-range guesses are rejected and do not use up an attempt

## Difficulty Levels

At the start of the program, the player chooses a difficulty level:

| Level  | Number Range | Max Attempts |
|--------|--------------|--------------|
| Easy   | 1-50         | 10           |
| Medium | 1-100        | 7            |
| Hard   | 1-200        | 5            |

If an invalid choice is entered, Medium is selected by default.

## How to Run

Requirements: JDK 17 or later.

```bash
javac Main.java
java Main
```

Alternatively, open the project in IntelliJ IDEA and run `Main`.

## Sample Output

```
Welcome Number Guessing Game!
Select difficulty: 1) Easy  2) Medium  3) Hard
Your choice : 1
Enter a number : 88
Please enter a number between 1 and 50!
Enter a number : 15
Too High!
Enter a number : 7
Too Low!
Enter a number : 11
Too Low!
Enter a number : 13
Too Low!
Enter a number : 14
Correct! You found it in 5 attempts.
Play Again ? (yes/no)
no
Round 1 - guessed in 5 attempts
```

## Notes

- The difficulty level is selected once at the start and stays the same for all rounds.
- Only valid guesses count as attempts.

## Concepts Used

`Scanner`, `Random`, `while` loops, `if / else if / else`, `switch`, `ArrayList`, `try / catch`
## Screenshots
![Screenshot](screenshot1.png)
![Screenshot](screenshot2.png)
![Screenshot](screenshot3.png)
![Screenshot](screenshot4.png)

## Author

Yaren Kumaş  
Java Development Intern, Oasis Infobyte
