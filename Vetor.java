public class Vetor {
    private Sapato[] elementos;
    private int tamanho;

    public Vetor(int capacidade) {
        elementos = new Sapato[capacidade];
        tamanho = 0;
    }

    public boolean adicionar(Sapato sapato) {
        if (tamanho < elementos.length) {
            elementos[tamanho] = sapato;
            tamanho++;
            return true;
        }
        return false;
    }

    public int buscar(String nome) {
        for (int i = 0; i < tamanho; i++) {
            if (elementos[i].getNome().equalsIgnoreCase(nome)) {
                return i;
            }
        }
        return -1;
    }

    public boolean alterar(String nome, Sapato novoSapato) {
        int pos = buscar(nome);
        if (pos != -1) {
            elementos[pos] = novoSapato;
            return true;
        }
        return false;
    }

    public boolean excluir(String nome) {
        int pos = buscar(nome);
        if (pos != -1) {
            for (int i = pos; i < tamanho - 1; i++) {
                elementos[i] = elementos[i + 1];
            }
            tamanho--;
            return true;
        }
        return false;
    }

    public Sapato getElemento(int pos) {
        if (pos >= 0 && pos < tamanho) {
            return elementos[pos];
        }
        return null;
    }

    public void listar() {
        if (tamanho == 0) {
            System.out.println("Nenhum sapato cadastrado.");
        } else {
            for (int i = 0; i < tamanho; i++) {
                elementos[i].mostrar();
            }
        }
    }
}
