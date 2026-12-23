# Bathroom Stall

A Java multithreading simulation that uses a `Semaphore` to model a bathroom with a limited number of stalls.

## How It Works

- The simulation defines 6 stalls and 100 users.
- Each user is represented by a separate thread.
- `Semaphore.acquire()` gives a user access to a stall.
- A user sleeps for 500 milliseconds to simulate stall usage.
- `Semaphore.release()` makes the stall available to the next waiting user.
- The fair semaphore and thread `join()` calls ensure that waiting users are queued and the program finishes after every user completes.

## Requirements

- Java 23
- Apache Maven

## Run the Simulation

Compile the project:

```bash
mvn compile
```

Run the `Main` class:

```bash
java -cp target/classes Main
```

The program prints when each user starts and finishes using a stall, followed by a completion message.

## Project Structure

```text
BathroomStall/
├── pom.xml
├── src/main/java/Main.java
└── README.md
```
