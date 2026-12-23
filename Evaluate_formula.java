//Given four inputs that are stored in variables a, b, c, and d. Write an expression to evaluate the following formula. Use integer division. The expression should be a single statement.
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        // code here
        
        System.out.print((a+b)/c + d);
       
    }
}