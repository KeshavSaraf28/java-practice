import java.util.Scanner;
public class PrintTriangle{

    static void printTriangle(int n)
    {
        int space=n-1;
        int star=1;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<space;j++)
            {
                System.out.print(" ");
            }
            for(int j=0;j<star;j++)
            {
                System.out.print("*");
            }
            for(int j=0;j<space;j++)
            {
                System.out.print(" ");
            }
            space--;
            star+=2;
            System.out.println();
        }

    }
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the triangle size: ");
        int n=sc.nextInt();
        printTriangle(n);
        sc.close();
    }
}