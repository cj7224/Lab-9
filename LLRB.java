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

    public static void main(String[] args) {
        LLRB<Integer, String> tree = new LLRB<>();
        System.out.println(tree.isEmpty()); // true
        System.out.println(tree.size()); // 0
        System.out.println(tree.get(3)); // null
        System.out.println(tree.contains(3)); // false
        System.out.println(tree.totalHeight()); // -1
        tree.visualize(); // Empty tree

        tree.put(3, "a");
        System.out.println(tree.isEmpty()); // false
        System.out.println(tree.size()); // 1
        System.out.println(tree.get(3)); // a
        System.out.println(tree.contains(3)); // true
        System.out.println(tree.totalHeight()); // 0
        tree.visualize(); // Black 3

        tree.put(1, "b");
        System.out.println(tree.totalHeight()); // 1
        tree.visualize(); // Black 3 with Red 1 on the next level

        tree.put(2, "c");
        tree.put(5, "e");
        System.out.println(tree.size()); // 4
        System.out.println(tree.get(3)); // a
        System.out.println(tree.get(1)); // b
        System.out.println(tree.get(2)); // c
        System.out.println(tree.get(5)); // e
        System.out.println(tree.get(9)); // null
        System.out.println(tree.contains(9)); // false
        System.out.println(tree.totalHeight()); // 2
        tree.visualize();
        // Level 0: Black 2
        // Level 1: Black 1, Black 5
        // Level 2: Red 3

        tree.put(2, "updated");
        System.out.println(tree.get(2)); // updated
        System.out.println(tree.size()); // 4
        System.out.println(tree.totalHeight()); // 2
        tree.visualize(); // Same keys and colors as before
        System.out.println(tree.size()); // 4
        System.out.println(tree.get(2)); // updated

        int[][] orders = {{1, 2, 3}, {3, 2, 1}, {3, 1, 2}, {1, 3, 2}};
        for (int i = 0; i < orders.length; i++) {
            LLRB<Integer, Integer> rotation = new LLRB<>();
            for (int key : orders[i]) {
                rotation.put(key, key * 10);
            }
            System.out.println(rotation.size()); // 3
            System.out.println(rotation.totalHeight()); // 1
            for (int key = 1; key <= 3; key++) {
                System.out.println(rotation.get(key)); // 10, 20, 30
            }
            rotation.visualize();
            // Level 0: Black 2
            // Level 1: Black 1, Black 3
        }

        LLRB<String, Integer> letters = new LLRB<>();
        String[] keys = {"E", "C", "T", "A"};
        for (int i = 0; i < keys.length; i++) {
            letters.put(keys[i], i);
        }
        System.out.println(letters.size()); // 4
        System.out.println(letters.get("A")); // 3
        System.out.println(letters.contains("T")); // true
        System.out.println(letters.contains("Z")); // false
        System.out.println(letters.totalHeight()); // 2
        letters.visualize();
        // Level 0: Black E
        // Level 1: Black C, Black T
        // Level 2: Red A

        LLRB<Integer, Integer> ascending = new LLRB<>();
        LLRB<Integer, Integer> descending = new LLRB<>();
        for (int i = 1; i <= 1000; i++) {
            ascending.put(i, i);
            descending.put(1001 - i, 1001 - i);
        }
        System.out.println(ascending.size()); // 1000
        System.out.println(descending.size()); // 1000
        System.out.println(ascending.totalHeight()); // 9
        System.out.println(descending.totalHeight()); // 14
        boolean correct = true;
        for (int i = 1; i <= 1000; i++) {
            if (!Integer.valueOf(i).equals(ascending.get(i))) correct = false;
            if (!Integer.valueOf(i).equals(descending.get(i))) correct = false;
        }
        System.out.println(correct); // true

        LLRB<Integer, Integer> levels = new LLRB<>();
        for (int i = 1; i <= 15; i++) {
            levels.put(i, 0);
        }
        System.out.println(levels.totalHeight()); // 3
        levels.visualize();
        // Level 0: Black 8
        // Level 1: Black 4, Black 12
        // Level 2: Black 2, Black 6, Black 10, Black 14
        // Level 3: Black 1, Black 3, Black 5, Black 7, Black 9, Black 11, Black 13, Black 15
    }
}
