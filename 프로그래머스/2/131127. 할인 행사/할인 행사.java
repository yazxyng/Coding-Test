import java.util.*;
class Solution {
    public int solution(String[] want, int[] number, String[] discount) {
        HashMap<String, Integer> wt=new HashMap<>();
        HashMap<String, Integer> get=new HashMap<>();
        int answer=0;
        for(int i=0; i<want.length; i++){
            wt.put(want[i], number[i]);
        }
        for(int j=0; j<10; j++){
            get.put(discount[j],get.getOrDefault(discount[j], 0)+1);
        }
        int count;
        for(int i=0; i<discount.length-10; i++){
            count=0;
            for(String str:wt.keySet()){
                if(wt.getOrDefault(str, 0)<=get.getOrDefault(str, 0)) count++;
            }
            if(count==wt.size()) answer++;
            get.put(discount[i], get.get(discount[i])-1);
            get.put(discount[i+10], get.getOrDefault(discount[i+10],0)+1);
        }
        count=0;
        for(String str:wt.keySet()){
            if(wt.getOrDefault(str, 0)<=get.getOrDefault(str, 0)) count++;
        }
        if(count==wt.size()) answer++;
        return answer;
    }
}