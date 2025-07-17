import java.util.Scanner;
public class SumAverage_2D_Array {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Welcome to Sum and Average of 2D Array\n");
        int[][] numArr= ArrayUtility.input2DArray();
        long sum= sum(numArr);
        double average = average(numArr);
        System.out.println("Your sum of Arrays is:  "+ sum);
        System.out.println("Your average of Arrays is: "+ average);
    }

    public static double average(int[][] numArr){
        if(numArr.length==0){
            return 0;
        }
        int rows= numArr.length;
        int columns= numArr[0].length;
        double size= rows*columns;

        return sum(numArr) / size ;
    }

    public static long sum(int[][] numArr){
        long sum=0;
        int i=0;
        while( i < numArr.length){
            int j=0;
            while(j<numArr[i].length){
                sum+= numArr[i][j];
                j++;
            }
            i++;
        }
        return sum;
    }


}
