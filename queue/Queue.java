package queue;
class QueueImpl{
    private Node first;
    private Node last;
    private int length;
    class Node{
        int value;
        Node next;
        public Node(int value){
            this.value=value;
        }
    }
    public QueueImpl(int value){
        Node newNode = new Node (value);
        first = newNode;
        last = newNode;
        length=1;
    }
    public void printqueue(){
        Node temp=first;
        if(length==0) System.out.println("Queue is empty.");
        else{
            while(temp!=null){
                System.out.println(temp.value);
                temp=temp.next;
            }
        }
    }
    public void getFirst(){
        System.out.println("First value: " + first.value);
    }
    public void getLast(){
        System.out.println("Last value: " + last.value);
    }
    public void getLength(){
        System.out.println("Length: " + length);
    }

    public void enqueue(int value){
        Node newNode = new Node(value);
        if(length==0){
            first=newNode;
            last = newNode;
        }else{
            last.next=newNode;
            last=newNode;
        }
        length++;
    }
    
    public Node dequeue(){
        if(length==0) return null;
        Node temp=first;
        if(length==1){
            first=null;
            last=null;
        }else{
            first=first.next;
            temp.next=null;
        }
        length--;
        return temp;
    }
            
}

public class Queue {
    public static void main(String[] args){
        QueueImpl myQueue = new QueueImpl(7);
        myQueue.getFirst();
        myQueue.getLast();
        myQueue.getLength();
        myQueue.printqueue();
        
    }
    
}
