public class p7_Array_Palindrome {
    public static void main(String[] args) {
        System.out.println("Welcome to the Array Palindrome Checker ");
        int[] newArray = ArrayUtility.inputArray();
        boolean isPalin = isPlaindrome(newArray);
        if (isPalin) {
            System.out.println("Your Array is an Palindrome");
        } else {
            System.out.println("Your Array is not Palindrome");

        }
    }

    public static boolean isPlaindrome(int[] newArray){
        int i=0;
        while(i<newArray.length){
            if(newArray[i] != newArray[(newArray.length-1)-i] )
            { return false;}
            i++;
        }
        return true;

    }
}
