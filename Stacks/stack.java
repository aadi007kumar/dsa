package Stacks;
class Stacks{

    private Node top;
    private int height;
    class Node{
        int value;
        Node next;
    
        public Node(int value){
            this.value=value;
        }
    }
    public Stacks(int value){
        Node newNode = new Node(value);
        top = newNode; 
        height=1;
    }
    public void printStack(){
        Node temp = top;
        while(temp!=null){
            System.out.println(temp.value);
            temp=temp.next;
        }
    }
    public void getTop(){
        if(height==0) System.out.println("Stack is empty!");
        else System.out.println("Top element: " + top.value);
    }
    public void getLength(){
        System.out.println("Length: " + height);
    }
    public void push(int value){
        Node newNode = new Node(value);
        if(height==0){
            top=newNode;
        }else{
            newNode.next=top;
            top=newNode;
        }
        height++;
    }
    public Node pop(){
        if(height==0) return null;
        Node temp = top;
        top=top.next;
        temp.next=null;
        height--;
        return temp;
    }
    
}

public class stack {
    public static void main(String[] args){
        Stacks st = new Stacks(6);
        st.push(2);
        st.push(7);
        st.push(8);
        st.push(4);
        st.pop();
        
        
        st.printStack();
    }

}
