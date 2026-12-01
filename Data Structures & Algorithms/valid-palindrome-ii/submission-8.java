class Solution {
     boolean canD = true;
    public boolean validPalindrome(String s) {
        int n = s.length();

        return solve(0 , n-1 , s);
    }


    public boolean solve( int i , int j , String s){
        if(i>=j) return true;

        if( s.charAt(i ) != s.charAt(j)){

            if(canD){
                canD = false;
                boolean r1 = solve(i+1 , j , s );
                if(r1) return true;
                boolean r2 = solve(i , j-1 , s );

                return r2;
            }
            return false;
        }


         return solve(i+1 , j-1 , s );
    }

     public boolean s2(String s) {
        int n = s.length();

        int i = 0;
        int j = n - 1;

        boolean canDelete = true;
        while (i <= j) {
            if (s.charAt(i) == s.charAt(j)) {
                i++;
                j--;
            } else {
                // check with i
                if (canDelete && s.charAt(i + 1) == s.charAt(j)) {
                    i++;
                } else if (canDelete && s.charAt(i) == s.charAt(j - 1)) {
                    j--;
                } else {
                    return false;
                }
                canDelete = false;
                // chek with j
            }
        }

        return true;
    }
}