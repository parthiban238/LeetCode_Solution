class Solution {
    public String removeDuplicates(String s) {
        char [] stack=new char[s.length()];
         int top=-1;
        for(int i=0;i<s.length(); i++ ){
            char ch=s.charAt(i);
            if(top!=-1&&stack[top]==ch){
                top--;
            }
            else{
                stack[++top]=ch;
            }

        }
        StringBuilder res=new StringBuilder();
        for(int i=0; i<top+1; i++){
            res.append(stack[i]);
        }
        return res.toString();
        

    }
}