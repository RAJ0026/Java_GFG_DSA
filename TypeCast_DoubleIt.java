//Given a string num representing an integer, typecast it to an integer and return twice its value
import java.util.*;

class GFG {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String num = sc.nextLine();
        
    
                // code here
                int i = Integer.parseInt(num);
                System.out.println(i*2);
                sc.close();
    }
}