class Solution {
    public int solution(int n) {
        int answer = 0;
        for(int i=2; i<=n; i++){
            boolean temp=false;
            for(int j=2; j<=Math.sqrt(n); j++){
                if(j!=i && i%j==0) temp=true;
                if(temp) break;
            }
            if(!temp) answer++;
        }
        return answer;
    }
}