public class Exercicio2 {
    
    /**
     * Verifica se a árvore binária é uma Árvore Binária de Busca (BST).
     * @param root A raiz da árvore.
     * @return true se for uma BST, false caso contrário.
     */
    public static boolean isBST(Node root) {
        // O valor mínimo inicial é o menor valor possível para um inteiro (Long.MIN_VALUE)
        // O valor máximo inicial é o maior valor possível para um inteiro (Long.MAX_VALUE)
        return isBSTUtil(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    /**
     * Função auxiliar recursiva para verificar a propriedade BST.
     * @param node O nó atual.
     * @param min O valor mínimo que o nó atual pode ter.
     * @param max O valor máximo que o nó atual pode ter.
     * @return true se a subárvore for uma BST, false caso contrário.
     */
    private static boolean isBSTUtil(Node node, long min, long max) {
        // Uma árvore vazia é uma BST
        if (node == null) {
            return true;
        }

        // A propriedade BST é violada se o valor do nó estiver fora do intervalo [min, max]
        if (node.data <= min || node.data >= max) {
            return false;
        }

        // Verifica recursivamente as subárvores esquerda e direita.
        // Para a subárvore esquerda, o valor máximo é o valor do nó atual.
        // Para a subárvore direita, o valor mínimo é o valor do nó atual.
        return (isBSTUtil(node.left, min, node.data) &&
                isBSTUtil(node.right, node.data, max));
    }

    public static void main(String[] args) {
        System.out.println("--- 2 - Validação de BST ---");
        
        // Árvore 1: É uma BST
        Node root1 = new Node(4);
        root1.left = new Node(2);
        root1.right = new Node(5);
        root1.left.left = new Node(1);
        root1.left.right = new Node(3);
        
        System.out.println("Árvore 1 (4, 2, 5, 1, 3): É BST? " + isBST(root1)); // Deve ser true

        // Árvore 2: Não é uma BST (o 6 está na subárvore esquerda do 5)
        Node root2 = new Node(5);
        root2.left = new Node(6); 
        root2.right = new Node(7);
        
        System.out.println("Árvore 2 (5, 6, 7): É BST? " + isBST(root2)); // Deve ser false
    }
}
