const readline = require('readline');
const rl = readline.createInterface({
    input: process.stdin,
    output: process.stdout
});

let input = [];

rl.on('line', function (line) {
    input = [line];
}).on('close',function(){
    str = input[0];
    let str2='';
    for(const ch of str){
        if(ch===ch.toLowerCase()){
            str2+=ch.toUpperCase();
        }
        else{
            str2+=ch.toLowerCase();
        }
    }
    console.log(str2)
});