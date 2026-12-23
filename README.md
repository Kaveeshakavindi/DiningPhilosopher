# Dining Philosophers

A Java multithreading demonstration of the classic Dining Philosophers problem.
Each philosopher repeatedly thinks and then attempts to eat by acquiring the
left and right fork represented by semaphore locks.

## How It Works

- Five philosopher threads are created.
- Five fork semaphores represent the shared chopsticks/forks.
- Each philosopher shares one fork with each neighbor.
- A butler semaphore allows at most four philosophers to hold table permits at
  once, preventing deadlock.
- A philosopher acquires the butler permit, the left fork, and the right fork
  before printing `eating`; the permits are released afterward.

## Requirements

- Java 8 or newer
- Maven

## Build

```bash
mvn compile
```

## Run

Compile and run the `DiningPhilosopher` main class:

```bash
mvn compile
java -cp target/classes DiningPhilosopher
```

The output is continuous: philosopher threads repeatedly print `thinking` and
`eating`. Stop the program with `Ctrl+C`.

## Project Structure

- `src/main/java/DiningPhilosopher.java` - creates the fork semaphores and
  philosopher threads.
- `src/main/java/Philosopher.java` - defines the philosopher behavior and
  semaphore acquisitions/releases.
- `pom.xml` - Maven project configuration for Java 8.
