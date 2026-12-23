class Solution {
    public String decodeString(String s) {
        return decode(s);
    }
    private String decode(String s){
        Stack<String> str = new Stack<>();
        Stack<Integer> num = new Stack<>();
        String curr = "";
        int n = 0;
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                n = n * 10 + (ch - '0');
            }
            else if (ch == '[') {
                str.push(curr);
                num.push(n);
                curr = "";
                n = 0;
            }
            else if (ch == ']') {
                int k = num.pop();
                String prev = str.pop();
                curr = prev + curr.repeat(k);
            }
            else {
                curr += ch;
            }
        }
        return curr;
    }
}