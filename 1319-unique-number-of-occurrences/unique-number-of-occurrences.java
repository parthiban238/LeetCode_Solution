class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashSet<Integer>s1=new HashSet<>();
        HashSet<Integer>s2=new HashSet<>();
        for(int i=0; i<arr.length; i++){
            int c=0;
            for(int j=0;j<arr.length; j++){
                if(arr[i]==arr[j]){
                    c++;
                }

            }
            if(s2.contains(arr[i])){
                continue;
            }
            if(!s1.contains(c)){
                s1.add(c);
                s2.add(arr[i]);
            }
            else{
                return false;
            }
        }
        return true;
    }
}