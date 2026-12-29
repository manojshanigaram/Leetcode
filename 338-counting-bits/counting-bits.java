class Solution {
    public int[] countBits(int n) {
        int[] arr=new int[n+1];
        arr[0]=0;
        for(int i=1;i<n+1;i++){
            String s=inttostring(i);
            arr[i]=bit(s);
        }
        return arr;
    }
    private int bit(String s){
        int c=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1') c++;
        }
        return c;
    }
    private String inttostring(int n){
        StringBuilder buf = new StringBuilder();
    do {
        buf.append((n & 1) == 0 ? '0' : '1');
        n >>>= 1;
    } while (n != 0);
    return buf.reverse().toString();
    }
}