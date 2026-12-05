class Solution {
    public int solution(int n, int w, int num) {
        int answer = 0;
        int cnt=0;
        int idx1=0;
        int idx2=0;
        int h=(n/w)+((n%w==0)?0:1);
        int[][] arr=new int[h][w];
        for(int i=0; i<arr.length; i++){
            if(i%2==0){
                for(int j=0; j<w; j++){
                    cnt++;
                    arr[i][j]=cnt;
                    if(cnt==n) break;
                    if(cnt==num){
                        idx1=i;
                        idx2=j;
                    }
                }
            }
            else{
                for(int j=w-1; j>=0; j--){
                    cnt++;
                    arr[i][j]=cnt;
                    if(cnt==n) break;
                    if(cnt==num){
                        idx1=i;
                        idx2=j;
                    }
                }
            }
        }
        for(int i=idx1; i<arr.length; i++){
            if(arr[i][idx2]==0) break;
            answer++;
        }
        return answer;
    }
}