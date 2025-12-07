import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;

/**
 * The {@code Flight} class represents a flight request in the airport system.
 * Each flight has a flight number, type (Emergency, Passenger, Cargo),
 * an operation (LAND or TAKEOFF), a duration in milliseconds, and a unique sequence ID
 * to maintain FIFO order for flights with the same priority.
 * Implements {@link Comparable} to allow priority-based sorting in a {@link java.util.PriorityQueue}.
 */
public class Flight implements Comparable<Flight> {

    /** Atomic counter to generate unique sequence IDs for FIFO ordering. */
    private static final AtomicLong sequenceGenerator = new AtomicLong(0);

    /** The flight number (e.g., "F101"). */
    private final String number;

    /** The type of flight ("Emergency", "Passenger", or "Cargo"). */
    private final String type;

    /** The operation type of the flight ("LAND" or "TAKEOFF"). */
    private final String operation;

    /** Duration of the operation in milliseconds. */
    private final int durationMs;

    /** Unique sequence ID for FIFO ordering among flights with the same priority. */
    private final long sequenceId;

    /**
     * Constructs a new {@code Flight} instance.
     *
     * @param number     the flight number
     * @param type       the type of flight
     * @param operation  the operation type ("LAND" or "TAKEOFF")
     * @param durationMs the duration of the operation in milliseconds
     */
    public Flight(String number, String type, String operation, int durationMs) {
        this.number = number;
        this.type = type;
        this.operation = operation;
        this.durationMs = durationMs;
        this.sequenceId = sequenceGenerator.getAndIncrement();
    }

    /**
     * Returns the flight number.
     *
     * @return flight number
     */
    public String getNumber() {
        return number;
    }

    /**
     * Returns the type of the flight.
     *
     * @return flight type
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the operation type of the flight.
     *
     * @return operation type ("LAND" or "TAKEOFF")
     */
    public String getOperation() {
        return operation;
    }

    /**
     * Returns the duration of the flight's operation in milliseconds.
     *
     * @return duration in ms
     */
    public int getDurationMs() {
        return durationMs;
    }

    /**
     * Determines the flight's type priority.
     * Priority order: Emergency (1) &gt; Passenger (2) &gt; Cargo (3).
     *
     * @param type the type of flight
     * @return priority value
     */
    private int getTypePriority(String type) {
        return (Objects.equals(type, "Emergency") ? 1 :
                Objects.equals(type, "Passenger") ? 2 : 3);
    }

    /**
     * Determines the flight's operation priority.
     * LAND has higher priority than TAKEOFF.
     *
     * @param operation the operation type
     * @return priority value
     */
    private int getOperationPriority(String operation) {
        return (Objects.equals(operation, "LAND") ? 1 : 2);
    }

    /**
     * Compares this flight with another flight for priority-based sorting.
     * Sorting is based on:
     * 1. Type priority
     * 2. Operation priority
     * 3. FIFO sequence for flights with the same type and operation
     *
     * @param other the other flight to compare with
     * @return negative if this flight has higher priority, positive if lower, zero if equal
     */
    @Override
    public int compareTo(Flight other) {
        int typeCompare = Integer.compare(this.getTypePriority(this.type), this.getTypePriority(other.type));
        if (typeCompare != 0) return typeCompare;

        int opCompare = Integer.compare(this.getOperationPriority(this.operation), this.getOperationPriority(other.operation));
        if (opCompare != 0) return opCompare;

        return Long.compare(this.sequenceId, other.sequenceId);
    }

    /**
     * Returns a string representation of the flight.
     *
     * @return formatted string with flight number, type, operation, and duration
     */
    @Override
    public String toString() {
        return "Flight " + number + " [" + type + " " + operation + "] (Duration: " + durationMs + "ms)";
    }
}
