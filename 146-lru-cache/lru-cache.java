class LRUCache {
    class Node{
        int key;
        int value;
        Node next,prev;
        Node(int key,int value){
            this.key = key;
            this.value = value;
        }
    }
    HashMap<Integer,Node> map = new HashMap<>();
    int capacity;
    Node head = new Node(0,0);
    Node tail = new Node(0,0);
    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }
    void remove(Node node){
        node.next.prev = node.prev;
        node.prev.next = node.next;
    }
    void insertatHead(Node node){
        node.next = head.next;
        node.prev = head;
        head.next.prev =node;
        head.next = node;
    }
    public int get(int key) {
        if(!map.containsKey(key))return -1;
        Node node = map.get(key);
        remove(node);
        insertatHead(node);
        return node.value;
        
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            Node node = map.get(key);
            remove(node);
            node.value = value;
            insertatHead(node);
        }else{
            Node node = new Node(key,value);
            map.put(key,node);
            insertatHead(node);
            if(map.size() > capacity){
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */