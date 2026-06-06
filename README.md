# Labyrinth Battle Simulator 🗡️🛡️

A console-based adventure and battle simulation game developed entirely in Java. 

This project was built from the ground up to demonstrate strong software engineering practices, specifically focusing on **Object-Oriented Programming (OOP) principles**, clean code architecture, and interactive terminal-based gameplay. It simulates a classic text-based RPG where a player navigates through an interconnected, dynamically managed labyrinth, encounters monsters, and engages in turn-based combat to survive.

## 🌟 Key Features

* **Dynamic Navigation System:** An interconnected node-based room system allowing players to explore a labyrinth. Exits (North, East, South, West) are dynamically managed and validated.
* **Turn-Based Combat Engine:** Tactical battle system featuring turn-based mechanics, damage mitigation algorithms, and dynamic health tracking.
* **Class Selection & Scaling:** Players can choose their identity before entering the labyrinth. Each class features unique base stats and an automatically triggered special ability that scales differently during combat.
* **Input Validation & Error Handling:** Robust console I/O management ensuring the application gracefully handles invalid user inputs without crashing.

## 🎭 Playable Characters & Polymorphism

The game features three distinct character classes, demonstrating a strong application of **Inheritance** and **Polymorphism**:

1. **Warrior**
   * **Base Stats:** 100 HP | 20 Attack | 20 Defense
   * **Special Ability:** *Shield Slam* - A heavy defensive strike that converts durability into offensive power (Deals double base attack damage).
2. **Mage**
   * **Base Stats:** 100 HP | 45 Attack | 3 Defense
   * **Special Ability:** *Fireball* - A magical fire-based ability providing a flat damage bonus (+15 base attack).
3. **Hunter**
   * **Base Stats:** 100 HP | 30 Attack | 8 Defense
   * **Special Ability:** *Double Shot* - A rapid multi-hit attack (Deals 75% of base attack, striking twice).

## 💻 Technical Highlights (OOP Architecture)

The system architecture extensively utilizes core Object-Oriented Programming concepts to ensure the code is highly modular, reusable, and maintainable:

* **Abstraction:** The `Character` superclass is designated as `abstract`, defining a strict contract (`public abstract int specialAbility();`) that all playable subclasses must implement, decoupling the combat engine from specific class implementations.
* **Inheritance & DRY Principle:** `Warrior`, `Mage`, and `Hunter` classes inherit common state (health, attack, defense) and behaviors from the `Character` superclass, eliminating code duplication.
* **Runtime Polymorphism (Dynamic Method Dispatch):** The `BattleSimManager` dynamically instantiates specific character classes using a generalized parent reference (`Character player = new Mage(...)`). During combat, Java's dynamic dispatch ensures the correct `specialAbility()` is executed based on the object's actual type at runtime.
* **Encapsulation:** Complete data hiding is enforced. All sensitive state variables are kept `private` and manipulated strictly through secure getter and setter methods.

## 🚀 How to Run Locally

Ensure you have the Java Development Kit (JDK 17+) installed on your machine.

1. Clone this repository:
   ```bash
   git clone [https://github.com/YourUsername/Labyrinth-Battle-Simulator.git](https://github.com/YourUsername/Labyrinth-Battle-Simulator.git)
