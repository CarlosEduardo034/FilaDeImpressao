import java.util.LinkedList;
import java.util.Queue;

public class FilaImpressao {
    private Queue<TrabalhoImpressao> fila;

    public FilaImpressao() {
        fila = new LinkedList<>();
    }

    // Enqueue
    public void adicionarTrabalho(TrabalhoImpressao trabalho) {
        fila.add(trabalho);
        System.out.println("Trabalho adicionado à fila!");
    }

    // Dequeue
    public TrabalhoImpressao imprimirProximo() {
        if (fila.isEmpty()) {
            System.out.println("Fila de impressão vazia!");
            return null;
        }
        return fila.poll();
    }

    // Verificar se está vazia
    public boolean filaVazia() {
        return fila.isEmpty();
    }

    // Exibir fila
    public void exibirFila() {
        if (fila.isEmpty()) {
            System.out.println("Fila de impressão está vazia!");
            return;
        }

        System.out.println("Fila de impressão:");
        for (TrabalhoImpressao t : fila) {
            System.out.println(t);
        }
    }
}