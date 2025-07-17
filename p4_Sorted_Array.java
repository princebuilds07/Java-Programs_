import java.util.Scanner;
public class p4_Sorted_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to  Array Sorting Check post\n");
        int[] myArray = ArrayUtility.inputArray();
        boolean isInc=isIncreasing(myArray);
        boolean isDec= isDecreasing(myArray);
        if( isInc || isDec){
            System.out.println("Your array is Sorted");
        } else{
            System.out.println("Your array is not sorted");
        }
    }


    public static boolean isIncreasing(int[] newArray){
        int i=1;
        while(i<newArray.length){
            if(newArray[i] < newArray[i-1]){
                return false;
            }
            i++;
        }
        return true;
    }

    public static boolean isDecreasing(int[] newArray){
        int i=1;
        while(i<newArray.length){
            if(newArray[i-1] < newArray[i]){
                return false;
            }
            i++;
        }
        return true;
    }

}
