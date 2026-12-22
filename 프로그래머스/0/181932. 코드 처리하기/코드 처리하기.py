def solution(code):
    answer = ''
    mode=True
    for i in range(len(code)):
        if code[i]=="1":
            if mode:
                mode=False
            else:
                mode=True
        elif mode:
            if i%2==0:
                answer+=code[i]
        else:
            if i%2==1:
                answer+=code[i]
    return answer if answer!='' else "EMPTY"