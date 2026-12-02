

class Node {
    int key;
    int val;
    int freq = 1;
    Node prev;
    Node next;

    Node(int key, int val) {
        this.key = key;
        this.val = val;
    }
}

class Dll {
    Node head;
    Node tail;

    Dll() {
        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    int removeFirst() {
        int key = head.next.key;
        Node next = head.next.next;
        next.prev = head;
        head.next = next;

        return key;
    }

    void add(Node node) {
        Node prev = tail.prev;
        prev.next = node;
        node.prev = prev;

        node.next = tail;
        tail.prev = node;
    }

    boolean isEmpty() {
        return head.next == tail;
    }
}

class LRUCache {
    HashMap<Integer, Node> mp;
    Dll ls = new Dll();
    int cnt = 0;
    int max;

    public LRUCache(int capacity) {
        ls = new Dll();
        mp = new HashMap<>();

        max = capacity;
    }

    public int get(int key) {
        if (!mp.containsKey(key))
            return -1;

        Node n = mp.get(key);
        ls.remove(n);
        ls.add(n);
        return n.val;
    }

    public void put(int key, int value) {
        if (max == 0)
            return;
        if (mp.containsKey(key)) {
            Node n = mp.get(key);
            n.val = value;
            ls.remove(n);
            ls.add(n);

            return;
        }

        if (cnt >= max) {
            int val = ls.removeFirst();
            mp.remove(val);
        }

        Node node = new Node(key, value);

        ls.add(node);
        cnt++;
        mp.put(key, node);
    }
}