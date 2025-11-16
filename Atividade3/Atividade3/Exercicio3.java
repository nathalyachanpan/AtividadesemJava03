import java.util.Arrays;

public class Exercicio3 {

    /**
     * Realiza uma busca linear em um array de inteiros.
     * @param array O array onde a busca será realizada.
     * @param chave O valor a ser buscado.
     * @return O índice da chave no array, ou -1 se não for encontrada.
     */
    public static int buscaLinear(int[] array, int chave) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == chave) {
                return i; // Retorna o índice assim que a chave for encontrada
            }
        }
        return -1; // Retorna -1 se a chave não for encontrada após percorrer todo o array
    }

    public static void main(String[] args) {
        System.out.println("--- 3 - Busca Linear ---");
        
        int[] contatos = {10, 5, 20, 15, 30, 25};
        int numeroBuscado1 = 15;
        int numeroBuscado2 = 99;
        
        System.out.println("Lista de Contatos: " + Arrays.toString(contatos));

        // Teste 1
        int indice1 = buscaLinear(contatos, numeroBuscado1);
        if (indice1 != -1) {
            System.out.println("O número " + numeroBuscado1 + " foi encontrado na posição (índice): " + indice1);
        } else {
            System.out.println("O número " + numeroBuscado1 + " não foi encontrado.");
        }
        
        // Teste 2
        int indice2 = buscaLinear(contatos, numeroBuscado2);
        if (indice2 != -1) {
            System.out.println("O número " + numeroBuscado2 + " foi encontrado na posição (índice): " + indice2);
        } else {
            System.out.println("O número " + numeroBuscado2 + " não foi encontrado.");
        }
    }
}
