
import java.util.Scanner;
 /*
 Student Name: John Yuri B. Quizon
 Course: BS Information Technology
 Activity: Java Method 
 Exercise: Exercise 3
 Description:  Calculate the average of three grades and display the student's remarks and equivalent grade.
 
 */
public class Method {
 
    public static double getAverage(double gr1, double gr2, double gr3) {
        double ave = (gr1 + gr2 + gr3) / 3;
        return ave;
    }
 
    public static String getRemarks(double ave) {
        String remarks;
 
        if (ave >= 60) {
            remarks = "Passed";
        } else {
            remarks = "Failed";
        }
 
        return remarks;
    }
 
 
    public static void studyInfo(String studentNumber, String studentName, String course, String yearLevel) {
 
        System.out.println("\n STUDENT INFORMATION\n");
        System.out.println("Student Number : " + studentNumber);
        System.out.println("Student Name   : " + studentName);
        System.out.println("Course         : " + course);
        System.out.println("Year Level     : " + yearLevel);
 
    }
 
    public static String getEquiv(double ave) {
        String equiv;
 
        if (ave >= 90) {
            equiv = "A";
        } else if (ave >= 83) {
            equiv = "B";
        } else if (ave >= 75) {
            equiv = "C";
        } else if (ave >= 60) {
            equiv = "D";
        } else {
            equiv = "F";
        }
 
        return equiv;
    }
 
    public static void displayResult(double tempAve) {
        double a = tempAve;
        String remarks = getRemarks(a);
        String equiv = getEquiv(a);
 
        System.out.println("GRADE RESULT\n");
        System.out.println("Average        : " + a);
        System.out.println("Remarks        : " + remarks);
        System.out.println("Equivalent     : " + equiv);
 
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        System.out.println("--------------------------------");
 
        System.out.print("Enter Student Number: ");
        String studentNumber = sc.nextLine();
       
        System.out.print("Enter Student Name  : ");
        String studentName = sc.nextLine();
 
        System.out.print("Enter Course        : ");
        String course = sc.nextLine();
 
        System.out.print("Enter Year Level    : ");
        String yearLevel = sc.nextLine();
 
        studyInfo(studentNumber, studentName, course, yearLevel);
 
        System.out.print("\nEnter the first grade: ");
        double grade1 = sc.nextDouble();
 
        System.out.print("Enter the second grade : ");
        double grade2 = sc.nextDouble();
 
        System.out.print("Enter the third grade  : ");
        double grade3 = sc.nextDouble();
 
        System.out.println("--------------------------------");
 
        double ave = getAverage(grade1, grade2, grade3);
       
        displayResult(ave);
 
        sc.close();
    }
}
