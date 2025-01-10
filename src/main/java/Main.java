import java.util.concurrent.Semaphore;

public class Main {
    //fixed number of stalls (eg:6) : 6 people can use at a time
    private static final int STALLS = 6;
    //here people represent both employees and students
    //despite their role one has to wait for if all stalls are occupied
    private static final int PEOPLE = 100;
    //Use of semaphores:
    //Given the number of stalls is fixed (which the semaphore is specifically made to manage),
    //using semaphores will control access to this fixed and limited number of resources

    //why not synchronized:
    //synchronized does not have the ability to manage a pool of resources at a time

    //why not ReentrantLock:
    //ReentrantLock could be more complex
    //since it does not provide built in support for resource counting

    private static final Semaphore stalls = new Semaphore(STALLS, true);

    //thread class
    static class BathroomUser extends Thread {
        private final int id; //user id for demonstration

        public BathroomUser(int id) {
            this.id = id;
        }

        @Override
        public void run() {
            try {
                //if permits > 0 -> decrements the count of stalls (permits)
                //if permits == 0 -> thread is waiting in the waiting queue
                stalls.acquire();
                //blocks thread (by sleep) to simulate the stall use
                System.out.println("User " + id + " is using a stall.");
                Thread.sleep(500);

                System.out.println("User " + id + " has finished using the stall.");
                //once the sleep(t) time is up user releases the permit(stall)
                stalls.release();

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Bathroom Simulation Started with " + STALLS + " stalls and " + PEOPLE + " users.");

        Thread[] users = new Thread[PEOPLE];
        for (int i = 0; i < PEOPLE; i++) {
            users[i] = new BathroomUser(i + 1);
            users[i].start();
        }

        //wait for threads to complete using join();
        for (int i = 0; i < PEOPLE; i++) {
            try {
                users[i].join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Bathroom Simulation Finished.");
    }
}
