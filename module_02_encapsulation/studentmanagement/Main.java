package module_02_encapsulation.studentmanagement;

public class Main {
    public static void main(String[] args) {
        System.out.println(" STUDENT TESTING ");

        Student s1 = new Student();
        Student s2 = new Student("Arun");
        Student s3 = new Student(
            "Kumar", "S103", "example@gmail.com", 85.0
        );

        // Displaying student details
        s1.displayStudentDetails();
        s2.displayStudentDetails();
        s3.displayStudentDetails();
        

        // getter

        System.out.println("\n GETTER TESTING ");
        System.out.println("Student Name: " + s3.getStudentName());
        System.out.println("Student Id: " + s3.getStudentId());
        System.out.println("Student Email: " + s3.getEmail());
        System.out.println("Student Marks: " + s3.getMarks());

         // valid email update

        System.out.println("\n VALID EMAIL UPDATE");

        s3.updateEmail("priya123@gmail.com");

        System.out.println("Updated Email: " + s3.getEmail());

        // invalid email update

        System.out.println("\n INVALID EMAIL UPDATE ");

        s3.updateEmail("invalid-email");

        System.out.println("Email after invalid update: " + s3.getEmail());

        // valid marks update

        System.out.println("\n VALID MARKS UPDATE ");

        s3.updateMarks(95.0);

        System.out.println("Updated Marks: " + s3.getMarks());

        // invalid marks update

        System.out.println("\n INVALID MARKS UPDATE ");

        s3.updateMarks(150.0);

        System.out.println("Marks after invalid update: " + s3.getMarks());

        // multiple invalid marks

        System.out.println("\n EDGE CASE TESTING ");

        s3.updateMarks(-10.0);
        s3.updateMarks(Double.NaN);
        s3.updateMarks(Double.POSITIVE_INFINITY);

        System.out.println("Final Marks: " + s3.getMarks());

        // 9. Final student details

        System.out.println("\n FINAL STUDENT DETAILS ");

        s3.displayStudentDetails();

        //  Encapsulation demonstration

        // The following direct access is not allowed:
        // s3.marks = 100;

        // Access student data through public getter methods instead.
    }

}
