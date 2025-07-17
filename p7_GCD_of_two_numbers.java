import java.sql.SQLOutput;
import java.util.Scanner;
public class p7_GCD_of_two_numbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to the HCF Finder");
        System.out.println("Please write the first number");
        int first=sc.nextInt();
        System.out.println("Please write the second number");
        int second= sc.nextInt();
        int gcd= gcd(first,second);
        System.out.println("GCD of the numbers is:" +gcd);

    }



    public static int gcd(int first, int second){
    int gcd=1;
    int i=2;
    int least= least(first,second);
    while(i<=least) {
        if( first% i==0 && second%i==0){
            gcd=i;
        }
        i++;
         }


    return gcd;
    }


    public static int least(int num1,int num2){
        if(num1 <num2) {
            return num1;}
        else{return num2;
        }
    }

}
