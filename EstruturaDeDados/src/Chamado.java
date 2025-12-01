public class Chamado {
    private int codigo;
    private String nomeCliente;
    private String descricao;

    public Chamado(int codigo, String nomeCliente, String descricao) {
        this.codigo = codigo;
        this.nomeCliente = nomeCliente;
        this.descricao = descricao;
    }


    public int getCodigo() { return codigo; }
    public String getNomeCliente() { return nomeCliente; }

    @Override
    public String toString() {
        return "Cód.: " + codigo + " | Cliente: " + nomeCliente + " | Descrição: " + descricao;
    }
}