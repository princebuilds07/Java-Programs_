import java.util.Scanner;

public class p2_multiplicative_table {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Welcome to the multiplicative table\n");
        System.out.println("Please enter the number\n");
        int num=sc.nextInt();
        printMultiplicationTable(num);

    }

    public static void printMultiplicationTable(int num){
    int i=1;
    while(i<=10){
        int ans= num*i;
        System.out.println(num + "X" +i+ "=" + ans);
        i++;
    }

    }
}
