//Given two strings s1 and s2, and a separator symbol separator, print s1 and s2 with separator between them followed by a new line.
import java.util.Scanner;

class Print_With_Separator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        String separator = sc.nextLine();

        // code here
        System.out.print(s1 + separator + s2);
        sc.close();
    }
} 