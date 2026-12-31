class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character>stack1=new Stack<>();
        Stack<Character>stack2=new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch>='a'&&ch<='z'){
                stack1.push(ch);
            }
            if(!stack1.isEmpty()&&ch=='#'){
                stack1.pop();
            }
        }
        for(char ch:t.toCharArray()){
            if(ch>='a'&&ch<='z'){
                stack2.push(ch);
            }
            if(!stack2.isEmpty()&&ch=='#'){
                stack2.pop();
            }
        }
        return stack1.equals(stack2);
    }
}