package pt.estsetubal.atad.lab11;

/**
 * A task with a natural ordering by priority: higher priority comes first.
 *
 * <p>{@code compareTo} is written for descending priority, so a task with
 * higher priority is "smaller" in the natural ordering and leaves the
 * priority queue first. If {@code compareTo} compared priorities in ascending
 * order, the queue would serve the lower priority first — the contract of the
 * queue does not change, only the natural ordering of the entity.</p>
 */
public class Tarefa implements Comparable<Tarefa> {

    private final String descricao;
    private final int prioridade;

    public Tarefa(String descricao, int prioridade) {
        if (descricao == null) {
            throw new IllegalArgumentException("A descrição não pode ser null.");
        }
        this.descricao = descricao;
        this.prioridade = prioridade;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getPrioridade() {
        return prioridade;
    }

    /**
     * Natural ordering: higher priority is "smaller" (descending priority).
     */
    @Override
    public int compareTo(Tarefa outra) {
        return Integer.compare(outra.prioridade, this.prioridade);
    }

    @Override
    public String toString() {
        return descricao;
    }
}
