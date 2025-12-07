import java.util.PriorityQueue;

/**
 * The {@code Airport} class represents an airport with two runways.
 * It schedules {@link Flight} objects based on their priority and operation type.
 * Each runway runs on a separate thread and processes flights from a shared priority queue.
 */
public class Airport {

    /** Shared priority queue of flight requests for the runways. */
    private final PriorityQueue<Flight> runwayQueue;

    /** Thread handling runway 1. */
    private Thread runwayThread1;

    /** Thread handling runway 2. */
    private Thread runwayThread2;

    /**
     * Constructs a new {@code Airport} instance with an empty priority queue.
     */
    public Airport() {
        this.runwayQueue = new PriorityQueue<>();
    }

    /**
     * Starts the airport runways by creating two {@link Runway} threads.
     * Each thread continuously processes flights from the priority queue.
     */
    public void start() {
        Runway runway1 = new Runway("Runway-1", runwayQueue);
        Runway runway2 = new Runway("Runway-2", runwayQueue);

        runwayThread1 = new Thread(runway1);
        runwayThread2 = new Thread(runway2);

        runwayThread1.start();
        runwayThread2.start();
    }

    /**
     * Submits a flight request to the airport.
     * The flight is added to the priority queue and waiting runways are notified.
     *
     * @param flight the {@link Flight} object representing the flight request
     */
    public void submitRequest(Flight flight) {
        synchronized (runwayQueue) {
            runwayQueue.add(flight);
            runwayQueue.notify();
        }
    }

    /**
     * Shuts down the airport by interrupting both runway threads.
     * This stops flight processing.
     */
    public void shutdown() {
        runwayThread1.interrupt();
        runwayThread2.interrupt();
    }
}
