public class Derevo {

    class Node {
        int value;
        Node left;
        Node right;

        Node(int value) {
            this.value = value;
        }
    }

    Node root;
    int size = 0;

    void add(int value) {
        root = addNode(root, value);
        size = size + 1;
    }

    Node addNode(Node node, int value) {
        if (node == null) {
            return new Node(value);
        }
        if (value < node.value) {
            node.left = addNode(node.left, value);
        } else {
            node.right = addNode(node.right, value);
        }
        return node;
    }

    boolean find(int value) {
        Node node = root;
        while (node != null) {
            if (value == node.value) {
                return true;
            }
            if (value < node.value) {
                node = node.left;
            } else {
                node = node.right;
            }
        }
        return false;
    }

    void delete(int value) {
        root = deleteNode(root, value);
    }

    Node deleteNode(Node node, int value) {
        if (node == null) {
            return null;
        }

        if (value < node.value) {
            node.left = deleteNode(node.left, value);
            return node;
        }
        if (value > node.value) {
            node.right = deleteNode(node.right, value);
            return node;
        }

        if (node.left == null && node.right == null) {
            size = size - 1;
            return null;
        }
        if (node.left == null) {
            size = size - 1;
            return node.right;
        }
        if (node.right == null) {
            size = size - 1;
            return node.left;
        }

        Node smallest = node.right;
        while (smallest.left != null) {
            smallest = smallest.left;
        }
        node.value = smallest.value;
        node.right = deleteSmallest(node.right);
        return node;
    }

    Node deleteSmallest(Node node) {
        if (node.left == null) {
            size = size - 1;
            return node.right;
        }
        node.left = deleteSmallest(node.left);
        return node;
    }

    int max() {
        Node node = root;
        while (node.right != null) {
            node = node.right;
        }
        return node.value;
    }

    int min() {
        Node node = root;
        while (node.left != null) {
            node = node.left;
        }
        return node.value;
    }

    int count() {
        return size;
    }

    void printAll() {
        printNode(root);
        System.out.println();
    }

    void printNode(Node node) {
        if (node == null) {
            return;
        }
        printNode(node.left);
        System.out.print(node.value + " ");
        printNode(node.right);
    }

    public static void main(String[] args) {
        Derevo tree = new Derevo();

        tree.add(5);
        tree.add(3);
        tree.add(8);
        tree.add(1);
        tree.add(4);
        tree.add(7);
        tree.add(9);

        System.out.print("Усі елементи: ");
        tree.printAll();

        System.out.println("count(): " + tree.count());
        System.out.println("max(): " + tree.max());
        System.out.println("min(): " + tree.min());

        System.out.println("find(7): " + tree.find(7));
        System.out.println("find(100): " + tree.find(100));

        tree.delete(3);
        System.out.print("Усі елементи після delete(3): ");
        tree.printAll();
        System.out.println("count(): " + tree.count());
    }
}
