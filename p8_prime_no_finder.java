import java.util.Scanner;
public class p8_prime_no_finder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the prime no.Finder");
        System.out.println("Kindly enter the no. to be checked");
        int num = sc.nextInt();
        boolean isPrime = isPrime(num);
        if (isPrime) {
            System.out.println("The number " + num + " is Prime");
        } else {
            System.out.println("The number " + num + " is not prime");
        }
    }


    public static boolean isPrime(int number) {
        int i = 2;
        while (i < number) {
            if (number % i == 0) {
                return false;
            }
            i++;
        }
        return true;
    }
}


