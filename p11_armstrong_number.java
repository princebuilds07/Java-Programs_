import java.util.Scanner;
public class p11_armstrong_number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Armstrong number");
        System.out.println("Please enter the number ");
        int num = sc.nextInt();
        boolean isArmstrong = isArmstrong(num);
        System.out.println(isArmstrong);
        if (isArmstrong) {
            System.out.println("your number is Armstrong");
        } else {
            System.out.println("Your number is not Armstrong");
        }
    }

    public static boolean isArmstrong(int num){    // To check whether no. is Armstrong or not
        int noOfDigits= noOfDigits(num);
        int finalNumber=0;
        int original=num;
        while(num>0) {
            int lastdigit = num % 10;
            num /= 10;
            finalNumber += powerOfNumber(lastdigit, noOfDigits);
        }
        if(finalNumber ==original) return true; // return finalNumber== original;
        else{ return false;}

    }



    public static int noOfDigits(int num){ // To find no. of digits in a number
        int digits=0;
        while(num>0){
            digits++;
            num/=10;
        }
        return digits;
    }


    public static int powerOfNumber(int num1, int num2){ // to find power of a number
        int result=1;
        int i=0;
        while(i<num2){
            result *= num1;
            i++;
        }
        return result;
    }
}