public class Incrementation
{
    public static void main(String[] args)
    {
        int i = 10;

        System.out.println("i = " + i);
        System.out.println();

        System.out.println("i++ = "+ i++);  //This will show the value of i after incrementing but it will not change the value of i.
        System.out.println("Now current value of i :- " + i); //This will show the Current value of i after incrementing.

        System.out.println();

        System.out.println("++i = "+ ++i); //This will show the value of i which was previouly 11 after incrementing it will show 12.
        System.out.println("Now Current value of i :- " + i); //This will show the Current value of i after incrementing.

    }
}