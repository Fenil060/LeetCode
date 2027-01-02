
class Solution {
    static final long MOD = 1_000_000_007;

    public int maximumPowerValue(int n) {

        int bestX = 0;
        double maxLog = -1;

        for (int x = 1; x <= n; x++) {
            int y = n - x;

            double value = y * Math.log(x);

            if (value > maxLog) {
                maxLog = value;
                bestX = x;
            }
        }

        int bestY = n - bestX;

        return (int) power(bestX, bestY);
    }

    public long power(long base, long exp) {
        long result = 1;

        while (exp > 0) {
            if (exp % 2 == 1) {
                result = (result * base) % MOD;
            }

            base = (base * base) % MOD;
            exp /= 2;
        }

        return result;
    }
}
