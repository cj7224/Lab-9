public class LLRB<Key extends Comparable<Key>, Value> {
    private static final boolean RED = true;
    private static final boolean BLACK = false;
    private Node root;
    private int N;

    private class Node {
        private Key key;
        private Value val;
        private Node left;
        private Node right;
        private boolean color;

        public Node(Key key, Value val) {
            this.key = key;
            this.val = val;
            color = RED;
        }
    }

    public LLRB() {
        root = null;
        N = 0;
    }

    public Value get(Key key) {
        return get(root, key);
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
        root.color = BLACK;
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

        if (isRed(x.right) && !isRed(x.left)) x = rotateLeft(x);
        if (isRed(x.left) && isRed(x.left.left)) x = rotateRight(x);
        if (isRed(x.left) && isRed(x.right)) flipColors(x);
        return x;
    }

    private boolean isRed(Node x) {
        if (x == null) return false;
        return x.color == RED;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        y.color = x.color;
        x.color = RED;
        return y;
    }

    private Node rotateRight(Node x) {
        Node y = x.left;
        x.left = y.right;
        y.right = x;
        y.color = x.color;
        x.color = RED;
        return y;
    }

    private void flipColors(Node x) {
        x.color = !x.color;
        x.left.color = !x.left.color;
        x.right.color = !x.right.color;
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

    public int totalHeight() {
        return totalHeight(root);
    }

    private int totalHeight(Node x) {
        if (x == null) return -1;
        return 1 + Math.max(totalHeight(x.left), totalHeight(x.right));
    }

    public void visualize() {
        if (root == null) {
            System.out.println("Empty tree");
            return;
        }
        int height = totalHeight();
        for (int i = 0; i <= height; i++) {
            System.out.print("Level " + i + ": ");
            visualize(root, i);
            System.out.println();
        }
    }

    private void visualize(Node x, int level) {
        if (x == null) return;
        if (level == 0) {
            if (x.color == RED) System.out.print("[Red " + x.key + "] ");
            else System.out.print("[Black " + x.key + "] ");
        }
        else {
            visualize(x.left, level - 1);
            visualize(x.right, level - 1);
        }
    }
