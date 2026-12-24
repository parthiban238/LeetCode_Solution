class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
    Queue<Integer> q=new LinkedList<>();
    int c0=0,c1=0;
    for(int s:students){
        q.offer(s);
        if(s==0) c0++;
        else if(s==1)c1++;
    }
    for(int s:sandwiches){
        if(s==0 && c0>0){
            c0--;
            q.poll();
        }
        else if(s==1 && c1>0){
            c1--;
            q.poll();
        }
        else break;
    }
    return q.size();
    }
}
