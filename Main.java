import java.util.Scanner;

public class Main {

   
    static class ListaEncadeadaCidades {
        
        private static class No {
            String cidade;
            No prox;

            No(String cidade) {
                this.cidade = cidade;
                this.prox = null;
            }
        }

        private No inicio;
        private No fim;
        private int tamanho;


        public void inserirNoInicio(String cidade) {
            No novo = new No(cidade.trim());
            if (inicio == null) {
                inicio = fim = novo;
            } else {
                novo.prox = inicio;
                inicio = novo;
            }
            tamanho++;
        }

        
        public void inserirNoFim(String cidade) {
            No novo = new No(cidade.trim());
            if (inicio == null) {
                inicio = fim = novo;
            } else {
                fim.prox = novo;
                fim = novo;
            }
            tamanho++;
        }

       
        public boolean removerPrimeiraOcorrencia(String cidade) {
            if (inicio == null) return false;

            String alvo = cidade.trim();
            No atual = inicio;
            No anterior = null;

            while (atual != null) {
                if (atual.cidade.equalsIgnoreCase(alvo)) {
                   
                    if (anterior == null) { 
                        inicio = atual.prox;
                        if (inicio == null) fim = null; 
                    } else {
                        anterior.prox = atual.prox;
                        if (atual == fim) fim = anterior; 
                    }
                    tamanho--;
                    return true;
                }
                anterior = atual;
                atual = atual.prox;
            }
            return false; 
        }

        
        public void exibir() {
            if (inicio == null) {
                System.out.println("[lista vazia]");
                return;
            }
            No atual = inicio;
            StringBuilder sb = new StringBuilder();
            sb.append("Cidades (tamanho = ").append(tamanho).append("): ");
            while (atual != null) {
                sb.append(atual.cidade);
                if (atual.prox != null) sb.append(" -> ");
                atual = atual.prox;
            }
            System.out.println(sb.toString());
        }

        public int tamanho() {
            return tamanho;
        }

        public boolean estaVazia() {
            return tamanho == 0;
        }
    }

  
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaEncadeadaCidades lista = new ListaEncadeadaCidades();

        while (true) {
            System.out.println("\n=== Lista Encadeada de Cidades ===");
            System.out.println("1) Inserir no início");
            System.out.println("2) Inserir no fim");
            System.out.println("3) Remover cidade (primeira ocorrência)");
            System.out.println("4) Exibir lista");
            System.out.println("5) Mostrar tamanho");
            System.out.println("0) Sair");
            System.out.print("Escolha: ");

            String escolha = sc.nextLine().trim();
            switch (escolha) {
                case "1":
                    System.out.print("Cidade para inserir no início: ");
                    lista.inserirNoInicio(sc.nextLine());
                    break;
                case "2":
                    System.out.print("Cidade para inserir no fim: ");
                    lista.inserirNoFim(sc.nextLine());
                    break;
                case "3":
                    System.out.print("Cidade para remover: ");
                    boolean removido = lista.removerPrimeiraOcorrencia(sc.nextLine());
                    System.out.println(removido ? "Removida com sucesso." : "Cidade não encontrada.");
                    break;
                case "4":
                    lista.exibir();
                    break;
                case "5":
                    System.out.println("Tamanho atual: " + lista.tamanho());
                    break;
                case "0":
                    System.out.println("Encerrando...");
                    sc.close();
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
