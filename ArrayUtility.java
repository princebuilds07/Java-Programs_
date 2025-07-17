import java.util.Scanner;
public class ArrayUtility {
    public static int[] inputArray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the number of elements:  ");
        int size = sc.nextInt();
        int[] nums = new int[size];
        int i = 0;
        while (i < size) {
            System.out.println("Please enter the element no " + (i + 1) + " :  ");
            nums[i] = sc.nextInt();
            i++;
        }
        return nums;
    }

    public static void displayArray(int[] numArray) {
        int i = 0;
        while (i < numArray.length) {
            System.out.print(numArray[i] + " ");
            i++;
        }
        System.out.println();
    }


    public static int[][] input2DArray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the number of Rows:  ");
        int rows = sc.nextInt();
        System.out.println("Please enter the number of Column ");
        int columns = sc.nextInt();
        int[][] numArray = new int[rows][columns];
        int i = 0;
        while (i < rows) {
            int j=0;
            while(j<columns){
                System.out.println("Please enter element of row:" + (i+1) + ",column:"+(j+1)+ " :" );
                numArray[i][j]= sc.nextInt();
                j++;
            }
            i++;
        }
        return numArray;
    }
}

