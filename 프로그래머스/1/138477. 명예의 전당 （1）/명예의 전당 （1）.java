import java.util.Arrays;
class Solution {
    public int[] solution(int k, int[] score) {
        int[] answer = new int[score.length];
        int[] temp=new int[k];
        for(int i=0; i<k; i++) temp[i]=-1;
        for(int i=0; i<answer.length; i++){
            if(temp[0]<score[i]) temp[0]=score[i];
            Arrays.sort(temp);
            for(int j=0; j<k; j++){
                if(temp[j]!=-1){
                    answer[i]=temp[j];
                    break;
                }
            }
        }
        return answer;
    }
}