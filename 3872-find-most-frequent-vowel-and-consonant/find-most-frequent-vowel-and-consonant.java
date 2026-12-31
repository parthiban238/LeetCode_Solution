class Solution {
    public int maxFreqSum(String s) {
        int f[]=new int[256];
        int v=0;
        int c=0;
        for(int i=0; i<s.length(); i++){
            f[s.charAt(i)]++;
        }
        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
                v=Math.max(v,f[ch]);
            }
            else{
                c=Math.max(c,f[ch]);
            }
        }
        return c+v;
    }
}