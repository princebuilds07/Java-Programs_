import java.util.Scanner;
public class DiagonalsSum2DArray {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Program to Find the sum of two diagonal elements of 2D Array");
        int[][] numArr= ArrayUtility.input2DArray();
       long sum= sumOfDiagonals(numArr);
        System.out.println("Sum of the diagonals Element is: "+sum);

    }
    public static long sumOfDiagonals(int[][] numArr){
        long leftSum=sumOfLeft_Diagonals(numArr);
        long rightSum=sumOfRight_Diagonals(numArr);
        long sum= leftSum+ rightSum;

        if(numArr.length %2!=0){
            int ind= numArr.length /2;
            sum-= numArr[ind][ind];
        }

        return sum;

    }

    public static long sumOfLeft_Diagonals(int[][] numArr){    // Left Diagonals Sum
        long leftsum=0;
        int i=0;
        while( i< numArr.length) {
            leftsum+= numArr[i][i];
            i++;
        }
        return leftsum;
    }

    public static long sumOfRight_Diagonals(int[][] numArr){  // Rigth Diagonals Sum
        long rightSum=0;
        int i=0;
        while( i< numArr.length) {
            int col = (numArr.length-1)-i;
            rightSum+= numArr[i][col];
            i++;
        }
        return rightSum;
    }

}
