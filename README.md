# Fighter Jet OOP Game

A small Java fighter jet game project created to practice Object-Oriented Programming concepts.

The repository is an IntelliJ IDEA Java project and includes source code, project configuration, and an OOP project report.

> [!NOTE]
> The main source currently contains a beginner IntelliJ template `Main` class. Expand the classes and game logic in `src/` as the implementation grows.

## Features

- Java project structured for OOP learning.
- IntelliJ IDEA project configuration.
- Separate source directory.
- Included project report in PDF format.

Planned or extendable features:

- Fighter jet model.
- Enemy aircraft.
- Movement and controls.
- Shooting mechanics.
- Collision detection.
- Score and lives.
- Game states such as start, play, pause, and game over.

## Technology

- Java
- IntelliJ IDEA
- Object-Oriented Programming

## Project Structure

```text
fighter-jet-game-OOP/
├── src/
│   └── Main.java
├── untitled/
│   ├── src/
│   ├── src.zip
│   └── untitled.iml
├── OOP mujib report.pdf
├── training oop  project.iml
└── .gitignore
```

## Prerequisites

- Java Development Kit 17 or newer recommended
- IntelliJ IDEA or another Java IDE
- Git

## Run the Project

### Using IntelliJ IDEA

1. Open IntelliJ IDEA.
2. Select **Open**.
3. Open the repository folder.
4. Open `src/Main.java`.
5. Run the `main` method.

### Using the Command Line

From the repository root:

```bash
javac src/Main.java
java -cp src Main
```

If additional packages are added, compile them with:

```bash
javac -d out src/*.java
java -cp out Main
```

## OOP Structure to Use

A good implementation can separate responsibilities into classes such as:

```text
Main
├── Game
├── FighterJet
├── EnemyJet
├── Projectile
├── Score
└── CollisionManager
```

Suggested OOP concepts:

- **Encapsulation:** Keep jet position, health, and score inside model classes.
- **Inheritance:** Create different enemy or player aircraft types from a base aircraft class.
- **Polymorphism:** Give aircraft or projectile classes shared behavior with different implementations.
- **Abstraction:** Separate rendering, movement, input, and collision responsibilities.

## Suggested Development Steps

1. Create a `Jet` base class.
2. Create a `PlayerJet` class.
3. Create enemy jet classes.
4. Add keyboard input handling.
5. Add projectiles.
6. Add enemy movement.
7. Add collision detection.
8. Add score, health, and game-over states.
9. Add graphics or an existing Java game library if desired.

## Project Report

The report is available at:

```text
OOP mujib report.pdf
```

Use it for project documentation and OOP explanation.

## Contributing

1. Fork the repository.
2. Create a feature branch.
3. Add classes and tests when possible.
4. Keep OOP responsibilities separated.
5. Open a pull request.

## License

No license is currently declared. Add a `LICENSE` file before public redistribution.
