package pt.estsetubal.atad.lab11;

import java.util.NoSuchElementException;

/**
 * Array-based {@link PriorityQueue} implementation.
 *
 * <p>The array is kept in <b>non-increasing</b> natural order:
 * {@code elements[0] >= elements[1] >= ... >= elements[size - 1]}. The next
 * element to leave is therefore {@code elements[size - 1]} (the smallest).</p>
 *
 * <p>Among elements that compare equal, the <b>oldest</b> one is kept closer
 * to the end of the array, so that it is removed first (FIFO tie-breaking).</p>
 *
 * <p>The constructor, {@code ensureCapacity()}, {@code shrink()} and
 * {@code toString()} are already implemented. Implement {@code enqueue},
 * {@code dequeue}, {@code peek}, {@code size}, {@code isEmpty} and
 * {@code clear}.</p>
 *
 * <p>Costs to document: {@code enqueue} is O(n) (find the position with
 * {@code compareTo} and shift); {@code dequeue}/{@code peek} are O(1)
 * (amortized O(1) for {@code dequeue} with {@code shrink}); {@code clear} is
 * O(n); space is O(n) (the shrink policy keeps capacity O(n)).</p>
 *
 * @param <E> the type of elements stored in the priority queue
 */
public class PriorityQueueArray<E extends Comparable<E>> implements PriorityQueue<E> {

    private static final int INITIAL_CAPACITY = 100;

    private E[] elements;
    private int size;

    @SuppressWarnings("unchecked")
    public PriorityQueueArray() {
        elements = (E[]) new Comparable<?>[INITIAL_CAPACITY];
        size = 0;
    }

    /**
     * Inserts an element in the priority queue, keeping the array in
     * non-increasing natural order and the FIFO order among elements that
     * compare equal (see the representation invariant in the class
     * documentation and the pseudo-code in the lab guide).
     *
     * <p>Cost: O(n).</p>
     *
     * @param element the element to insert
     * @throws IllegalArgumentException if {@code element} is {@code null}
     */
    @Override
    public void enqueue(E element) {
        throw new UnsupportedOperationException("TODO: implement enqueue");
    }

    /**
     * Removes and returns the smallest element according to the natural
     * ordering; ties are FIFO.
     *
     * <p>Cost: O(1) amortized (with the occasional {@code shrink}).</p>
     *
     * @return the next element
     * @throws NoSuchElementException if the priority queue is empty
     */
    @Override
    public E dequeue() {
        throw new UnsupportedOperationException("TODO: implement dequeue");
    }

    /**
     * Returns the smallest element according to the natural ordering, without
     * removing it.
     *
     * <p>Cost: O(1).</p>
     *
     * @return the next element
     * @throws NoSuchElementException if the priority queue is empty
     */
    @Override
    public E peek() {
        throw new UnsupportedOperationException("TODO: implement peek");
    }

    /**
     * Returns the number of elements in the priority queue. Cost: O(1).
     *
     * @return the number of elements
     */
    @Override
    public int size() {
        throw new UnsupportedOperationException("TODO: implement size");
    }

    /**
     * Checks whether the priority queue is empty. Cost: O(1).
     *
     * @return true if the priority queue is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("TODO: implement isEmpty");
    }

    /**
     * Removes all elements from the priority queue. Cost: O(n).
     */
    @Override
    public void clear() {
        throw new UnsupportedOperationException("TODO: implement clear");
    }

    /**
     * Grows the array when it is full: doubles the capacity and copies the
     * {@code size} elements. Call it <b>before</b> writing in {@code enqueue}.
     */
    @SuppressWarnings("unchecked")
    private void ensureCapacity() {
        if (size == elements.length) {
            E[] newElements = (E[]) new Comparable<?>[elements.length * 2];
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[i];
            }
            elements = newElements;
        }
    }

    /**
     * Shrinks the array when occupancy drops to 25% or less, down to half the
     * capacity and never below {@link #INITIAL_CAPACITY}. Call it <b>after</b>
     * removing an element ({@code dequeue}) and in {@code clear}.
     */
    @SuppressWarnings("unchecked")
    private void shrink() {
        if (elements.length > INITIAL_CAPACITY && size <= elements.length / 4) {
            int newCapacity = Math.max(INITIAL_CAPACITY, elements.length / 2);
            E[] newElements = (E[]) new Comparable<?>[newCapacity];
            for (int i = 0; i < size; i++) {
                newElements[i] = elements[i];
            }
            elements = newElements;
        }
    }

    /**
     * Returns the canonical representation described by {@link PriorityQueue}:
     * elements in removal order, for example {@code [1, 2, 3]} for elements
     * enqueued as 3, 1 and 2; an empty queue is represented as {@code []}.
     */
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = size - 1; i >= 0; i--) {
            result.append(elements[i]);
            if (i > 0) {
                result.append(", ");
            }
        }
        return result.append("]").toString();
    }
}
