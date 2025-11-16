import java.util.Arrays;

public class Exercicio4 {

    /**
     * Implementa o algoritmo de busca binária em um array ordenado.
     * @param array O array ordenado onde a busca será realizada.
     * @param chave O valor a ser buscado.
     * @return O índice da chave no array, ou -1 se não for encontrada.
     */
    public static int buscaBinaria(int[] array, int chave) {
        int inicio = 0;
        int fim = array.length - 1;

        while (inicio <= fim) {
            int meio = inicio + (fim - inicio) / 2; // Evita overflow

            // Verifica se a chave está no meio
            if (array[meio] == chave) {
                return meio;
            }

            // Se a chave for maior, ignora a metade esquerda
            if (array[meio] < chave) {
                inicio = meio + 1;
            } 
            // Se a chave for menor, ignora a metade direita
            else {
                fim = meio - 1;
            }
        }

        // Se o elemento não estiver presente
        return -1;
    }

    public static void main(String[] args) {
        System.out.println("--- 4 - Busca Binária ---");
        
        // A busca binária exige que o array esteja ordenado
        int[] dadosOrdenados = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
        int chave1 = 70;
        int chave2 = 35;
        
        System.out.println("Dados Ordenados: " + Arrays.toString(dadosOrdenados));

        // Teste 1
        int indice1 = buscaBinaria(dadosOrdenados, chave1);
        if (indice1 != -1) {
            System.out.println("O valor " + chave1 + " foi encontrado na posição (índice): " + indice1);
        } else {
            System.out.println("O valor " + chave1 + " não foi encontrado.");
        }
        
        // Teste 2
        int indice2 = buscaBinaria(dadosOrdenados, chave2);
        if (indice2 != -1) {
            System.out.println("O valor " + chave2 + " foi encontrado na posição (índice): " + indice2);
        } else {
            System.out.println("O valor " + chave2 + " não foi encontrado.");
        }
    }
}
