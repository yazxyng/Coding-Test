import java.util.*;
class Solution {
    public int[] solution(int N, int[] stages) {
        int[] answer = new int[N];
        int[] temp=new int[N+1];
        for(int i=0; i<stages.length; i++){
            temp[stages[i]-1]++;
        }
        double[] percent=new double[N];
        int total=0;
        for(int i=0; i<percent.length; i++){
            if(stages.length-total==0) percent[i]=0;
            else percent[i]=(double)temp[i]/(stages.length-total);
            total+=temp[i];
        }
        for(int i=0; i<answer.length; i++) answer[i]=(i+1);
        for(int i=0; i<answer.length-1; i++){
            for(int j=(i+1); j<answer.length; j++){
                if(percent[answer[i]-1]<percent[answer[j]-1]){
                    int temp1=answer[i];
                    answer[i]=answer[j];
                    answer[j]=temp1;
                }
                else if(percent[answer[i]-1]==percent[answer[j]-1]){
                    if(answer[i]>answer[j]){
                        int temp1=answer[i];
                        answer[i]=answer[j];
                        answer[j]=temp1;
                    }
                }
            }
        }
        return answer;
    }
}