import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Stack;

public class Exercicio10 {

    // Classe para representar o Grafo (Lista de Adjacências)
    static class Grafo {
        private int V; // Número de vértices
        private List<List<Integer>> adj; // Lista de adjacências

        public Grafo(int V) {
            this.V = V;
            adj = new ArrayList<>(V);
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }
        }

        // Adiciona aresta para grafo direcionado (necessário para ordenação topológica)
        public void adicionarAresta(int u, int v) {
            adj.get(u).add(v);
        }

        /**
         * Método principal para realizar a Ordenação Topológica.
         */
        public void ordenacaoTopologica() {
            Stack<Integer> stack = new Stack<>();
            boolean[] visitado = new boolean[V];

            // Chama a função auxiliar recursiva para cada vértice
            for (int i = 0; i < V; i++) {
                if (!visitado[i]) {
                    ordenacaoTopologicaUtil(i, visitado, stack);
                }
            }

            // Imprime o conteúdo da pilha (que contém a ordem topológica)
            System.out.print("Ordenação Topológica (Ordem de Tarefas): ");
            while (!stack.empty()) {
                System.out.print(stack.pop() + " ");
            }
            System.out.println();
        }

        /**
         * Função auxiliar recursiva para a Ordenação Topológica (baseada em DFS).
         */
        private void ordenacaoTopologicaUtil(int v, boolean[] visitado, Stack<Integer> stack) {
            visitado[v] = true;

            // Recorre para todos os vizinhos
            for (int vizinho : adj.get(v)) {
                if (!visitado[vizinho]) {
                    ordenacaoTopologicaUtil(vizinho, visitado, stack);
                }
            }

            // Empilha o vértice atual antes de retornar
            stack.push(v);
        }
    }

    public static void main(String[] args) {
        System.out.println("--- 10 - Ordenação de Grafos (Ordenação Topológica) ---");
        
        // Grafo representando dependências de tarefas (ex: 0 -> 1 significa que 0 deve ser feito antes de 1)
        Grafo g = new Grafo(6);
        g.adicionarAresta(5, 2);
        g.adicionarAresta(5, 0);
        g.adicionarAresta(4, 0);
        g.adicionarAresta(4, 1);
        g.adicionarAresta(2, 3);
        g.adicionarAresta(3, 1);

        g.ordenacaoTopologica();
        // A saída esperada é uma ordem válida, como 5 4 2 3 1 0 ou 4 5 2 3 1 0
    }
}
