import java.util.ArrayList;
import java.util.List;

public class Exercicio7 {

    // Classe interna para representar o Grafo (Lista de Adjacências)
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

        public void adicionarAresta(int u, int v) {
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        /**
         * Método principal para iniciar a Busca em Profundidade (DFS).
         * @param v O vértice de partida.
         */
        public void DFS(int v) {
            boolean[] visitado = new boolean[V];
            System.out.print("Vértices visitados (DFS a partir de " + v + "): ");
            DFSUtil(v, visitado);
            System.out.println();
        }

        /**
         * Função auxiliar recursiva para o DFS.
         * @param v O vértice atual.
         * @param visitado Array de booleanos para rastrear vértices visitados.
         */
        private void DFSUtil(int v, boolean[] visitado) {
            // Marca o nó atual como visitado e o imprime
            visitado[v] = true;
            System.out.print(v + " ");

            // Recorre para todos os vértices adjacentes ao nó atual
            for (int vizinho : adj.get(v)) {
                if (!visitado[vizinho]) {
                    DFSUtil(vizinho, visitado);
                }
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("--- 7 - DFS em Grafos (Busca em Profundidade) ---");
        
        // Grafo com 5 vértices (0 a 4)
        Grafo g = new Grafo(5);
        g.adicionarAresta(0, 1);
        g.adicionarAresta(0, 2);
        g.adicionarAresta(1, 3);
        g.adicionarAresta(2, 4);
        g.adicionarAresta(3, 4);

        // Inicia o DFS a partir do vértice 0
        g.DFS(0);
    }
}
