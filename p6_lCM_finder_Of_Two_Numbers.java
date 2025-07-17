import java.util.Scanner;
public class p6_lCM_finder_Of_Two_Numbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to the LCM Finder");
        System.out.println("Write the First number:  ");
        int first= sc.nextInt();
        System.out.println("Write the Second Number:  ");
        int second=sc.nextInt();
        int lcm= lcmFinder(first,second);
        System.out.println("LCM of the two numbers is: "+lcm);

    }
    public static int lcmFinder(int first, int second){
        int i=1;
        while(true){ // true can also be written
            int factor= first*i;
            if (factor % second==0) {
                return factor;
            }
            i++;
        }

    }
}
