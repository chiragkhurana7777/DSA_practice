class Solution {
    static final long MOD = 1000000007;
    public int countGoodNumbers(long n) {
        long even = (n+1)/2;
        long odd = n/2;

        long a = pow(5,even);
        long b = pow(4,odd);

        return (int)(a*b % MOD);
    }
    private long pow(long x,long n){
        if(n==0){
            return 1;
        }

        long half=pow(x,n/2);
        half=(half*half)%MOD;

        if(n%2==1){
            half=(half*x)%MOD;
        }
        return half;

    }
}