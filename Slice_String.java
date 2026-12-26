//Given a string s, slice it so that the output is a substring containing the entire string s except the first and last characters.
class Solution {
    public String sliceString(String s) {
        // code here
        if (s.length() <= 2) {
            return "";
        }
        return s.substring(1, s.length() - 1);
    }
}