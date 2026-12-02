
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

class LFUCache {
    HashMap<Integer, Node> mp;
    HashMap<Integer, Dll> freq;
    int minFreq;
    int max;

    public LFUCache(int capacity) {
        freq = new HashMap<>();
        mp = new HashMap<>();
        minFreq = 1;
        max = capacity;
    }

    public int get(int key) {
        if (!mp.containsKey(key))
            return -1;

        Node n = mp.get(key);
        Dll ls = freq.get(n.freq);
        ls.remove(n);

        if (n.freq == minFreq && ls.isEmpty())
            minFreq++;

        increaseFreq(n);
        return n.val;
    }

    void increaseFreq(Node n) {
        int newFreq = n.freq + 1;
        n.freq = newFreq;

        if (!freq.containsKey(newFreq)) {
            freq.put(newFreq, new Dll());
        }

        freq.get(newFreq).add(n);
    }

    public void put(int key, int value) {
        if(max == 0) return ;
        if (mp.containsKey(key)) {
            Node n = mp.get(key);
            Dll ls = freq.get(n.freq);
            ls.remove(n);

            if (n.freq == minFreq && ls.isEmpty())
                minFreq++;

            n.val = value;
            increaseFreq(n);
            return;
        }

        if (mp.size() >= max) {
            int val = freq.get(minFreq).removeFirst();
            mp.remove(val);
        }

        Node node = new Node(key, value);

        if (!freq.containsKey(node.freq)) {
            freq.put(node.freq, new Dll());
        }

        freq.get(node.freq).add(node);
        minFreq = node.freq;
        mp.put(key, node);
    }
}

/**
 * Your LFUCache object will be instantiated and called as such:
 * LFUCache obj = new LFUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */