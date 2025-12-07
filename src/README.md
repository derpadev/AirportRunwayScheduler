# Airport Runway Scheduler

## General Description
This project implements an airport runway scheduling system. Each flight operation (`LAND` or `TAKEOFF`) takes a certain amount of time on a runway. The system safely coordinates multiple requests, ensuring that each runway serves only **one aircraft at a time**.

The airport has **two runways** (implemented as two threads). Aircraft have different priorities:

| Priority | Type       | Policy                         |
|----------|------------|--------------------------------|
| 1        | Emergency  | Must land immediately (highest)|
| 2        | Passenger  | Normal landing or take-off     |
| 3        | Cargo      | Lowest priority                |

**Rules for operations:**
- `LAND` always has higher priority than `TAKEOFF`.
- Emergency is only for `LAND`.
- Flights with the same priority are served in **FIFO** order.

---

## Classes

### 1. `Flight`
Represents an aircraft and its scheduled operation.

**Members:**
- `Flight number` (String), e.g., FX109
- `Priority` (1, 2, or 3)
- `Operation type` (`LAND` or `TAKEOFF`)
- `Duration` of the operation in milliseconds

**Methods:**
- Constructors
- Getter/setter methods
- Implements `Comparable<Flight>` to enforce priority ordering

---

### 2. `Runway`
Represents a runway that processes flights. Implements `Runnable`.

**Members:**
- `name` (String)
- `queue` (PriorityQueue) to save waiting flights

**Methods:**
- Constructor
- `run()` method to continuously process flights
- `processRequest()` method to execute flight operations

---

### 3. `Airport`
Stores and manages the runways.

**Members:**
- `runwayQueue` (PriorityQueue)
- Two threads representing two runways

**Methods:**
- `start()` — Creates and starts runway threads
- `submitRequest(Flight flight)` — Adds a flight to the queue
- `shutdown()` — Stops runway threads gracefully

---

## How to Run
1. Compile all Java source files.
2. Run the main method to simulate runway scheduling.
3. Observe output showing start and finish of each flight operation according to priority.

---

## Project Structure

```
AirportRunwayScheduler/
├─ src/ # Java source code
├─ README.md # This file
```