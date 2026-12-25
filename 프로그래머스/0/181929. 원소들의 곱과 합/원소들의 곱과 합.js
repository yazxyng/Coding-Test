function solution(num_list) {
    var mul = 1;
    let sum=0;
    for(let i of num_list){
        mul*=i;
        sum+=i;
    }
    return (sum**2>mul)?1:0;
}