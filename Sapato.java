public class Sapato {
    private String nome;
    private int tamanho;
    private double preco;

    public Sapato(String nome, int tamanho, double preco) {
        this.nome = nome;
        this.tamanho = tamanho;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getTamanho() {
        return tamanho;
    }

    public void setTamanho(int tamanho) {
        this.tamanho = tamanho;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void mostrar() {
        System.out.println("Sapato: " + nome + " | Tamanho: " + tamanho + " | Preço: R$ " + preco);
    }
}
