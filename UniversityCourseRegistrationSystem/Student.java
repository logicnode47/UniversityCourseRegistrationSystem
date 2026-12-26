// Name Surname: Furkan Bozkurt
// Student ID: 240444038
public class Student {
    private int studentId;
    private String name;
    private String department;
    private double gpa;
    private int completedCredits;
    //This consructor sets the student information.
    public Student(int studentId , String name , String department , double gpa , int completedCredits){
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
        this.completedCredits = completedCredits;

    }
    // This method prints the student information.
    public void printInfo() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + name);
        System.out.println("Student Department: " + department);
        System.out.println("Student Gpa: " + gpa);
        System.out.println("Student Completed Credits: " + completedCredits );
    }
    // This method returns the Student ID.
    public int getStudentId(){
        return studentId;
    }
    public double getGpa(){
        return gpa;
    }
}
