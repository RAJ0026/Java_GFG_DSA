//Given a number n, the task is to print:

/*"Positive" if the number is greater than 0.
"Negative" if the number is less than 0.
"Zero" if the number is equal to 0.
Print the result without adding a line break statement.

*/
import java.util.Scanner;
class GFG {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // code here
       if (n>0){ 
           System.out.print("Positive");
       }
       
       else if (n<0){
            System.out.print("Negative");
    }
    
        else {
            System.out.print("Zero");
}


}

}