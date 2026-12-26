//Given two integers a and b, print 1 if a is greater than b; otherwise, print 0.
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        // code here
        if(a>b){
            System.out.print("1");
        }
        
        else if (a<b){
            System.out.print("0");
        }
        
        else{
            System.out.print("0");
        }
    }
}