import java.util.ArrayList;
import java.util.List;

public class Exercicio5 {

    // Classe interna para representar o Grafo
    static class Grafo {
        private int V; // Número de vértices
        private List<List<Integer>> adj; // Lista de adjacências

        // Construtor
        public Grafo(int V) {
            this.V = V;
            adj = new ArrayList<>(V);
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }
        }

        // Método para adicionar uma aresta (conexão)
        // Para um grafo não-direcionado, adicionamos a aresta nos dois sentidos
        public void adicionarAresta(int u, int v) {
            adj.get(u).add(v);
            adj.get(v).add(u); // Comente esta linha para grafo direcionado
        }

        // Método para exibir o grafo
        public void exibirGrafo() {
            System.out.println("Representação do Grafo (Lista de Adjacências):");
            for (int i = 0; i < V; i++) {
                System.out.print("Vértice " + i + " está conectado a: ");
                for (Integer vizinho : adj.get(i)) {
                    System.out.print(vizinho + " ");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("--- 5 - Representação de Grafos (Lista de Adjacências) ---");
        
        // Criando um grafo com 5 vértices (0 a 4)
        Grafo g = new Grafo(5);

        // Adicionando conexões (rotas)
        g.adicionarAresta(0, 1); // 0 <-> 1
        g.adicionarAresta(0, 4); // 0 <-> 4
        g.adicionarAresta(1, 2); // 1 <-> 2
        g.adicionarAresta(1, 3); // 1 <-> 3
        g.adicionarAresta(1, 4); // 1 <-> 4
        g.adicionarAresta(2, 3); // 2 <-> 3
        g.adicionarAresta(3, 4); // 3 <-> 4

        g.exibirGrafo();
    }
}
