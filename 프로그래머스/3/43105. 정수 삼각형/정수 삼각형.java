class Solution {
    public int solution(int[][] triangle) {
        int answer = 0;
        int[][] dp=new int[triangle.length][triangle[triangle.length-1].length];
        for(int i=0; i<dp.length; i++){
            for(int j=0; j<triangle[i].length; j++){
                if(i==0){
                    dp[i][j]=triangle[i][j];
                }
                else if(j==0){
                    if(dp[i][j]<triangle[i][j]+dp[i-1][j]){
                        dp[i][j]=triangle[i][j]+dp[i-1][j];
                    }
                }else if(j==triangle[i].length-1){
                    if(dp[i][j]<triangle[i][j]+dp[i-1][j-1])
                        dp[i][j]=triangle[i][j]+dp[i-1][j-1];
                    
                }
                else{
                    if(triangle[i][j]+dp[i-1][j-1]<triangle[i][j]+dp[i-1][j]){
                        dp[i][j]=triangle[i][j]+dp[i-1][j];
                    }
                    else{
                        dp[i][j]=triangle[i][j]+dp[i-1][j-1];
                    }
                }
            }
        }
        for(int i=0; i<dp[dp.length-1].length; i++){
            if(answer<dp[dp.length-1][i]) answer=dp[dp.length-1][i];
        }
        return answer;
    }
}