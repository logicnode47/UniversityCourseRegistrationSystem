//Name Surname : Furkan Bozkurt
//Date : 10.12.2026

//This class stores information about a dropped course.
public class DropRecord {
    private int studentId ;
    private String courseCode;
    private long dropTime;
    //This constructor creates a drop record with student and course details.
    public DropRecord(int studentId , String courseCode , long dropTime){
        this.studentId = studentId;
        this.courseCode = courseCode;
        this.dropTime = dropTime;

    }
    //This method prints the drop record.
    public void printInfo(){
        System.out.println("Student ID: " + studentId);
        System.out.println("Course Code: " + courseCode);
        System.out.println("Drop time: " + dropTime);
    }


}
