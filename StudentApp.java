import java.util.Scanner;

class StudentRecord {
    private String studentID;
    private String name;
    private String course;

    public StudentRecord(String studentID, String name, String course) {
        this.studentID = studentID;
        this.name = name;
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Student ID: " + studentID);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
    }
}

public class StudentApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter Student ID: ");
        String studentID = input.nextLine();
        
        System.out.println("Enter Name: ");
        String name = input.nextLine();
        
        System.out.println("Enter Course: ");
        String course = input.nextLine();
        
        StudentRecord student = new StudentRecord(studentID, name, course);
        
        System.out.println("\nStudent Details:");
        student.displayInfo();
        
        input.close();
    }
}

