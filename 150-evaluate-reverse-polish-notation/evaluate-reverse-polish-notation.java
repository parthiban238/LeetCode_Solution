class Solution {
    public int evalRPN(String[] tokens) { 
        Stack<Integer> stack=new Stack<>();
        for(String ch:tokens){
            if(ch.equals("+")){
               int b= stack.pop();
               int a=stack.pop();
               stack.push(a+b);
            }
            else if(ch.equals("-")){
                int b=stack.pop();
                int a=stack.pop();
                stack.push(a-b);
            }
            else if(ch.equals("*")){
                int b=stack.pop();
                int a=stack.pop();
                stack.push(a*b);
            }
            else if(ch.equals("/")){
                int b=stack.pop();
                int a=stack.pop();
                stack.push(a/b);
            }
            else {
                stack.push(Integer.parseInt(ch));
            }
        }
        return stack.peek();
        
    }

}