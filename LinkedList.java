class LinkedListImpl{
    
    private Node head;
    private Node tail;
    private int length=0;
    class Node{
        int value;
        Node next;
        public Node(int value){
            this.value=value;
        }
    }

    public LinkedListImpl(){
        //Node newNode = new Node();
        // head = newNode;
        // tail = newNode;
        //Length = 1;
        
    }

    public void getHead(){
        System.out.println("Head: " + head.value);
    }
    public void getTail(){
        System.out.println("Tail: " + tail.value);
    }
    public void getLength(){
        System.out.println("Length: " + length);
    }

    public void printList(){
        Node temp = head;
        while(temp != null){
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public void append(int value){
        Node newNode = new Node(value);
        if(head==null){
            head = newNode;
            tail = newNode;
            length++;
        }else{
            // else branch when list already has at least one node
            tail.next = newNode; // link current last node to the new node
            tail = newNode;      // move tail reference to the new last node
            
        }
        length++;
    }

    public Node removeLast(){
        if(head==null) return null;
        Node temp = head;
        Node pre = head;
        while(temp.next != null){
            pre = temp;
            temp = temp.next;
        }
        tail = pre;
        tail.next = null;
        length--;
        if(head.next==null){
            Node only = head;
            head = null;
            tail = null;
            return only;
        }
        return temp;
    }

    public void prepend(int value){
        Node newNode = new Node(value);
        if(head == null){
            head = newNode;
            tail = newNode;
        }else{
            newNode.next = head;
            head = newNode;
        }
        length++;
    }

    public Node removeFirst(){
        if(head == null) return null;
        Node temp = head;
        
        if(head == tail){
            head = null;
            tail = null;
        }else{
            head = head.next;
        }
            
        temp.next = null;
        length--;
        return temp;
            
            
    }


    public Node get(int index){
        if(index <0 || index >= length){
            return null;
        }
        Node temp = head;
        for(int i = 0;i<index;i++){
            temp = temp.next;
        }
        return temp;
    }

    public boolean set(int index, int value){
        Node temp = get(2);
        if(temp == null) return false;
        temp.value = value;
        return true;
    }

    public boolean insert(int index, int value){
        Node newNode = new Node(value);
        if(index < 0 || index >= length){
            return false;
        }
        if(index == 0){
            prepend(value);
            return  true;
        }
        if(index == length){
            append(value);
            return true;
        }
        Node temp = get(index-1);
        newNode.next = temp.next;
        temp.next = newNode;
        return true;
    }
}



public class LinkedList {
    public static void main(String[] args){
        LinkedListImpl myLinkedList = new LinkedListImpl();
        
        
        myLinkedList.append(2);
        
        myLinkedList.append(11);
        
        myLinkedList.prepend(22);
        
        //myLinkedList.removeLast();

        myLinkedList.printList();
        

        
       
    }
}
