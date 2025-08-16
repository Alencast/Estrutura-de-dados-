import java.util.Arrays;

public class Heap {
    private int[] a;
    private int tamanho;
    private int capacidade;

    public Heap(int capacidade) {
        this.capacidade = capacidade;
        this.tamanho = 0;
        this.a = new int[capacidade + 1]; // raiz começa do índice 1
    }

    public boolean isEmpty() {
        return tamanho == 0;
    }

    public boolean isFull() {
        return tamanho == capacidade;
    }

    public int size() {
        return tamanho;
    }

    public int min() {
        if (isEmpty()) {
            throw new IllegalStateException("vazio");
        }
        return a[1]; // raiz no índice 1 para evitar divisão por zero
    }

    public void upheap(int index) {
        while (index > 1) { // percorre até a raiz
            int pai = index / 2;
            if (a[index] >= a[pai]) {
                break;
            }
            int temp = a[index];
            a[index] = a[pai];
            a[pai] = temp;
            index = pai; // atualiza índice
        }
    }

    public void downheap(int index) {
        while (2 * index <= tamanho) {
            int filho = 2 * index;

            if (filho < tamanho && a[filho + 1] < a[filho]) {
                filho++;
            }
            if (a[index] <= a[filho]) {
                break;
            }
            int temp = a[index];
            a[index] = a[filho];
            a[filho] = temp;
            index = filho;
        }
    }

    public void insert(int valor) {
        if (isFull()) {
            redimensionar();
        }
        tamanho++;
        a[tamanho] = valor;
        upheap(tamanho);
    }

    public int removeMin() {
        if (isEmpty()) {
            throw new IllegalStateException("vazio");
        }
        int min = a[1];
        a[1] = a[tamanho--];
        downheap(1);
        return min;
    }

    private void redimensionar() {
        int novaCapacidade = capacidade * 2;
        int[] b = new int[novaCapacidade + 1];
        for (int i = 1; i <= tamanho; i++) {
            b[i] = a[i];
        }
        a = b;
        capacidade = novaCapacidade;
    }
}
