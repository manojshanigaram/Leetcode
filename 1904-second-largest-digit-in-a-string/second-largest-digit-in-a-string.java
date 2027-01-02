class Solution {
    public int secondHighest(String s) {
        int[] h=new int[10];
        int c=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                h[ch-'0']=1;
            }
        }
        for(int i=0;i<10;i++){
            if(h[i]==1) c++;
        }
        if(c<=1) return -1;
        int x=0,y=0;
        c=0;
        for(int i=9;i>=0;i--){
            if(h[i]==1){
                y=x;
                x=i;
                c++;
            }
            if(c==2) break;
        }
        return x;
    }
}