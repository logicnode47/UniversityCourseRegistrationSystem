// Name Surname: Furkan Bozkurt
// Student ID: 240444038
public class RegistrationRequest {
    private  int studentId ;
    private String courseCode ;
    private long requestTime ;


    //This constructor sets the request information.
    public RegistrationRequest(int studentId , String courseCode , long requestTime){
        this.studentId = studentId ;
        this.courseCode = courseCode;
        this.requestTime = requestTime;

    }
    //This method prints the request information.
    public void printInfo(){
        System.out.println("Student ID: " + studentId);
        System.out.println("Course Code: " + courseCode);
        System.out.println("Request Time: " + requestTime);
    }

}
