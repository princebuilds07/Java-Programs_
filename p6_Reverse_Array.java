public class p6_Reverse_Array {
    public static void main(String[] args) {
        System.out.println("Welcome to World of Reversing an Array");
        int[] newArray= ArrayUtility.inputArray();
        reverse(newArray);
        System.out.println("Your Reversed Array is:");
        ArrayUtility.displayArray(newArray);
    }


    public static void reverse(int[]array){
        int i=0;
        while(i<  array.length/2) { // half arrray
            int swap= array[i];
            array[i]= array[(array.length-1)-i];   // array.length-1 : last index
            array[(array.length-1)-i] = swap;
            i++;

        }

    }
}
