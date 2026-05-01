import java.util.*;

public class BST<K extends Comparable<K>, V> implements Iterable<BST<K, V>.Node> {

    class Node {
        K key;
        V val;
        Node left, right;

        Node(K key, V val) {
            this.key = key;
            this.val = val;
        }

        public K getKey() { return key; }
        public V getValue() { return val; }
    }

    private Node root;
    private int size = 0;

    public int size() {
        return size;
    }

    public void put(K key, V val) {
        Node newNode = new Node(key, val);

        if (root == null) {
            root = newNode;
            size++;
            return;
        }

        Node current = root;
        Node parent = null;

        while (current != null) {
            parent = current;

            if (key.compareTo(current.key) < 0)
                current = current.left;
            else if (key.compareTo(current.key) > 0)
                current = current.right;
            else {
                current.val = val;
                return;
            }
        }

        if (key.compareTo(parent.key) < 0)
            parent.left = newNode;
        else
            parent.right = newNode;

        size++;
    }

    public V get(K key) {
        Node current = root;

        while (current != null) {
            if (key.compareTo(current.key) < 0)
                current = current.left;
            else if (key.compareTo(current.key) > 0)
                current = current.right;
            else
                return current.val;
        }
        return null;
    }

    public void delete(K key) {
        Node parent = null;
        Node current = root;

        while (current != null && !current.key.equals(key)) {
            parent = current;
            if (key.compareTo(current.key) < 0)
                current = current.left;
            else
                current = current.right;
        }

        if (current == null) return;

        if (current.left != null && current.right != null) {
            Node successor = current.right;
            Node succParent = current;

            while (successor.left != null) {
                succParent = successor;
                successor = successor.left;
            }

            current.key = successor.key;
            current.val = successor.val;

            current = successor;
            parent = succParent;
        }

        Node child = (current.left != null) ? current.left : current.right;

        if (parent == null)
            root = child;
        else if (parent.left == current)
            parent.left = child;
        else
            parent.right = child;

        size--;
    }

    public Iterator<Node> iterator() {
        return new Iterator<Node>() {
            Stack<Node> stack = new Stack<>();
            Node current = root;

            {
                while (current != null) {
                    stack.push(current);
                    current = current.left;
                }
            }

            public boolean hasNext() {
                return !stack.isEmpty();
            }

            public Node next() {
                Node node = stack.pop();
                Node temp = node.right;

                while (temp != null) {
                    stack.push(temp);
                    temp = temp.left;
                }

                return node;
            }
        };
    }
}
