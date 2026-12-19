package pt.estsetubal.atad.lab11;

import com.brunomnsilva.adt.list.List;
import com.brunomnsilva.adt.list.ListArrayList;
import com.brunomnsilva.adt.map.Map;
import com.brunomnsilva.adt.map.MapArrayList;

/**
 * Programa de demonstração: fila com prioridade e uso de {@code Map}.
 *
 * <p>O programa usa a {@link PriorityQueue} implementada no laboratório para
 * atender tarefas por prioridade e usa o contrato {@code Map}, com a
 * implementação {@code MapArrayList} da biblioteca da UC, para contar as
 * tarefas por prioridade.</p>
 *
 * <p><b>Saída esperada</b> (com os três métodos implementados e a
 * {@code MapArrayList}):</p>
 *
 * <pre>
 * == Ordem de atendimento ==
 * login, consulta, backup, email, relatório
 *
 * == Tarefas por prioridade ==
 * prioridade 5: 2; prioridade 2: 2; prioridade 1: 1
 * </pre>
 *
 * <p><b>Nota:</b> a ordem das entradas da última linha depende da
 * implementação de {@code Map} — o contrato não promete a ordem de
 * {@code keys()}. Com outra implementação (por exemplo, {@code MapHashTable}),
 * as contagens são as mesmas mas as prioridades podem aparecer noutra ordem.</p>
 */
public class ProgramaTarefas {

    public static void main(String[] args) {
        List<Tarefa> tarefas = new ListArrayList<>();
        tarefas.add(new Tarefa("login", 5));
        tarefas.add(new Tarefa("backup", 2));
        tarefas.add(new Tarefa("relatório", 1));
        tarefas.add(new Tarefa("consulta", 5));
        tarefas.add(new Tarefa("email", 2));

        System.out.println("== Ordem de atendimento ==");
        System.out.println(atender(tarefas));

        System.out.println();

        System.out.println("== Tarefas por prioridade ==");
        Map<Integer, Integer> contagem = contarPorPrioridade(tarefas);
        System.out.println(resumo(contagem));
    }

    /**
     * Atende todas as tarefas por ordem de prioridade (maior prioridade
     * primeiro; FIFO nos empates) e devolve as descrições separadas por
     * {@code ", "}.
     *
     * <p>Usa a {@link PriorityQueue}: enfileira todas as tarefas com
     * {@code enqueue} e retira-as com {@code dequeue}.</p>
     *
     * @param tarefas a lista de tarefas (contrato {@code List}, sem iterador)
     * @return a ordem de atendimento, por exemplo {@code "login, backup"}
     */
    public static String atender(List<Tarefa> tarefas) {
        throw new UnsupportedOperationException("TODO: implement atender");
    }

    /**
     * Conta as tarefas por prioridade.
     *
     * <p>Usa o contrato {@code Map}: percorre a lista com {@code size()} e
     * {@code get(i)} e atualiza a contagem com {@code containsKey},
     * {@code get} e {@code put}.</p>
     *
     * @param tarefas a lista de tarefas
     * @return um mapa {@code prioridade -> número de tarefas}
     */
    public static Map<Integer, Integer> contarPorPrioridade(List<Tarefa> tarefas) {
        throw new UnsupportedOperationException("TODO: implement contarPorPrioridade");
    }

    /**
     * Constrói o resumo das contagens, por exemplo
     * {@code "prioridade 5: 2; prioridade 2: 2; prioridade 1: 1"}.
     *
     * <p>Percorre as chaves com {@code keys()}, {@code size()} e {@code get(i)}
     * e obtém cada contagem com {@code get(chave)}.</p>
     *
     * @param contagem o mapa {@code prioridade -> número de tarefas}
     * @return o resumo das contagens
     */
    public static String resumo(Map<Integer, Integer> contagem) {
        throw new UnsupportedOperationException("TODO: implement resumo");
    }
}
