class Solution {
    public String removeDuplicates(String s){
        Stack<Character> s1 = new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            if(!s1.isEmpty() && s1.peek()==ch){
                s1.pop();
            }else{
                s1.push(ch);
            }
        }
         String ans = "";
            while (!s1.isEmpty()) {
               ans = s1.pop() + ans;
        }
            return ans;
        
    }
}