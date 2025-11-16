import java.util.ArrayList;

public class DataStructuresDemo {

    // ============================
    //        MIN-HEAP CLASS
    // ============================
    public static class MinHeap {

        private ArrayList<Integer> heap;

        public MinHeap() {
            heap = new ArrayList<>();
        }

        public void insert(int value) {
            heap.add(value);
            siftUp(heap.size() - 1);
        }

        public int extractMin() {
            if (heap.isEmpty()) return -1;

            int min = heap.get(0);
            int last = heap.remove(heap.size() - 1);

            if (!heap.isEmpty()) {
                heap.set(0, last);
                siftDown(0);
            }

            return min;
        }

        private void siftUp(int i) {
            int parent = (i - 1) / 2;

            while (i > 0 && heap.get(i) < heap.get(parent)) {
                int temp = heap.get(i);
                heap.set(i, heap.get(parent));
                heap.set(parent, temp);

                i = parent;
                parent = (i - 1) / 2;
            }
        }

        private void siftDown(int i) {
            int left, right, smallest;

            while (true) {
                left = 2 * i + 1;
                right = 2 * i + 2;
                smallest = i;

                if (left < heap.size() && heap.get(left) < heap.get(smallest)) {
                    smallest = left;
                }

                if (right < heap.size() && heap.get(right) < heap.get(smallest)) {
                    smallest = right;
                }

                if (smallest == i) break;

                int temp = heap.get(i);
                heap.set(i, heap.get(smallest));
                heap.set(smallest, temp);

                i = smallest;
            }
        }
    }


    // ============================
    //       SPLAY TREE CLASS
    // ============================
    public static class SplayTree {

        class Node {
            int key;
            Node left, right;

            Node(int k) { key = k; }
        }

        private Node root;

        private Node rightRotate(Node x) {
            Node y = x.left;
            x.left = y.right;
            y.right = x;
            return y;
        }

        private Node leftRotate(Node x) {
            Node y = x.right;
            x.right = y.left;
            y.left = x;
            return y;
        }

        private Node splay(Node root, int key) {
            if (root == null || root.key == key) return root;

            if (key < root.key) { // Left subtree
                if (root.left == null) return root;

                if (key < root.left.key) { 
                    root.left.left = splay(root.left.left, key);
                    root = rightRotate(root);
                }
                else if (key > root.left.key) { 
                    root.left.right = splay(root.left.right, key);
                    if (root.left.right != null)
                        root.left = leftRotate(root.left);
                }

                return (root.left == null) ? root : rightRotate(root);
            }
            else { // Right subtree
                if (root.right == null) return root;

                if (key > root.right.key) { 
                    root.right.right = splay(root.right.right, key);
                    root = leftRotate(root);
                }
                else if (key < root.right.key) { 
                    root.right.left = splay(root.right.left, key);
                    if (root.right.left != null)
                        root.right = rightRotate(root.right);
                }

                return (root.right == null) ? root : leftRotate(root);
            }
        }

        public void insert(int key) {
            if (root == null) {
                root = new Node(key);
                return;
            }

            root = splay(root, key);

            if (root.key == key) return;

            Node newNode = new Node(key);

            if (key < root.key) {
                newNode.right = root;
                newNode.left = root.left;
                root.left = null;
            } else {
                newNode.left = root;
                newNode.right = root.right;
                root.right = null;
            }

            root = newNode;
        }

        public boolean search(int key) {
            root = splay(root, key);
            return root != null && root.key == key;
        }
    }


    // ============================
    //         MAIN METHOD
    // ============================
    public static void main(String[] args) {

        // ----- Min Heap Test -----
        System.out.println("=== Min Heap Demo ===");
        MinHeap heap = new MinHeap();
        heap.insert(10);
        heap.insert(3);
        heap.insert(15);
        heap.insert(1);

        System.out.println("Extracted Min: " + heap.extractMin());


        // ----- Splay Tree Test -----
        System.out.println("\n=== Splay Tree Demo ===");
        SplayTree tree = new SplayTree();
        tree.insert(20);
        tree.insert(10);
        tree.insert(30);
        tree.insert(5);

        boolean found = tree.search(10);
        System.out.println("Search for 10: " + found);
    }
}
