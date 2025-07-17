import java.util.Scanner;
public class p10_fibonacci_series {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("welcome to the fibonacci Series");
        System.out.println("Please write the number up to which the series is to be printed");
        int first = sc.nextInt();
        System.out.println("Here is the Fibonacci Series");
        printfibonacci(first);

    }

    public static void printfibonacci(int num) {
        if (num < 0) return;
        System.out.print("0 ");
        if (num == 0) return;
        System.out.print("1 ");

        int first = 0, second = 1;
        while (first + second <= num) {
            int third = first + second;
            System.out.print(third + " ");
            first = second;
            second = third;
        }

    }
}