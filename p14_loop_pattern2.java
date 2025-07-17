import java.util.Scanner;
public class p14_loop_pattern2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Welcome to the loop pattern_2");
        System.out.println("Please write the no. of rows");
        int maxrows= sc.nextInt();

        print_Reverse_Right_Half_Pyramid(maxrows);
        print_Right_Half_Pyramid(maxrows);
        print_Left_Half_Pyramid(maxrows);
    }

    // Pattern 1 Method
    public static void print_Reverse_Right_Half_Pyramid(int maxrows){
        System.out.println("\nHere is Reverse Right Half Pyramid");
        int row= maxrows;
        while(row>0){
            int j=1;
            while(j<=row){
                System.out.print("* ");
                j++;
            }
            row--;
            System.out.println();
        }
    }
     // Pattern 2 Method
    public static void print_Right_Half_Pyramid(int maxrows){
        System.out.println("\nHere is the Right half Pyramid");
        int row=1;
        while(row<=maxrows){
            int j=1;
            while(j<=row){
                System.out.print("* ");
                j++;
            }
            row++;
            System.out.println();
        }

    }
    // Pattern 3 method
    public static void print_Left_Half_Pyramid(int maxrows){
        System.out.println("\nHere is the left half pyramid");
        int rows= maxrows;
        while(rows>0){
            // This loop Prints Spaces
            int j=0;
            while(j<rows-1){
                System.out.print("  ");
                j++;
            }
            // This loop Prints "*"
            int i=0;
            while(i<= (maxrows-rows)){
                System.out.print("* ");
                i++;
            }
            rows--;
            System.out.println();
        }
        }


    }

