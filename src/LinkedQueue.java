import java.util.Iterator;

public class LinkedQueue<E> implements QueueADT<E> {
    private final LinkedList<E> list;

    public LinkedQueue() {
        this.list = new LinkedList<>();
    }

    @Override
    public boolean enqueue(E element) {    
        return list.addLast(element);
    }

    @Override
    public E dequeue() {
        return list.removeFirst();
    }

    @Override
    public E front() {
        return list.head();
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public int size() {
        return list.size();
    }

    @Override
    public void clear() {
        list.clear();
    }

    @Override
    public Iterator<E> iterator() {
        return list.iterator();
    }

}
