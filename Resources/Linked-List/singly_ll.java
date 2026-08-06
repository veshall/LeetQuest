public class SinglyLinkedList{
    private Node head;
    private Node tail;
    private int size;

    // constructor for initiating values...
    public SinglyLinkedList(){
        this.size = 0;
    }

    // a container/box which track record of value and reference to next container/box
    private class Node{
        int value;
        Node next;

        public Node(int val){
            this.value = val;
        }

        public Node(int val , Node next){
            this.value = val;
            this.next = next;
        }
    }

    // Insert First Node...
    public void insertFirst(int val){
        Node node = new Node(val);
        node.next = head;
        head = node;

        if(tail == null){
            tail = head;
        }
        size++;
    }

    // Insert Last Node...
    public void insertLast(int val){
        if(tail == null){
            return insertFirst(val);
        }
        Node node = new Node(val);
        tail.next = node;
        tail = node;
        size++;
    }

    // Insert at particular index...
    public void insertAt(int val , int index){
        if(index == 0){
            return insertFirst(val);
        };
        if(index == size){
            return insertLast(val);
        };

        Node temp = head;

        for(int i = 1 ; i < index ; i++){
            temp = temp.next;
        }

        Node node = new Node(val , temp.next);
        temp.next = node;
        size++;
    }
    
    // Get any node via index provided...
    public Node getNode(int index){
        Node temp = head;

        for(int i = 0 ; i < index ; i++){
            temp = temp.next;
        };
        return temp;
    }

    // Get any node via value provided...
    public Node find(int val){
        Node node = head;
        while(node != null){
            if(node.value == val){
                return node;
            };
            node = node.next;
        }
        return null;
    }

    // Delete first node...
    public int deletefirst(){
        int val = head.value;
        head = head.next;

        if(head == null){
            tail = null;
        }
        size--;
        return val;
    }

    // Delete last node...
    public int deleteLast(){
        if(size <= 1){
            return deletefirst();
        };

        Node secondLast = getNode(size - 2);
        int val = tail.value;
        tail = secondLast;
        tail.next = null;
        size--;
        return val;
    }

    // Delete a particular node...
    public int deleteAt(int index){
        if(index == 0){
            return deletefirst(); 
        };
        if(index == size - 1){
            return deleteLast();
        };

        Node prevNode = getNode(index - 1);
        int val = prevNode.next.value;
        prevNode.next = prevNode.next.next;
        size--;
        return val;
    }


    // Display Linked List...
    public void displayLinkedList(){
        Node temp = head;

        while(temp != null){
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }

        System.out.print("END");
    }
}