public class Servico {
    private int codigo;
    private String nome;
    private double preco;

    public Servico(int codigo, String nome, double preco) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
    }


    public int getCodigo() { return codigo; }
    public String getNome() { return nome; }

    @Override
    public String toString() {
        return "Cód.: " + codigo + " | Serviço: " + nome + " | Preço: R$" + String.format("%.2f", preco);
    }
}