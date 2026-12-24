//Given an array arr[] that contains integers. You need to decrement each element of the array by 1 and return the array.
class Solution {
    public static int[] decrementArray(int[] arr, int n) {
        // code here
        //int[] decr;
        for(int i=0;i<arr.length;i++)
        {
           arr[i]--;
           //System.out.print(arr);
        }
        
        return arr;
        
    }
}

