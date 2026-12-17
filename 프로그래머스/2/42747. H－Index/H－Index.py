def solution(citations):
    citations.sort(reverse=True)
    print(citations)
    for h in range(len(citations)):
        if h+1>citations[h]:
            return h
    return len(citations)