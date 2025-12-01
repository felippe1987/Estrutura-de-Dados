public class ArvoreServicos {


    private class NoServico {
        Servico servico;
        NoServico esquerda;
        NoServico direita;

        public NoServico(Servico servico) {
            this.servico = servico;
            this.esquerda = null;
            this.direita = null;
        }
    }

    private NoServico raiz;


    public void inserir(Servico servico) {
        raiz = inserirRec(raiz, servico);
    }


    private NoServico inserirRec(NoServico atual, Servico servico) {
        if (atual == null) {
            return new NoServico(servico);
        }

        int codigo = servico.getCodigo();

        if (codigo < atual.servico.getCodigo()) {

            atual.esquerda = inserirRec(atual.esquerda, servico);
        } else if (codigo > atual.servico.getCodigo()) {

            atual.direita = inserirRec(atual.direita, servico);
        }


        return atual;
    }


    public Servico buscar(int codigo) {
        NoServico no = buscarRec(raiz, codigo);
        return (no == null) ? null : no.servico;
    }


    private NoServico buscarRec(NoServico atual, int codigo) {
        if (atual == null) {
            return null;
        }
        if (codigo == atual.servico.getCodigo()) {
            return atual;
        } else if (codigo < atual.servico.getCodigo()) {
            return buscarRec(atual.esquerda, codigo);
        } else {
            return buscarRec(atual.direita, codigo);
        }
    }


    public void exibirEmOrdem() {
        if (raiz == null) {
            System.out.println("Nenhum serviço cadastrado.");
        } else {
            exibirEmOrdemRec(raiz);
        }
    }


    private void exibirEmOrdemRec(NoServico atual) {
        if (atual == null) return;

        exibirEmOrdemRec(atual.esquerda);
        System.out.println(atual.servico);
        exibirEmOrdemRec(atual.direita);
    }
}