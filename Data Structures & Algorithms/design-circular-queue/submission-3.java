class Node{
    int val;
    Node next;

    Node(int val){
        this.val=val;
        next=null;
    }
}
// solution 2 using singly linked list
class MyCircularQueue {
    int size;
    Node left , right;

    public MyCircularQueue(int k) {
        size = k;
        left = new Node(0);
        right = left;
    }
    
    public boolean enQueue(int value) {
        if(isFull()) return false;

        right.next=new Node(value);
        right=right.next;
        size--;
        return true;
    }
    
    public boolean deQueue() {
        if(isEmpty()) return false;
        left=left.next;
        size++;
        return true;
    }
    
    public int Front() {
        if(isEmpty()) return -1;
        return left.next.val;
    }
    
    public int Rear() {
        if(isEmpty()) return -1;

        return right.val;
    }
    
    public boolean isEmpty() {
        return left.next==null;
    }
    
    public boolean isFull() {
        return size==0;
        
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */