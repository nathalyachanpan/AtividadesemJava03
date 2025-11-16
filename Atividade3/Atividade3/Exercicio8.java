public class Exercicio8 {

    /**
     * Encontra o menor valor em uma Árvore Binária de Busca (BST).
     * O menor valor em uma BST é sempre o nó mais à esquerda.
     * @param root A raiz da BST.
     * @return O menor valor na BST.
     */
    public static int encontrarMinimo(Node root) {
        if (root == null) {
            throw new IllegalArgumentException("A árvore está vazia.");
        }
        
        Node atual = root;
        
        // Percorre a árvore sempre para a esquerda
        while (atual.left != null) {
            atual = atual.left;
        }
        
        return atual.data;
    }

    public static void main(String[] args) {
        System.out.println("--- 8 - Mínimo de uma BST ---");
        
        // Criando uma BST
        Node root = new Node(50);
        root.left = new Node(30);
        root.right = new Node(70);
        root.left.left = new Node(20);
        root.left.right = new Node(40);
        root.right.left = new Node(60);
        root.right.right = new Node(80);
        root.left.left.left = new Node(10); // O menor valor

        try {
            int minimo = encontrarMinimo(root);
            System.out.println("O menor valor (produto mais barato) na BST é: " + minimo);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
