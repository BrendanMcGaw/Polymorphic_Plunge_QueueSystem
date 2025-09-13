import java.util.Iterator;

public class LinkedDeque<E> implements DequeADT<E> {
    private final LinkedList<E> list;

    public LinkedDeque() {
        this.list = new LinkedList<>();
    }

    @Override
    public boolean addFirst(E element) {
        return list.addFirst(element);
    }

    @Override
    public boolean addLast(E element) {
        return list.addLast(element);
    }

    @Override
    public E removeFirst() {
        return list.removeFirst();
    }

    @Override
    public E removeLast() {
        return list.removeLast();
    }

    @Override
    public E front() {
        return list.head();
    }

    @Override
    public E last() {
        return list.tail();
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
