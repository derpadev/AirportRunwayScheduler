import java.util.PriorityQueue;

/**
 * The {@code Runway} class represents a single airport runway.
 * It continuously processes {@link Flight} requests from a shared priority queue.
 * Each {@code Runway} runs in its own thread.
 */
public class Runway implements Runnable {

    /** The name of this runway (e.g., "Runway-1"). */
    private final String name;

    /** The shared priority queue of flight requests. */
    private final PriorityQueue<Flight> queue;

    /**
     * Constructs a new {@code Runway} instance with a name and a shared flight queue.
     *
     * @param name  the name of the runway
     * @param queue the shared priority queue of flight requests
     */
    public Runway(String name, PriorityQueue<Flight> queue) {
        this.name = name;
        this.queue = queue;
    }

    /**
     * The main execution loop of the runway thread.
     * Continuously retrieves flights from the queue and processes them.
     * Waits if the queue is empty and stops if the thread is interrupted.
     */
    public void run() {
        while (true) {
            Flight flight = null;

            synchronized (queue) {
                while (queue.isEmpty()) {
                    try {
                        queue.wait();
                    } catch (InterruptedException e) {
                        return;
                    }
                }
                flight = queue.poll();
            }
            processRequest(flight);
        }
    }

    /**
     * Processes a flight request by simulating the operation time.
     * Prints messages when processing starts and finishes.
     *
     * @param flight the {@link Flight} to process
     */
    private void processRequest(Flight flight) {
        System.out.println(">>> Started processing: " + flight);

        try {
            Thread.sleep(flight.getDurationMs());
        } catch (InterruptedException e) {
            System.out.println(name + " interrupted during processing.");
        }

        System.out.println("<<< Finished processing: " + flight);
    }
}
