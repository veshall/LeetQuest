public class DoublyLinkedList{
    private Node head;
    private Node tail;
    private int size;

    public DoublyLinkedList(){
        this.size = 0;
    }

    private class Node{
        int value;
        Node next;
        Node prev;

        public Node(int val){
            this.value = val;
        }

        public Node(int val , Node next , Node prev){
            this.value = val;
            this.next = next;
            this.prev = prev;
        }
    }

    public void insertAtFirst(int val){
        Node node = new Node(val);
        node.next = head;
        node.prev = null;

        if(head != null){
            head.prev = node;
        } else {
            tail = node;
        }
        
        head = node;
        size++;
    }

    public void insertAtLast(int val){
        if (tail == null) {
            insertAtFirst(val);
            return;
        } 

        Node node = new Node(val);
        tail.next = node;
        node.prev = tail;
        node.next = null;
        tail = node;
        size++;
    }

    public void insertAtIndex(int value , int index){
        if(index == 0 ){
            insertAtFirst(value);
            return;
        } else if (index == size){
            insertAtLast(value);
            return;
        }

        Node nextNode = getNodeByIndex(index);
        Node prevNode = nextNode.prev;

        Node node = new Node(value , temp.next , temp);

        prevNode.next = node;
        nextNode.prev = node;
        size++;
    }

    public Node getNodeByIndex(int index){ 
        Node temp = head;
        for(int i = 0 ; i < index ; i++){
            temp = temp.next;
        }
        return temp;
    }

    public Node getNodeByValue(int val){
        Node temp = head;
        while(temp != null){
            if(temp.value == val){
                return temp;
            }
            temp = temp.next;
        }
        return null;
    }

    public int deleteFirstNode(){
        int value = head.value;
        head = head.next;

        if (head != null) {
            head.prev = null;
        } else {
            tail = null;
        }

        size--;
        return value;
    }

    public int deleteLastNode(){
        int value = tail.value;
        tail = tail.prev;
        if (tail != null) {
            tail.next = null;
        } else {
            head = null;
        }
        size--;
        return value;
    }

    public int deleteAtIndex(int index){
        if(index == 0){
            return deleteFirstNode();
        }
        if(index == size - 1){
            return deleteLastNode();
        }

        Node node = getNodeByIndex(index);
        int value = node.value;
        node.prev.next = node.next;
        node.next.prev = node.prev;

        size--;
        return value;
    }

    public void getList(){
        Node temp = head;
        while(temp != null){
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.print("END");
    }
}