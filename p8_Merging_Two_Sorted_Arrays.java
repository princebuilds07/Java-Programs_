public class p8_Merging_Two_Sorted_Arrays {
    public static void main(String[] args) {
        System.out.println("Welcome to Merging Sorted Two Arrays\n");
        System.out.println("First Array");
        int[] arr1= ArrayUtility.inputArray();
        System.out.println("Second Array \n");
        int[] arr2= ArrayUtility.inputArray();
        int[] mergeArr= merge(arr1,arr2);
        System.out.println("Your Merged Array is:");
        ArrayUtility.displayArray(mergeArr);
    }
    public static int[] merge(int[] arr1, int[] arr2) {
        int newSize = arr1.length + arr2.length;
        int[] newArr = new int[newSize];
        int i = 0, j = 0, k = 0;// i for arr1, j for arr2, k for newArr
        while (i < arr1.length || j < arr2.length){
            if ( j== arr2.length ||                              // condition used such that if one array finishes then the value should be copied from another one
                    (i< arr1.length && arr1[i] < arr2[j]) ) {
                newArr[k] = arr1[i];
                i++;
                k++;
            } else {
                newArr[k] = arr2[j];
                j++;
                k++;
            }
    }
    return newArr;
    }
}
