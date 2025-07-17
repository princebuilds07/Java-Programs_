import java.util.Scanner;
public class p5_Deleting_specific_element {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Welcome to Array Deletion");
        int[]myArray= ArrayUtility.inputArray();
        System.out.println("Now, Enter the number you want to delete");
        int numToDelete=sc.nextInt();
        int[] newArray= deleteNumber(myArray,numToDelete);
        System.out.println("Here is your new Array");
        ArrayUtility.displayArray(newArray);

    }


    public static int[] deleteNumber(int[] numArray, int numToDelete){
        int occ=occurrence(numArray,numToDelete);
        if(occ==0){
            return numArray;
        }
        int newSize= numArray.length - occ;
        int[] newArray= new int[newSize];

        int i=0, j=0;    // Copying elements of Original Array
        while(i<numArray.length){     // i defined for original Array & j is defined for new Array
            if (numArray[i] != numToDelete){
                newArray[j]= numArray[i];
                j++;
            }
            i++;
        }

        return newArray;
    }

// Method to find the Occurrence of a Number
    public static int occurrence(int[]newArray,int num){
        int occ=0;
        int i=0;
        while(i<newArray.length){
            if( newArray[i]== num){
                occ++;
            }
            i++;
        }
        return occ;
    }
}
