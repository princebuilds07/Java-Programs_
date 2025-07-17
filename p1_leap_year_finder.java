import java.util.Scanner;
public class p1_leap_year_finder {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("welcome to Leap year Finder");
        System.out.println("please enter the year to be checked");
        int year=sc.nextInt();
        leapYearFinder(year);

    }


    public static void leapYearFinder(int num){
        if(num%400==0){
            System.out.println("Given year is a Leap Year");}
        else if (num%4==0 && num%100 !=0){
            System.out.println("Given year is a Leap Year");}
        else{
                System.out.println("Given Year is not a Leap Year");
            }
        }
    }
