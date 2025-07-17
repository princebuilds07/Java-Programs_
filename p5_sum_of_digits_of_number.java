import java.util.Scanner;
public class p5_sum_of_digits_of_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to sum of digits of a number ");
        System.out.println("Please enter the number\n");
        int num= sc.nextInt();
        int sum= sumOfDigits(num);
        System.out.println("Sum of Digits of "+num+" is "+sum);

    }

    public static int sumOfDigits(int n){
        int ans=0;
        while(n>0){
            int digit=n%10;
            ans+=digit;
            n/=10;
        }
        return ans;
    }
}
