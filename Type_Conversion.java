<<<<<<< HEAD
//Given a double value d, typecast it to an integer value and print it.
import java.io.*;
import java.util.*;

class GFG {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double d = sc.nextDouble();
        

        // code here
        int a = (int) d;
        System.out.print(a);

=======
import java.util.*;

class Type_Conversion {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        double d = sc.nextDouble();

        // code here
        int i = (int) d;
        System.out.println(i);
        sc.close();
>>>>>>> 996b08c52b46f252d433fd822a2bd2b5d8470b74
    }
}
