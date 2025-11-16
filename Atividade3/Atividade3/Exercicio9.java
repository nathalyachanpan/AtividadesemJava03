import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

public class Exercicio9 {

    // Classe para representar uma aresta (destino e peso)
    static class Aresta {
        int destino;
        int peso;

        public Aresta(int destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    // Classe para representar o Grafo Ponderado
    static class GrafoPonderado {
        private int V; // Número de vértices
        private List<List<Aresta>> adj; // Lista de adjacências

        public GrafoPonderado(int V) {
            this.V = V;
            adj = new ArrayList<>(V);
            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }
        }

        public void adicionarAresta(int origem, int destino, int peso) {
            adj.get(origem).add(new Aresta(destino, peso));
            adj.get(destino).add(new Aresta(origem, peso)); // Grafo não-direcionado
        }

        /**
         * Implementa o Algoritmo de Dijkstra para encontrar o caminho mais curto.
         * @param origem O vértice de partida.
         */
        public void dijkstra(int origem) {
            int[] distancia = new int[V];
            Arrays.fill(distancia, Integer.MAX_VALUE);
            distancia[origem] = 0;

            // Fila de prioridade para armazenar (distância, vértice)
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
            pq.add(new int[]{0, origem}); // {distância, vértice}

            while (!pq.isEmpty()) {
                int[] atual = pq.poll();
                int dist = atual[0];
                int u = atual[1];

                // Se a distância encontrada for maior que a já registrada, ignora
                if (dist > distancia[u]) {
                    continue;
                }

                // Percorre todos os vizinhos
                for (Aresta aresta : adj.get(u)) {
                    int v = aresta.destino;
                    int peso = aresta.peso;

                    // Relaxamento: se um caminho mais curto for encontrado
                    if (distancia[u] + peso < distancia[v]) {
                        distancia[v] = distancia[u] + peso;
                        pq.add(new int[]{distancia[v], v});
                    }
                }
            }

            System.out.println("Distâncias mais curtas a partir do vértice " + origem + ":");
            for (int i = 0; i < V; i++) {
                System.out.println("Vértice " + i + ": " + (distancia[i] == Integer.MAX_VALUE ? "Inalcançável" : distancia[i]));
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("--- 9 - Caminho Mais Curto em Grafo Ponderado (Dijkstra) ---");
        
        // Grafo com 5 vértices (0 a 4)
        GrafoPonderado g = new GrafoPonderado(5);
        
        // Adicionando arestas com pesos (distâncias)
        g.adicionarAresta(0, 1, 10);
        g.adicionarAresta(0, 4, 3);
        g.adicionarAresta(1, 2, 2);
        g.adicionarAresta(1, 4, 4);
        g.adicionarAresta(2, 3, 9);
        g.adicionarAresta(3, 2, 7);
        g.adicionarAresta(4, 1, 1);
        g.adicionarAresta(4, 3, 8);

        // Encontrando o caminho mais curto a partir do vértice 0
        g.dijkstra(0);
    }
}
