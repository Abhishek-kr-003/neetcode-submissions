class Solution {
    public boolean isValid(String s) {
         Stack<Character> st = new Stack<>();
        // for(int c = 0; c < s.length(); c++){
        //     if(s.charAt(c) == '(')st.push('(');
        //      if(s.charAt(c) == '{')st.push('{');
        //       if(s.charAt(c) == '[')st.push('[');
        // }
        //  for(int c = 0; c < s.length(); c++){
        //     if(s.charAt(c)=='(' || s.charAt(c)=='[' ||s.charAt(c)=='{')continue;
            
        //     if(s.charAt(c) == ')' && st.peek()=='(')st.pop();
        //     else if(s.charAt(c) == ']' && st.peek()=='[')st.pop();
        //     else if(s.charAt(c) == '}' && st.peek()=='{')st.pop();
        //     else return false;
            
        //  }
        //  if(st.isEmpty()) return true;
        //  return false;
        for(int i = 0 ; i < s.length(); i++){

            char c =s.charAt(i);
            if(c == '(' || c == '{' || c == '[')st.push(c);
            else if(!st.isEmpty() && c == ')' && st.peek() == '(' )st.pop();
             else if(!st.isEmpty() && c == ']' && st.peek() == '[' )st.pop();
              else if(!st.isEmpty() && c == '}' && st.peek() == '{' )st.pop();
              else return false;
        }

        if(st.isEmpty())return true;
        else return false;
    }
}
