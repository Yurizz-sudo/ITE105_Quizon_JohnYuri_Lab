import java.util.Scanner;
  /*
 Student Name: John Yuri B. Quizon
 Course: BS Information Technology
 Activity: Java 2D Array
 Exercise: Exercise 2
 Description:  Calculate the sum of each row, column, and diagonal in a 3x3 array.
*/
 
public class TwoDim {
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
        char again;
 
        do {
            int[][] numbers = new int[3][3];
 
            int[] rowSum = new int[3];
            int[] columnSum = new int[3];
 
            int diagonalSum1 = 0;
            int diagonalSum2 = 0;
 
            System.out.println("Enter 9 elements:");
 
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    numbers[i][j] = sc.nextInt();
                }
            }
 
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    rowSum[i] += numbers[i][j];
                }
            }
 
 
            for (int j = 0; j < 3; j++) {
                for (int i = 0; i < 3; i++) {
                    columnSum[j] += numbers[i][j];
                }
            }
 
            for (int i = 0; i < 3; i++) {
                diagonalSum1 += numbers[i][i];
                diagonalSum2 += numbers[i][2 - i];
            }
 
 
            System.out.println("\nHere are the Numbers and the required outputs:\n");
            System.out.printf("%-12s%n", "Row Sum");
 
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    System.out.printf("%8d", numbers[i][j]);
                }
 
                System.out.printf("%12d%n", rowSum[i]);
            }
 
 
            System.out.print("\nColumn sum: ");
 
            for (int j = 0; j < 3; j++) {
                System.out.printf("%8d", columnSum[j]);
            }
 
            System.out.println("\n\nDiagonal sum 1: " + diagonalSum1);
            System.out.println("Diagonal sum 2: " + diagonalSum2);
   
            System.out.print("\nDo you want to try another input? (Y/N): ");
            again = sc.next().charAt(0);
 
        } while (again == 'Y' || again == 'y');
 
        System.out.println("Program terminated.");
 
        sc.close();
    }
}
 
 
