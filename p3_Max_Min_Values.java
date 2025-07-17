public class p3_Max_Min_Values {
    public static void main(String[] args) {
        System.out.println("Welcome to the Max & Min Array");
        int[] myArray= ArrayUtility.inputArray();
        int max=max(myArray);
        int min=min(myArray);
        System.out.println("The maximum value element in Array is: "+max);
        System.out.println("The Minimum value element in Array is: "+min);

    }

    public static int max(int[]numArray){
        if (numArray.length==0){
            return Integer.MIN_VALUE;  // CONSTANT VALUE USED BY JAVA CLASS;
        }
        int max= numArray[0];
        int i=1;
        while(i< numArray.length){
            if( numArray[i]> max){
                max= numArray[i];
            }
            i++;
        }
        return max;
    }


    public static int min(int[]numArray){
        int min= Integer.MAX_VALUE;
        int i=0;
        while (i< numArray.length){
            if(numArray[i] < min){
                min= numArray[i];

            }
            i++;
        }
        return min;
    }
}
