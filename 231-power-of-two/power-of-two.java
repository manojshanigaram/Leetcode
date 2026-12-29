class Solution {
    public boolean isPowerOfTwo(int n) {
        return rem(n);
    }
    private boolean rem(int n){
        if (n <= 0) return false;
        if (n == 1) return true;
        if (n % 2 != 0) return false;
        return rem(n/2);
    }
}