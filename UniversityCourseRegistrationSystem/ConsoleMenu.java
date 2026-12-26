// Name Surname: Furkan Bozkurt
// Student ID: 240444038
import java.util.Scanner;
public class ConsoleMenu {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        UniversitySystem system = new UniversitySystem();
        int choice = -1;

        while(choice != 0){
            System.out.println("====UNIVERSITY REGISTRATION SYSTEM====");
            System.out.println("1.Add Student");
            System.out.println("2.Add Registration Request");
            System.out.println("3.Process Registration Request");
            System.out.println("4.Add Drop Record");
            System.out.println("5.Print System State");
            System.out.println("6.Sort Students By GPA");
            System.out.println("0.Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice){
                case 1:
                    System.out.print("Enter student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Department: ");
                    String department = scanner.nextLine();

                    System.out.print("Enter GPA: ");
                    double gpa = scanner.nextDouble();

                    System.out.print("Enter completed credits: ");
                    int credits = scanner.nextInt();

                    Student student = new Student(id , name , department , gpa , credits);
                    system.addStudent(student);

                    System.out.println("Student added succesfully.");
                    break;
                case 2:
                    System.out.print("Enter student ID: ");
                    int requestID = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter course code: ");
                    String requestCourse = scanner.nextLine();

                    System.out.print("Enter request time: ");
                    long requestTime = scanner.nextLong();

                    RegistrationRequest request = new RegistrationRequest(requestID , requestCourse , requestTime);
                    system.addRegistrationRequest(request);

                    System.out.println("Registration request added.");
                    break;
                case 3:
                    system.processRegistrationRequest();
                    break;
                case 4:
                    System.out.print("Enter student ID: ");
                    int dropID = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter course code: ");
                    String dropCourse = scanner.nextLine();

                    System.out.print("Enter drop time: ");
                    long dropTime = scanner.nextLong();
                    DropRecord record = new DropRecord(dropID , dropCourse , dropTime);
                    system.addDropRecord(record);

                    System.out.println("Drop record added.");
                    break;

                case 5:
                    system.printSystemState();
                    break;
                case 6:
                    system.printStudentsSorted();
                    break;
                case 0:
                    System.out.println("Exiting the system.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        }
    }
}
