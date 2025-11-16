import java.util.ArrayList;
import java.util.List;

public class Exercicio1 {
    Node root;

    public Exercicio1() {
        root = null;
    }

    // Método para inserir um novo nó na árvore
    public void insert(int data) {
        root = insertRec(root, data);
    }

    private Node insertRec(Node root, int data) {
        if (root == null) {
            root = new Node(data);
            return root;
        }
        // Para este exercício, vamos apenas inserir de forma simples (não BST)
        // Inserção simples para fins de demonstração de percursos
        if (data < root.data) {
            root.left = insertRec(root.left, data);
        } else {
            root.right = insertRec(root.right, data);
        }
        return root;
    }

    // Percurso em Ordem (Inorder Traversal): Esquerda -> Raiz -> Direita
    public void inorder() {
        System.out.print("Inorder (Em Ordem): ");
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node root) {
        if (root != null) {
            inorderRec(root.left);
            System.out.print(root.data + " ");
            inorderRec(root.right);
        }
    }

    // Percurso Pré-Ordem (Preorder Traversal): Raiz -> Esquerda -> Direita
    public void preorder() {
        System.out.print("Preorder (Pré-Ordem): ");
        preorderRec(root);
        System.out.println();
    }

    private void preorderRec(Node root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorderRec(root.left);
            preorderRec(root.right);
        }
    }

    // Percurso Pós-Ordem (Postorder Traversal): Esquerda -> Direita -> Raiz
    public void postorder() {
        System.out.print("Postorder (Pós-Ordem): ");
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(Node root) {
        if (root != null) {
            postorderRec(root.left);
            postorderRec(root.right);
            System.out.print(root.data + " ");
        }
    }

    public static void main(String[] args) {
        System.out.println("--- 1 - Implementação da Árvore Binária ---");
        Exercicio1 tree = new Exercicio1();

        // Inserindo livros (representados por IDs)
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(60);
        tree.insert(80);

        System.out.println("Percursos da Árvore:");
        tree.preorder();
        tree.inorder();
        tree.postorder();
    }
}
