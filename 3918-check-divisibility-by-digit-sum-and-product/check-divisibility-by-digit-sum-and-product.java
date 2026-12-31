class Solution {
    public boolean checkDivisibility(int n) {
        int sum=0;
        int t=n;
        int p=1;
        while(n>0){
            int r=n%10;
            sum+=r;
            p*=r;
            n/=10;

        }
       int d=sum+p;
       return t%d==0;
        
    }
}