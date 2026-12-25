//Given a deque dq containing integer elements, the task is to traverse the dq and print elements of it. 
//Note: Print a newline at the end.


class Solution {
    public static void printDeque(ArrayDeque<Integer> deq) {
        // code here
        
        for (int x : deq) {
                  System.out.print(x + " ");
              }
              System.out.println();
        
    }
}