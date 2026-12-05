class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();

        for(char c : s.toCharArray()){
            if(st.isEmpty()){
                st.push(c);
            }else {
                int curr = c - 'a';
                int top = st.peek() - 'a';

                //case1 - z and a or adjacent
                if(Math.abs(curr-top) == 25 || Math.abs(curr-top) == 1){
                    st.pop();
                }else{
                    st.push(c);
                }
            }
        }

        StringBuilder sb = new StringBuilder();

        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.reverse().toString();

    }
}