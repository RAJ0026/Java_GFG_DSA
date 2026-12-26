//Given a string s, check whether it is a valid password. A valid password must contain at least one lowercase character (a-z), one uppercase character (A-Z), one digit (0-9) and one special character from $, # and @.

//Return true if the string satisfies all the conditions; otherwise, return false.
class Solution {
    public boolean isValidPassword(String s) {
        boolean lower = false, upper = false;
        boolean digit = false, special = false;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') lower = true;
            else if (ch >= 'A' && ch <= 'Z') upper = true;
            else if (ch >= '0' && ch <= '9') digit = true;
            else if (ch == '$' || ch == '#' || ch == '@') special = true;
        }

        return lower && upper && digit && special;
    }
}