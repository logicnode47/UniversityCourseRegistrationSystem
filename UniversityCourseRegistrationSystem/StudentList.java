// Name Surname: Furkan Bozkurt
// Student ID: 240444038
//This class manages students using linked list.
public class StudentList {
    private class Node{
        Student data;
        Node next;

        Node(Student student){
            data = student;
            next = null ;

        }
    }
    private Node head;
    public StudentList() {
        head = null ;
    }
    //This method adds a student to the end of the list.
    public void addStudent(Student s){
        Node newNode = new Node(s);
        if(head == null){
            head = newNode;
        }else{
           Node current = head ;
           while (current.next != null) {
               current = current.next;
           }
           current.next = newNode ;


        }

    }
    //This method removes a student by ID.
    public void removeStudent(int id){
        if(head == null){
            return;
        }
        if(head.data.getStudentId() == id ){
            head = head.next;
            return;
        }
        Node current = head;
        while(current.next != null && current.next.data.getStudentId() != id){
            current = current.next;
        }
        if(current.next != null){
            current.next = current.next.next;
        }
    }
    //This method prints list.
    public void printList(){
        Node current = head ;
        while(current != null){
            current.data.printInfo();
            current = current.next;
        }
    }
    //This method finds and returns a student by ID.
    public Student findStudent(int id ){
        Node current = head ;
        while(current != null){
            if (current.data.getStudentId() == id){
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
    //This method sorts the students by using GPA.
    public void sortByGpa(){
        Node sorted = null;
        Node current = head;

        while(current != null){
            Node next = current.next;

            if(sorted==null || current.data.getGpa() > sorted.data.getGpa()){

                current.next = sorted;
                sorted = current;
            }
            else {
                Node temp = sorted;

                while(temp.next != null && temp.next.data.getGpa() >= current.data.getGpa()){
                    temp = temp.next;
                }

                current.next = temp.next;
                temp.next = current;
            }
            current = next ;
        }
        head = sorted;
    }

}
