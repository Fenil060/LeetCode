class Solution {
    public int secondHighest(String s) {
       int num1 = -1;
       int num2 = -1;

       for(char c : s.toCharArray()){
            if (Character.isDigit(c)) {
                int num = c - '0';
                
                if (num > num1) {
                    num2 = num1; // old largest becomes second largest
                    num1 = num;  // update largest
                } else if (num < num1 && num > num2) {
                    num2 = num;  // update second largest (ignores duplicates of num1)
                }
            }
       } 
    return num2;
    }
}