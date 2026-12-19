package pt.estsetubal.atad.lab11;

import java.util.NoSuchElementException;

/**
 * A priority queue: the next element removed is the smallest according to the
 * natural ordering of its elements ({@link Comparable#compareTo(Object)}).
 *
 * <p>The queue does not define what "high priority" is: {@code dequeue()} and
 * {@code peek()} return the element {@code e} such that
 * {@code e.compareTo(x) <= 0} for every other element {@code x} in the queue.
 * A class whose higher priority should be served first must express that in
 * its {@code compareTo} (for example, ordering priorities in descending
 * order).</p>
 *
 * <p>Elements that compare equal ({@code compareTo == 0}) are removed in FIFO
 * order: the oldest one leaves first. Duplicate elements are allowed.
 * Implementations of this contract do not accept {@code null} elements.
 * The contract does not expose capacity or internal storage.</p>
 *
 * <p><b>String representation:</b> implementations must display the elements
 * in removal order, for example {@code [1, 2, 3]} for elements enqueued as
 * 3, 1 and 2; an empty queue is represented as {@code []}. Elements are
 * separated by {@code ", "}. This canonical representation is part of the
 * contract; it is intended for visualization and debugging, not for
 * serialization or parsing.</p>
 *
 * @param <E> the type of elements stored in the priority queue
 */
public interface PriorityQueue<E extends Comparable<E>> {

    /**
     * Inserts an element in the priority queue.
     *
     * @param element the element to insert
     * @throws IllegalArgumentException if {@code element} is {@code null}
     */
    void enqueue(E element);

    /**
     * Removes and returns the smallest element according to the natural
     * ordering; elements that compare equal are removed in FIFO order.
     *
     * @return the next element
     * @throws NoSuchElementException if the priority queue is empty
     */
    E dequeue();

    /**
     * Returns the smallest element according to the natural ordering without
     * removing it; elements that compare equal are returned in FIFO order.
     *
     * @return the next element
     * @throws NoSuchElementException if the priority queue is empty
     */
    E peek();

    /**
     * Returns the number of elements in the priority queue.
     *
     * @return the number of elements
     */
    int size();

    /**
     * Checks whether the priority queue is empty.
     *
     * @return true if the priority queue is empty, false otherwise
     */
    boolean isEmpty();

    /**
     * Removes all elements from the priority queue.
     * After this call, {@link #isEmpty()} returns {@code true}.
     */
    void clear();
}
