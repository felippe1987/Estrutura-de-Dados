import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class SistemaHelpDeskTech {


    private static Scanner sc = new Scanner(System.in);
    private static List<Cliente> listaClientes = new ArrayList<>();
    private static Queue<Chamado> filaChamados = new LinkedList<>();
    private static Stack<String> pilhaOperacoes = new Stack<>();
    private static ArvoreServicos arvoreServicos = new ArvoreServicos();
    private static int proximoId = 1;


    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("\n==== MENU PRINCIPAL - HELPDESKTECH ====");
            System.out.println("1 - Gerenciar Fila de Chamados");
            System.out.println("2 - Gerenciar Pilha de Operações");
            System.out.println("3 - Gerenciar Lista de Clientes");
            System.out.println("4 - Gerenciar Árvore de Serviços");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = lerInt(); // Usa o método auxiliar para leitura segura

            switch (opcao) {
                case 1:
                    menuFilaChamados();
                    break;
                case 2:
                    menuPilhaOperacoes();
                    break;
                case 3:
                    menuListaClientes();
                    break;
                case 4:
                    menuArvoreServicos();
                    break;
                case 0:
                    System.out.println("Programa encerrado.");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }



    private static void menuListaClientes() {
        int opcao;
        do {
            System.out.println("\n==== GESTÃO DE CLIENTES (LISTA) ====");
            System.out.println("1 - Cadastrar novo cliente");
            System.out.println("2 - Remover cliente pelo ID");
            System.out.println("3 - Buscar cliente pelo ID");
            System.out.println("4 - Listar todos os clientes");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("Escolha uma opção: ");

            opcao = lerInt();

            switch (opcao) {
                case 1: cadastrarCliente(); break;
                case 2: removerCliente(); break;
                case 3: buscarCliente(); break;
                case 4: listarClientes(); break;
                case 0: System.out.println("Voltando..."); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void cadastrarCliente() {
        System.out.println("\n=== Cadastrar Cliente ===");
        System.out.print("ID do cliente (digite um número): ");
        int id = lerInt();


        for (Cliente c : listaClientes) {
            if (c.getId() == id) {
                System.out.println("Erro: Já existe um cliente com este ID.");
                return;
            }
        }

        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("E-mail: ");
        String email = sc.nextLine();

        Cliente cliente = new Cliente(id, nome, email);
        listaClientes.add(cliente);
        pilhaOperacoes.push("Cadastrou cliente ID " + id + " (" + nome + ")");
        System.out.println("✅ Cliente cadastrado com sucesso!");
    }

    private static void listarClientes() {
        System.out.println("\n=== LISTA DE CLIENTES ===");
        if (listaClientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }

        for (Cliente cliente : listaClientes) {
            System.out.println("  " + cliente);
        }
        pilhaOperacoes.push("Listou todos os clientes");
    }

    private static void buscarCliente() {
        System.out.print("\nDigite o ID do cliente a buscar: ");
        int id = lerInt();

        for (Cliente cliente : listaClientes) {
            if (cliente.getId() == id) {
                System.out.println("✅ Cliente encontrado: " + cliente);
                pilhaOperacoes.push("Buscou cliente ID " + id);
                return;
            }
        }
        System.out.println(" Cliente com ID " + id + " não encontrado.");
    }

    private static void removerCliente() {
        System.out.print("\nDigite o ID do cliente a remover: ");
        int id = lerInt();


        for (int i = 0; i < listaClientes.size(); i++) {
            if (listaClientes.get(i).getId() == id) {
                Cliente removido = listaClientes.remove(i);
                System.out.println("✅ Cliente removido: " + removido.getNome());
                pilhaOperacoes.push("Removeu cliente ID " + id);
                return;
            }
        }
        System.out.println(" Cliente com ID " + id + " não encontrado.");
    }



    private static void menuFilaChamados() {
        int opcao;
        do {
            System.out.println("\n==== GESTÃO DE CHAMADOS (FILA) ====");
            System.out.println("1 - Inserir novo chamado (Entrar na fila)");
            System.out.println("2 - Atender chamado (Sair da fila)");
            System.out.println("3 - Listar chamados na fila");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            opcao = lerInt();

            switch (opcao) {
                case 1: inserirChamadoFila(); break;
                case 2: atenderChamadoFila(); break;
                case 3: listarChamadosFila(); break;
                case 0: System.out.println("Voltando..."); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void inserirChamadoFila() {
        System.out.println("\n=== Inserir Novo Chamado ===");
        System.out.print("Código do chamado: ");
        int codigo = lerInt();
        System.out.print("Nome do cliente: ");
        String cliente = sc.nextLine();
        System.out.print("Descrição do problema: ");
        String descricao = sc.nextLine();

        Chamado chamado = new Chamado(codigo, cliente, descricao);
        filaChamados.add(chamado);
        pilhaOperacoes.push("Inseriu chamado " + codigo);
        System.out.println("✅ Chamado " + codigo + " inserido na fila. Posição: " + filaChamados.size());
    }

    private static void atenderChamadoFila() {
        System.out.println("\n=== Atendimento de Chamado ===");


        Chamado atendido = filaChamados.poll();

        if (atendido != null) {
            System.out.println(" Chamado atendido e removido da fila:");
            System.out.println("  -> " + atendido);
            pilhaOperacoes.push("Atendeu e removeu chamado " + atendido.getCodigo());
        } else {
            System.out.println(" A fila de chamados está vazia.");
        }
    }

    private static void listarChamadosFila() {
        System.out.println("\n=== CHAMADOS NA FILA (Ordem de Chegada) ===");
        if (filaChamados.isEmpty()) {
            System.out.println("Nenhum chamado pendente.");
            return;
        }

        int posicao = 1;

        for (Chamado chamado : filaChamados) {
            System.out.println("  [" + (posicao++) + "] " + chamado);
        }
        pilhaOperacoes.push("Listou chamados da fila");
    }


    private static void menuPilhaOperacoes() {
        int opcao;
        do {
            System.out.println("\n==== GESTÃO DE OPERAÇÕES (PILHA) ====");
            System.out.println("1 - Desfazer Última Operação (POP)");
            System.out.println("2 - Listar Histórico de Operações");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            opcao = lerInt();

            switch (opcao) {
                case 1: desfazerUltimaOperacao();
                break;
                case 2: listarHistorico();
                break;
                case 0: System.out.println("Voltando...");
                break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }



    private static void desfazerUltimaOperacao() {
        System.out.println("\n=== Desfazer Última Operação ===");
        if (pilhaOperacoes.isEmpty()) {
            System.out.println(" Histórico de operações vazio.");
            return;
        }


        String ultima = pilhaOperacoes.pop();
        System.out.println(" Última operação desfeita (removida):");
        System.out.println("  -> " + ultima);
    }

    private static void listarHistorico() {
        System.out.println("\n=== HISTÓRICO DE OPERAÇÕES (Do mais recente ao mais antigo) ===");
        if (pilhaOperacoes.isEmpty()) {
            System.out.println("Histórico vazio.");
            return;
        }


        int i = 1;
        for (String operacao : pilhaOperacoes) {
            System.out.println("  [" + (i++) + "] " + operacao);
        }


        pilhaOperacoes.push("Listou histórico");
    }



    private static void menuArvoreServicos() {
        int opcao;
        do {
            System.out.println("\n==== GESTÃO DE SERVIÇOS (ÁRVORE) ====");
            System.out.println("1 - Inserir Serviço");
            System.out.println("2 - Buscar Serviço pelo Código");
            System.out.println("3 - Listar Serviços em Ordem (In-Order)");
            System.out.println("0 - Voltar");
            System.out.print("Escolha uma opção: ");

            opcao = lerInt();

            switch (opcao) {
                case 1: inserirServico();
                break;
                case 2: buscarServico();
                break;
                case 3: listarServicosEmOrdem();
                break;
                case 0: System.out.println("Voltando...");
                break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private static void inserirServico() {
        System.out.println("\n=== Inserir Serviço ===");
        System.out.print("Código do Serviço (chave de busca): ");
        int codigo = lerInt();
        System.out.print("Nome do Serviço: ");
        String nome = sc.nextLine();
        System.out.print("Preço: ");
        double preco = lerDouble();

        Servico servico = new Servico(codigo, nome, preco);
        arvoreServicos.inserir(servico);
        pilhaOperacoes.push("Inseriu serviço código " + codigo);
        System.out.println(" Serviço " + codigo + " inserido na Árvore.");
    }

    private static void buscarServico() {
        System.out.print("\nDigite o Código do serviço a buscar: ");
        int codigo = lerInt();


        Servico encontrado = arvoreServicos.buscar(codigo);

        if (encontrado != null) {
            System.out.println(" Serviço encontrado: " + encontrado);
            pilhaOperacoes.push("Buscou serviço código " + codigo);
        } else {
            System.out.println(" Serviço com código " + codigo + " não encontrado na Árvore.");
        }
    }

    private static void listarServicosEmOrdem() {
        System.out.println("\n=== SERVIÇOS (Lista em Ordem Crescente de Código) ===");

        arvoreServicos.exibirEmOrdem();
        pilhaOperacoes.push("Listou serviços da árvore");
    }




    private static int lerInt() {
        while (true) {
            try {
                String linha = sc.nextLine();
                return Integer.parseInt(linha.trim());
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um número inteiro: ");
            }
        }
    }


    private static double lerDouble() {
        while (true) {
            try {
                String linha = sc.nextLine();

                linha = linha.replace(',', '.');
                return Double.parseDouble(linha.trim());
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um valor numérico (ex: 12.50): ");
            }
        }
    }
}