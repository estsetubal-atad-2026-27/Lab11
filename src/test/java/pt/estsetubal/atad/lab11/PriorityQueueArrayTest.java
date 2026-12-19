package pt.estsetubal.atad.lab11;

class PriorityQueueArrayTest extends PriorityQueueContractTest {

    @Override
    protected <E extends Comparable<E>> PriorityQueue<E> newPriorityQueue() {
        return new PriorityQueueArray<>();
    }
}
