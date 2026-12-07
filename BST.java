public class BST<Key extends Comparable<Key>, Value> {
    private Node root;
    private int N;
    private class Node {
        private Key key;
        private Value val;
        private Node left;
        private Node right;
        public Node(Key key, Value val) {
            this.key = key;
            this.val = val;
        }
    }
    public BST() {
        root = null;
        N = 0;
    }

    public Value get(Key key) {
        return get(root,key);
    }

    private Value get(Node x, Key key) {
        if (x == null) return null;
        int cmp = key.compareTo(x.key);
        if (cmp < 0) return get(x.left, key);
        else if (cmp > 0) return get(x.right, key);
        else return x.val;
    }

    public void put(Key key, Value val) {
        root = put(root, key, val);
    }

    private Node put(Node x, Key key, Value val) {
        if (x == null) {
            N++;
            return new Node(key, val);
        }
        int cmp = key.compareTo(x.key);
        if (cmp < 0) x.left = put(x.left, key, val);
        else if (cmp > 0) x.right = put(x.right, key, val);
        else if (cmp == 0) x.val = val;
        return x;
    }

    public boolean contains(Key key) {
        return get(key) != null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public int size() {
        return N;
    }

    public BST treeify(Key[] keys) {
        BST<Key, Integer> bst = new BST<>();
        for (Key key : keys) {
            if (key  == null) break;
            bst.put(key, 0);
        }
        return bst;
    }

    public Node min() {
        return min(root);
    }

    private Node min(Node x) {
        if (x.left != null) return min(x.left);
        else return x;
    }

    public void delete(Key key) {
        root = delete(root, key);
    }

    private Node delete(Node x, Key key) {
        if (x == null) return null;
        int cmp = key.compareTo(x.key);
        if (cmp < 0) x.left = delete(x.left, key);
        else if (cmp > 0) x.right = delete(x.right, key);
        else {
            if (x.left == null) {
                N--;
                return x.right;
            }
            if (x.right == null) {
                N--;
                return x.left;
            }
            Node successor = min(x.right);
            x.key = successor.key;
            x.val = successor.val;
            x.right = delete(x.right, successor.key);
        }
        return x;
    }

    public void printKeys() {
        printKeys(root);
    }

    private void printKeys(Node x) {
        if (x == null) return;
        printKeys(x.left);
        System.out.println(x.key);
        printKeys(x.right);
    }

    public void balance() {
        Node[] nodes = new BST.Node[N];
        storeNodes(root, nodes, 0);
        root = balance(nodes, 0, N - 1);
    }

    private int storeNodes(Node x, Node[] nodes, int i) {
        if (x == null) return i;

        i = storeNodes(x.left, nodes, i);
        nodes[i] = x;
        i++;
        return storeNodes(x.right, nodes, i);
    }

    private Node balance(Node[] nodes, int low, int high) {
        if (low > high) return null;

        int mid = low + (high - low) / 2;
        Node x = nodes[mid];
        x.left = balance(nodes, low, mid - 1);
        x.right = balance(nodes, mid + 1, high);
        return x;
    }

    public int height() {
        return height(root);
    }

    private int height(Node x) {
        if (x == null) return -1;
        return 1 + Math.max(height(x.left), height(x.right));
    }

    public static void main(String[] args) {
        BST<Integer, String> bst = new BST<>();
        System.out.println(bst.isEmpty()); // true
        System.out.println(bst.size()); // 0
        System.out.println(bst.height()); // -1
        System.out.println(bst.get(3)); // null
        System.out.println(bst.contains(3)); // false
        bst.printKeys();
        bst.balance();
        bst.delete(3);
        System.out.println(bst.height()); // -1

        bst.put(3, "a");
        System.out.println(bst.height()); // 0
        bst.put(1, "b");
        System.out.println(bst.height()); // 1
        bst.put(2, "c");
        bst.put(5, "e");
        System.out.println(bst.height()); // 2
        System.out.println(bst.size()); // 4
        System.out.println(bst.isEmpty()); // false
        System.out.println(bst.get(2)); // c
        System.out.println(bst.contains(5)); // true
        System.out.println(bst.contains(9)); // false

        bst.put(2, "updated");
        System.out.println(bst.get(2)); // updated
        System.out.println(bst.size()); // 4
        System.out.println(bst.height()); // 2
        bst.delete(3);
        System.out.println(bst.contains(3)); // false
        System.out.println(bst.size()); // 3
        System.out.println(bst.height()); // 2
        bst.delete(3);
        System.out.println(bst.size()); // 3
        bst.balance();
        System.out.println(bst.height()); // 1
        System.out.println(bst.get(2)); // updated
        bst.delete(1);
        bst.delete(5);
        System.out.println(bst.height()); // 0
        bst.delete(2);
        System.out.println(bst.height()); // -1
        System.out.println(bst.isEmpty()); // true

        BST<Integer, Integer> ascending = new BST<>();
        BST<Integer, Integer> descending = new BST<>();
        for (int i = 1; i <= 7; i++) {
            ascending.put(i, 0);
            descending.put(8 - i, 0);
        }
        System.out.println(ascending.height()); // 6
        System.out.println(descending.height()); // 6
        ascending.balance();
        System.out.println(ascending.height()); // 2

        Integer[] keys = {4, 2, 6, 1, 3, 5, 7, 4};
        BST<Integer, Integer> tree = ascending.treeify(keys);
        System.out.println(tree.height()); // 2
        System.out.println(tree.size()); // 7
        for (int i = 1; i <= 7; i++) {
            System.out.println(tree.get(i)); // 0
        }
        tree.printKeys(); // 1 through 7
    }
}
