class Solution {
    Boolean[][] dp;

    boolean solve(int i, int j, String s, String p) {
        if(j == p.length())
            return i == s.length();

        if(i == s.length()) {
            for(int k = j; k < p.length(); k++)
                if(p.charAt(k) != '*') return false;
            return true;
        }

        if(dp[i][j] != null)
            return dp[i][j];

        if(p.charAt(j) == '*')
            return dp[i][j] = solve(i,j+1,s,p) ||
                              solve(i+1,j,s,p);

        if(s.charAt(i) == p.charAt(j) ||
           p.charAt(j) == '?')
            return dp[i][j] = solve(i+1,j+1,s,p);

        return dp[i][j] = false;
    }

    public boolean isMatch(String s, String p) {
        dp = new Boolean[s.length()][p.length()];
        return solve(0,0,s,p);
    }
}
