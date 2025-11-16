import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Exercicio6 {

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
         * Implementa a Busca em Largura (BFS) para encontrar o caminho mais curto.
         * @param s O vértice de partida.
         * @param d O vértice de destino.
         */
        public void BFS(int s, int d) {
            // Array para rastrear se o vértice foi visitado
            boolean[] visitado = new boolean[V];
            // Array para armazenar o predecessor de cada vértice no caminho
            int[] predecessor = new int[V];
            // Fila para o BFS
            Queue<Integer> fila = new LinkedList<>();

            // Inicialização
            for (int i = 0; i < V; i++) {
                visitado[i] = false;
                predecessor[i] = -1;
            }

            visitado[s] = true;
            fila.add(s);

            // Loop principal do BFS
            while (!fila.isEmpty()) {
                int u = fila.poll();

                // Se o destino foi alcançado, para a busca
                if (u == d) {
                    reconstruirCaminho(s, d, predecessor);
                    return;
                }

                // Percorre todos os vizinhos do vértice atual
                for (int v : adj.get(u)) {
                    if (!visitado[v]) {
                        visitado[v] = true;
                        predecessor[v] = u;
                        fila.add(v);
                    }
                }
            }
            System.out.println("Não foi encontrado um caminho entre " + s + " e " + d);
        }

        // Função auxiliar para reconstruir e exibir o caminho
        private void reconstruirCaminho(int s, int d, int[] predecessor) {
            LinkedList<Integer> caminho = new LinkedList<>();
            int crawl = d;
            caminho.add(crawl);
            while (predecessor[crawl] != -1) {
                caminho.addFirst(predecessor[crawl]);
                crawl = predecessor[crawl];
            }

            System.out.print("Caminho mais curto (BFS) de " + s + " para " + d + ": ");
            for (int i = 0; i < caminho.size(); i++) {
                System.out.print(caminho.get(i) + (i == caminho.size() - 1 ? "" : " -> "));
            }
            System.out.println("\nDistância (número de arestas): " + (caminho.size() - 1));
        }
    }

    public static void main(String[] args) {
        System.out.println("--- 6 - BFS em Grafos (Caminho Mais Curto) ---");
        
        // Grafo com 6 vértices (0 a 5)
        Grafo g = new Grafo(6);
        g.adicionarAresta(0, 1);
        g.adicionarAresta(0, 3);
        g.adicionarAresta(1, 2);
        g.adicionarAresta(3, 4);
        g.adicionarAresta(2, 5);
        g.adicionarAresta(4, 5);

        int partida = 0;
        int destino = 5;
        
        g.BFS(partida, destino);
    }
}
