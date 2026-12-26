//Given a number n, print the first n positive even numbers in increasing order in a single line using a for loop.
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
        for (int i=1;i<=n;i++){
            System.out.print(2*i +" " );
            
        }

        sc.close();
    }
}