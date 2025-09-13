
/**
 * Class responsible for managing queues of guests waiting for a ride. 
 */
public class RideQueueManager {
    private QueueADT<Guest> standardQueue; // Standard pass line.
    private DequeADT<Guest> fastPassDeque; // Fast pass line, allows guests to be added / removed both ends.

    // Constructor for creating new queue / deque
    public RideQueueManager() {
        this.standardQueue = new LinkedQueue<Guest>();
        this.fastPassDeque = new LinkedDeque<Guest>();
    }

    // Adds a standard guest to the queue.
    public boolean addStandardGuest(String name) {
        StandardGuest standardGuest = new StandardGuest(name); // Creates instance of new guest.
        return standardQueue.enqueue(standardGuest); // Adding standardGuest to the end of the queue.
    }

    public boolean addFastPassGuest(String name, boolean isGold) {
        FastPassGuest fastPassGuest = new FastPassGuest(name, isGold); // Creates instance of fastPassGuest
        if (fastPassGuest.isGoldFastPass()) {
            return fastPassDeque.addFirst(fastPassGuest); // Puts fast pass gold member at front of fast pass queue.
        }
        else {
            return fastPassDeque.addLast(fastPassGuest);
        }
    }

    // Processes the order in which each guest gets to go on the ride.
    public void processNextGuest() {
        if (fastPassDeque.isEmpty() && standardQueue.isEmpty()) {
            System.out.println("Both lines are empty!");
            return; // Exits the method if queue and deque are empty.
        }
        if (!fastPassDeque.isEmpty()) {
            System.out.println(fastPassDeque.front().getName() + " is now boarding The Polymorphic Plunge from the FastPass line!");
            fastPassDeque.removeFirst(); // Will remove the first guest in the deque. Which will be a gold fast if gold is true.
        }

        else if (fastPassDeque.isEmpty()) {
            System.out.println(standardQueue.front().getName() + " is now boarding The Polymorphic Plunge from the Standard queue!");
            standardQueue.dequeue();
        }
    }

    public void printStatus() {
        // int counter = 0;
        System.out.println("Standard Queue Size: " + standardQueue.size());
        for (Guest guest : standardQueue) { // ForEach to walk through our guests in the standardQueue.
            System.out.println(guest.toString());
        }
        System.out.println("FastPass Deque Size: " + fastPassDeque.size());
        for (Guest guest : fastPassDeque) {
            System.out.println(guest.toString());
        }
    }
}