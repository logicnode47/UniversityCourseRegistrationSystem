// Name Surname: Furkan Bozkurt
// Student ID: 240444038
public class UniversitySystem {
    private StudentList students;
    private RegistrationQueue registrations ;
    private DropStack drops;

    public UniversitySystem(){
        students = new StudentList();
        registrations = new RegistrationQueue();
        drops = new DropStack();

    }
    //This method adds a new student.
    public void addStudent(Student student){
        students.addStudent(student);
    }
    //This method adds a new registration request.
    public void addRegistrationRequest(RegistrationRequest request){
        registrations.enqueue(request);
    }
    //This method adds a new drop record.
    public void addDropRecord(DropRecord record){
        drops.push(record);
    }
    //This method processes a registration request.
    public void processRegistrationRequest(){
        RegistrationRequest request = registrations.dequeue();

        if(request != null){
            System.out.println("Processing registration request: ");
            request.printInfo();
        } else {
            System.out.println("No registration requests to process: ");
        }
    }
    //This method prints the system state.
    public void printSystemState(){
        System.out.println("=====UNIVERSITY SYSTEM STATE====");

        System.out.println("Students:");
        students.printList();
        System.out.println("Registration Queue:");
        registrations.printQueue();
        System.out.println("Drop Stack:");
        drops.printStack();
    }
    //This method prints students sorted.
    public void printStudentsSorted(){
        students.sortByGpa();
        System.out.println("Students sorted");
        students.printList();
    }

}
