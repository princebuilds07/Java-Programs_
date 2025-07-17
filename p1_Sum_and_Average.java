import java.util.Scanner;
public class p1_Sum_and_Average {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Welcome to Array Sum and Average");
        int[] numArray= ArrayUtility.inputArray();
        long sum= sum(numArray);
        double average= average( numArray);
        System.out.println("Sum of the numbers in Array: " +sum);
        System.out.println("Average of the Numbers in Array: " +average+ " ");

    }

    public static long sum( int[] Array){
        long sum=0;
        int i=0;
        while( i<Array.length){
            sum+= Array[i];
            i++;
        }
        return sum;
    }



    public static double average(int[] numArray){
        double sum_of_numbers= sum(numArray);
        return  (sum_of_numbers/numArray.length);
    }
}
