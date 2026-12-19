package pt.estsetubal.atad.lab11;

import org.junit.jupiter.api.Test;

import java.util.NoSuchElementException;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Contract tests for PriorityQueue. Each implementation only has to provide
 * {@link #newPriorityQueue()}.
 *
 * <p>These tests are the executable specification: do not change them.</p>
 */
abstract class PriorityQueueContractTest {

    protected abstract <E extends Comparable<E>> PriorityQueue<E> newPriorityQueue();

    @Test
    void newPriorityQueueIsEmpty() {
        PriorityQueue<Integer> queue = newPriorityQueue();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        assertEquals("[]", queue.toString());
    }

    @Test
    void enqueueIncreasesSize() {
        PriorityQueue<Integer> queue = newPriorityQueue();

        queue.enqueue(3);
        queue.enqueue(1);
        queue.enqueue(2);

        assertFalse(queue.isEmpty());
        assertEquals(3, queue.size());
    }

    @Test
    void dequeueReturnsSmallestAccordingToNaturalOrder() {
        PriorityQueue<Integer> queue = newPriorityQueue();
        queue.enqueue(3);
        queue.enqueue(1);
        queue.enqueue(2);

        assertEquals(1, queue.dequeue().intValue());
        assertEquals(2, queue.size());
        assertEquals(2, queue.dequeue().intValue());
        assertEquals(3, queue.dequeue().intValue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void peekReturnsNextWithoutRemoving() {
        PriorityQueue<Integer> queue = newPriorityQueue();
        queue.enqueue(5);
        queue.enqueue(2);
        queue.enqueue(8);

        assertEquals(2, queue.peek().intValue());
        assertEquals(3, queue.size());
        assertEquals("2", queue.peek().toString());
        assertEquals(2, queue.dequeue().intValue());
        assertEquals(5, queue.peek().intValue());
    }

    @Test
    void tiesAreRemovedInFifoOrder() {
        PriorityQueue<Tagged> queue = newPriorityQueue();

        queue.enqueue(new Tagged(2, "A"));
        queue.enqueue(new Tagged(1, "B"));
        queue.enqueue(new Tagged(2, "C"));
        queue.enqueue(new Tagged(2, "D"));

        assertEquals("B", queue.dequeue().label);
        assertEquals("A", queue.dequeue().label);
        assertEquals("C", queue.dequeue().label);
        assertEquals("D", queue.dequeue().label);
    }

    @Test
    void nullElementIsRejected() {
        PriorityQueue<Integer> queue = newPriorityQueue();

        assertThrows(IllegalArgumentException.class, () -> queue.enqueue(null));

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void dequeueOnEmptyThrows() {
        PriorityQueue<Integer> queue = newPriorityQueue();

        assertThrows(NoSuchElementException.class, queue::dequeue);

        queue.enqueue(1);
        queue.dequeue();

        assertThrows(NoSuchElementException.class, queue::dequeue);
    }

    @Test
    void peekOnEmptyThrows() {
        PriorityQueue<Integer> queue = newPriorityQueue();

        assertThrows(NoSuchElementException.class, queue::peek);
    }

    @Test
    void duplicatesAreAllowed() {
        PriorityQueue<Integer> queue = newPriorityQueue();

        queue.enqueue(7);
        queue.enqueue(7);
        queue.enqueue(7);

        assertEquals(3, queue.size());
        for (int i = 0; i < 3; i++) {
            assertEquals(7, queue.dequeue().intValue());
        }
        assertTrue(queue.isEmpty());
    }

    @Test
    void handlesManyElements() {
        PriorityQueue<Integer> queue = newPriorityQueue();
        int numberOfElements = 2_000;

        for (int i = 1; i <= numberOfElements; i++) {
            queue.enqueue(i);
        }

        assertEquals(numberOfElements, queue.size());
        for (int i = 1; i <= numberOfElements; i++) {
            assertEquals(i, queue.dequeue().intValue());
        }

        assertTrue(queue.isEmpty());
    }

    @Test
    void clearRemovesAllElements() {
        PriorityQueue<Integer> queue = newPriorityQueue();
        for (int i = 10; i >= 1; i--) {
            queue.enqueue(i);
        }

        queue.clear();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        assertEquals("[]", queue.toString());
    }

    @Test
    void clearOnEmptyQueueIsNoOp() {
        PriorityQueue<Integer> queue = newPriorityQueue();

        queue.clear();

        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    void queueIsReusableAfterClear() {
        PriorityQueue<Integer> queue = newPriorityQueue();
        for (int i = 1; i <= 250; i++) {
            queue.enqueue(i);
        }

        queue.clear();
        queue.enqueue(3);
        queue.enqueue(1);
        queue.enqueue(2);

        assertEquals(3, queue.size());
        assertEquals(1, queue.dequeue().intValue());
        assertEquals(2, queue.dequeue().intValue());
        assertEquals(3, queue.dequeue().intValue());
    }

    @Test
    void matchesMinHeapModelForRandomOperations() {
        PriorityQueue<Integer> queue = newPriorityQueue();
        java.util.PriorityQueue<Integer> model = new java.util.PriorityQueue<>();
        Random random = new Random(42);

        for (int step = 0; step < 4_000; step++) {
            int operation = model.isEmpty() ? 0 : random.nextInt(4);

            switch (operation) {
                case 0 -> {
                    int value = random.nextInt(200);
                    queue.enqueue(value);
                    model.add(value);
                }
                case 1 -> assertEquals(model.peek(), queue.peek());
                case 2 -> assertEquals(model.remove(), queue.dequeue());
                default -> {
                    queue.clear();
                    model.clear();
                }
            }

            assertEquals(model.size(), queue.size());
            assertEquals(model.isEmpty(), queue.isEmpty());
        }

        while (!model.isEmpty()) {
            assertEquals(model.remove(), queue.dequeue());
        }

        assertTrue(queue.isEmpty());
    }

    @Test
    void toStringUsesRemovalOrder() {
        PriorityQueue<Integer> queue = newPriorityQueue();

        assertEquals("[]", queue.toString());

        queue.enqueue(3);
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals("[1, 2, 3]", queue.toString());

        queue.dequeue();
        assertEquals("[2, 3]", queue.toString());

        PriorityQueue<Tagged> tied = newPriorityQueue();
        tied.enqueue(new Tagged(1, "A"));
        tied.enqueue(new Tagged(1, "B"));
        assertEquals("[A, B]", tied.toString());
    }

    /**
     * Elements with a distinguishable identity whose natural ordering only
     * depends on {@code key}; elements with the same key compare equal.
     */
    static final class Tagged implements Comparable<Tagged> {
        final int key;
        final String label;

        Tagged(int key, String label) {
            this.key = key;
            this.label = label;
        }

        @Override
        public int compareTo(Tagged other) {
            return Integer.compare(this.key, other.key);
        }

        @Override
        public String toString() {
            return label;
        }
    }
}
