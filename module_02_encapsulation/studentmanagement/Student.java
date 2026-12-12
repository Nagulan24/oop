package module_02_encapsulation.studentmanagement;

public class Student {
    
    // field

    private String studentName;
    private String studentId;
    private String email;
    private double marks;

    // constructor

    public Student() {
        this("XXXX", "not assigned", "null", 0.0);
    }

    public Student(String studentName) {
        this(studentName, "not assigned", "null", 0.0);
    }

    public Student(String studentName, String studentId) {
        this(studentName, studentId, "null", 0.0);
    }

    public Student(String studentName, String studentId, String email) {
        this(studentName, studentId, email, 0.0);
    }   

    public Student( String studentName,String studentId,String email,double marks){
        if(!isValidEmail(email)){
            System.out.println("Invalid email address");
            this.email = "null";
        }else{
            this.email = email;
        }

        if(!isValidMarks(marks)){
            System.out.println("Invalid marks");
            this.marks = 0.0;
        }else{
            this.marks = marks;
        }

        if(studentName == null || studentName.isEmpty()){
            System.out.println("Invalid student name");
            this.studentName = "XXXX";
        }else{
        this.studentName = studentName;}

        if(studentId == null || studentId.isEmpty()){
            System.out.println("Invalid student id");
            this.studentId = "not assigned";
        }else{
        this.studentId = studentId;
    }}


    // behaviour

    // getter 

    public String getStudentName(){
        return studentName;
    }

    public String getStudentId(){
        return studentId;
    }

    public String getEmail(){
        return email;
    }

    public double getMarks(){
        return marks;
    }

    public void displayStudentDetails() {
        System.out.println("\nStudent Name :" + studentName);
        System.out.println("Student Id  :" + studentId);
        System.out.println("Student Email :" + email);
        System.out.println("Student Marks : " + marks + "\n");
    }
    // 1. Email validation
    public boolean isValidEmail(String email){
        if(email == null || email.isEmpty() || !email.contains("@") || !email.contains(".")){
            return false;
        }
        return true;
    }

    // 2. Marks validation
    public boolean isValidMarks(double marks){
        if(marks < 0 || marks > 100 || Double.isNaN(marks)){
            return false;
        }
        return true;
    }

    //update methods
    public void updateEmail(String email){
       if(isValidEmail(email)){
            this.email = email;
        }else{
            System.out.println("Invalid email address");
        }
    }

    public void updateMarks(double marks){
        if(isValidMarks(marks)){
            this.marks = marks;
        }else{
            System.out.println("Invalid marks");
        }
    }


}
