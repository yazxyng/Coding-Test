function solution(my_string, overwrite_string, s) {
    var answer = '';
    for(let i=0; i<my_string.length; i++){
        if(i===s){
            answer+=overwrite_string;
            i+=(overwrite_string.length-1);
        }
        else{
            answer+=my_string[i];
        }
    }
    return answer;
}