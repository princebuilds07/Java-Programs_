import java.util.Scanner;
public class p4_finding_factorial {
    public static void main(String[] args) {
        Scanner sc= new Scanner (System.in);
        System.out.println("Welcome to the Factorial Finder");
        System.out.println("Please Write the number");
        int num=sc.nextInt();
        long sum= factorialFinder(num);
        System.out.println("Factorial of given number is:"+sum);
    }


    public static long factorialFinder(int number){
        int i=1;
        int ans=1;
        while(i<=number){
            ans*=i;
            i++;
        }
        return ans;
    }

}
