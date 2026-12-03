class Node {
    int key;
    int val;
    Node next;
    Node prev;

    public Node(int key , int val){
        this.key=key;
        this.val=val;
        next=null;
        prev=null;
    }
}
class LRUCache {
    int size;
    Node head;
    Node tail;
    Map<Integer,Node>mp;

    public LRUCache(int capacity) {
        size=capacity;
        mp=new HashMap<>();
        head=new Node(-1,-1);
        tail=new Node(-1,-1);
        head.next=tail;
        tail.prev=head;
    }
    
    public int get(int key) {
        if(!mp.containsKey(key)) return -1;
        Node node=mp.get(key);
        // remove node - link prev and next node
        removeNode(node);
        // inseart after head
        inseartAfterHead(node);

        return node.val;
    }
    
    public void put(int key, int value) {
        if(mp.containsKey(key)){
            Node node = mp.get(key);
            // remove node - link prev and next node
            removeNode(node);
            // inseart after head
            inseartAfterHead(node);
            node.val=value;
        } else if(size==0){
                Node node = new Node(key,value);
                Node prevTOTail = tail.prev;
                removeNode(prevTOTail);
                inseartAfterHead(node);
                mp.put(key,node);
                mp.remove(prevTOTail.key);
        } else {
             Node node = new Node(key,value);
             inseartAfterHead(node);
             mp.put(key,node);
             size--;
        }
        
    }

    private Node removeNode(Node node){
        Node prev = node.prev;
        Node next = node.next;
        prev.next=next;
        next.prev=prev;
        // node.next = null;
        // node.prev=null;
        return node;
    }

    private void inseartAfterHead(Node node){
        node.next = head.next;
        node.prev = head;
        head.next = node;
        node.next.prev=node;
    }
}
