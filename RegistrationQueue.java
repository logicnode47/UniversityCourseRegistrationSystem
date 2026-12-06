public class RegistrationQueue {
    private class Node{
        RegistrationRequest data;
        Node next;

        Node(RegistrationRequest request){
            data = request;
            next = null ;

        }

    }
    private Node front ;
    private Node rear ;
    private int count ;

    public RegistrationQueue(){
        front = null;
        rear = null;
        count = 0;

    }
    public void enqueue(RegistrationRequest request){
        Node newNode = new Node(request);
        if ( front == null ){
            front = newNode;
            rear = newNode;

        }else{
            rear.next = newNode ;
            rear = newNode ;
        }
        ++count ;//increase count
    }

    public RegistrationRequest dequeue(){

        if(front == null){
            return null;
        }

        RegistrationRequest removed = front.data;
        front = front.next;
        if(front == null){
            rear = null;
        }
        --count;
        return removed;
    }

    public int size(){
        return count;
    }

    public void printQueue(){
        Node current = front ;
        while(current != null){
            current.data.printInfo();
            current = current.next;
        }
    }


}
