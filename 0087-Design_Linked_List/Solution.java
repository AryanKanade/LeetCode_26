class MyLinkedList {

    class Node {
        int val;
        Node next;

        Node(int val){
            this.val = val;
            this.next = null;
        }
    }

    Node head;
    public MyLinkedList() {
        head = null;
    }
    
    public int get(int index) {
        if(head == null){
            return -1;
        }
        Node temp = head;
        int count = 0;
        while(count != index && temp != null){
            temp = temp.next;
            count++;
        }
        if(temp == null){
            return -1;
        }
        return temp.val;
    }
    
    public void addAtHead(int val) {
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
    }
    
    public void addAtTail(int val) {
        Node newNode = new Node(val);
        Node temp = head;
        if(head == null){
            head = newNode;
            return;
        }
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
    }
    
    public void addAtIndex(int index, int val) {
        if(index < 0)return;

        Node newNode = new Node(val);
        Node dummy = new Node(0);
        dummy.next = head;

        Node temp = dummy;
        int count = 0;

        while(count < index && temp.next != null){
            temp = temp.next;
            count++;
        }

        if(count == index){
            newNode.next = temp.next;
            temp.next = newNode;
            head = dummy.next;
        }
    }
    
    public void deleteAtIndex(int index){
        if(index < 0) return;
        Node temp = head;
        if(head == null){
            return;
        }
        if(index == 0){
            head = head.next;
            return;
        }
        int count = 0;
        while(count != index-1 && temp != null){
            temp = temp.next;
            count++;
        }
        if(temp == null || temp.next == null){
            return;
        }
        temp.next = temp.next.next;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */