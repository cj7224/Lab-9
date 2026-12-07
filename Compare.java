import java.util.Scanner;

public class Compare {
    public static void main(String[] args) {
        BST<String, Integer> bst = new BST<>();
        LLRB<String, Integer> llrb = new LLRB<>();
        Scanner input = new Scanner(System.in);

        while (input.hasNext()) {
            String key = input.next();
            bst.put(key, 0);
            llrb.put(key, 0);
        }
        input.close();

        System.out.println("Total number of keys: " + bst.size());
        System.out.println("BST height: " + bst.height());
        System.out.println("LLRB height: " + llrb.totalHeight());
    }
}
