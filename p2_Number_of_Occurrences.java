import java.util.Scanner;
public class p2_Number_of_Occurrences {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Welcome to the Array Occurrences");
        int[] numArray= ArrayUtility.inputArray();
        System.out.println("Now enter the number you want to find");
        int num= sc.nextInt();
        int occurrences=noOfOccurrences(numArray, num);
        System.out.println("Your element was found " +occurrences+ " times in the Array");
    }


    public static int noOfOccurrences(int[]numArray, int number){
        int occ=0;
        int i=0;
        while(i<numArray.length){
            if(number== numArray[i]) {
                occ++;
            }
            i++;
        }


        return occ;
    }
}
