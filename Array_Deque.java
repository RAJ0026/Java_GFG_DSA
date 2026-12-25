//Given an array arr[] containing non-negative integers. You need to insert all elements of the array to deque and return it.

class Solution {
    public Deque<Integer> dqInsertion(List<Integer> arr) {
        // code here
        Deque<Integer> dq = new ArrayDeque<>();

          for (int x : arr) {
              dq.addLast(x);
          }

          return dq;
    }
}