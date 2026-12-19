import java.util.*;

public class If_Statement_Problem {
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // code here
        if (n < 100){
            System.out.println("Number");
        }
        else if (n == 100) {
            System.out.println("Number");
        }
        else{
            System.out.println("Big");
            System.out.println("Number");
        }
        sc.close();
    }
}