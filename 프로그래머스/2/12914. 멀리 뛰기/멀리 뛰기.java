import java.util.ArrayList;
class Solution {
    public long solution(int n) {
        int[] dp=new int[n];
        dp[0]=1;
        if(n==1) return 1;
        else{
            dp[1]=2;
            for(int i=2; i<dp.length; i++){
                dp[i]=(dp[i-1]+dp[i-2])%1234567;
            }
        }
        return dp[n-1];
    }
}