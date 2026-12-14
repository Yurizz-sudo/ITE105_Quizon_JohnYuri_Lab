
import java.util.Scanner;
  /*
 Student Name: John Yuri B. Quizon
 Course: BS Information Technology
 Activity: Java 3D Array 
 Exercise: Exercise 1
 Description: Store eight numbers in a 3D array, calculate their total, and add 1,000.
 
 */
public class ThreeDim {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
        char again;
 
        do {
            int[][][] threeDim = new int[2][2][2];
            int total = 0;
 
            System.out.println("Enter the values for 3D Array:");
 
            for (int l = 0; l < threeDim.length; l++) {
                System.out.println("Layer[" + (l + 1) + "]: ");
 
                for (int r = 0; r < threeDim[l].length; r++) {
                    for (int c = 0; c < threeDim[l][r].length; c++) {
 
                        System.out.print("Element[" + l + "][" + r + "][" + c + "]: ");
                        threeDim[l][r][c] = sc.nextInt();
 
                        total += threeDim[l][r][c];
                    }
                }
            }
 
            System.out.println("\nThe array has 8 number of elements.");
 
            total += 1000;
 
            System.out.println("The total is... " + total);
 
            System.out.print("Do you want to try again? [Y/N]: ");
            again = sc.next().charAt(0);
 
        } while (again == 'Y' || again == 'y');
 
        sc.close();
    }
}

