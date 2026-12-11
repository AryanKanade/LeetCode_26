class Solution {
    static final long MOD = 1_000_000_007;

    public int countGoodNumbers(long n){
        long evenPositions = (n+1)/2;
        long oddPositions = n/2;

        long evenWays = power(5, evenPositions);
        long oddWays = power(4, oddPositions);

        return (int) ((evenWays*oddWays)%MOD);
    }

    public long power(long base, long exp){
        if(exp == 0){
            return 1;
        }

        long half = power(base, exp/2);
        long result = (half*half)%MOD;

        if(exp%2!=0){
            result = (result*base)%MOD;
        }

        return result;
    }
}
