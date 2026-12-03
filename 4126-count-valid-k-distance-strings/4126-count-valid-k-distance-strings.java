class Solution {
    static final long mod = 1000000007 ;

    public long pow(long a, long b){
        long res = 1 ;

        while(b > 0){
            if((b&1) == 1){
                res = (res*a) % mod ;
            }
            a = (a*a) % mod  ;
            b >>= 1 ;
        }
        return res ;
    }
    public int countValidStrings(int n, int k) {
        long ans = pow(26 , k) ;
        ans =  (ans * pow(25,n-k)) % mod ;
        return (int)ans ;
    }
}