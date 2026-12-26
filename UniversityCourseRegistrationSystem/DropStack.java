//Name Surname : Furkan Bozkurt
//Date : 10.12.2026

//Manages dropped course records using stack .
public class DropStack {
    private class Node{
        DropRecord data;
        Node next;

        Node(DropRecord record){
            data = record ;
            next = null;
        }


    }
    private Node top ;
    public DropStack(){
        top = null;
    }
    //This method pushes a new node to the stack.
    public void push(DropRecord record){
        Node newNode = new Node(record);

        newNode.next = top;
        top = newNode;
    }
    //This method returns the value of the top element without removing.
    public DropRecord peek() {
        if(top == null){
            return null;
        }

        return top.data;
    }
    //This method prints the stack.
    public void printStack(){
        Node current = top;

        while(current != null){
            current.data.printInfo();
            current = current.next;

        }
    }
    //This method removes the top element of the stack and returns its value.
    public DropRecord pop(){
        if(top == null){
            return null;
        }
        DropRecord removed = top.data;
        top = top.next;
        return removed;
    }

}
