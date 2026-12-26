//Take a boolean value a as an input. The program should display its numeric representation:

//1 for "true"
//0 for "false"
import java.util.Scanner;

class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean a;

        // code here
        if(a=true){
            System.out.print("1");
        }
        else {
            System.out.print("0");
        }

        // Printing numeric representation
        //System.out.print(a ? 1 : 0);
    }
}