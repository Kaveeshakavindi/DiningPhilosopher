import java.util.concurrent.Semaphore;

public class DiningPhilosopher {
    public static void main(String[] args) {
        int numPhilosophers = 5;
        Philosopher[] philosophers = new Philosopher[numPhilosophers];
        Semaphore[] forks = new Semaphore[numPhilosophers];
        Semaphore butler = new Semaphore(4); // Only 4 philosophers can eat at once

        // Initialize Fork Semaphores
        for (int i = 0; i < numPhilosophers; i++) {
            forks[i] = new Semaphore(1);
        }

        // Initialize Philosopher Threads
        for (int i = 0; i < numPhilosophers; i++) {
            Semaphore leftFork = forks[i];
            Semaphore rightFork = forks[(i + 1) % numPhilosophers];
            philosophers[i] = new Philosopher(leftFork, rightFork, butler);
            philosophers[i].start();
        }
    }
}
