import java.util.Scanner;
public class p3_sum_of_odd_numbers {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in) ;
        System.out.println("Welcome to the sum of odd numbers finder till specified number \n");
        System.out.println("Please enter the number");
        int num=sc.nextInt();
        int sum= sumOfOddNumbers(num);
        System.out.println("Odd Sum till "+num+" is:"+sum);
    }

    public static int sumOfOddNumbers(int number){
    int i=1;
    int ans=0;
    while(i<=number){
        if(i%2==0){ ans+=0;}
        else{ ans+=i;}
        i++;
    }
    return ans;
    }
}
