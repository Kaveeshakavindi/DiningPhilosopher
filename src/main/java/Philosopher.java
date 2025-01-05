import java.util.*;
import java.util.concurrent.Semaphore;

public class Philosopher extends Thread{
    private Semaphore leftFork;
    private Semaphore rightFork;
    private Semaphore Butler;

    public Philosopher(Semaphore leftFork, Semaphore rightFork, Semaphore Butler){
        this.leftFork = leftFork;
        this.rightFork = rightFork;
        this.Butler = Butler;
    }
    //think
    public void Think() throws InterruptedException {
        System.out.println("thinking");
    }
    //ear
    public void Eat() throws InterruptedException {
        System.out.println("eating");
    }

    @Override
    public void run(){
        try{
            while(true){
                Think();
                Butler.acquire(); //limit to 4
                leftFork.acquire(); // then picks left fork
                rightFork.acquire();
                Eat();
                leftFork.release();
                rightFork.release();
                Butler.release();
            }
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
