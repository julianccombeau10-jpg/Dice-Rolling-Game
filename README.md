# Dice-Rolling-Game
A Java dice rolling game that allows users to roll multiple dice, track the outcomes, and simulate randomness for game-like experiences.

## Screenshot

![Rolling three dice](screenshots/dice-roll.png)

## How it works
- Asks how many dice to roll and checks that the number is greater than 0.
- Rolls each die with `java.util.Random`, draws its face in ASCII art (Java text blocks and a switch expression), and adds up the total.

## Run it
Requires Java 17+.
```
javac eg_22_Dice_Rolling_Game.java
java eg_22_Dice_Rolling_Game
```
