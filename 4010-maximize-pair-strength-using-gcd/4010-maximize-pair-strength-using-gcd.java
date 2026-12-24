
class Solution {
    public long maxPairStrength(int[] nums) {
        long result = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {

                int gcd = gcd(nums[i], nums[j]);

                long strength = ((long) nums[i] * nums[j])
                               / ((long) gcd * gcd);

                result = Math.max(result, strength);
            }
        }

        return result;
    }

    public int gcd(int n1, int n2) {
        while (n2 != 0) {
            int temp = n2;
            n2 = n1 % n2;
            n1 = temp;
        }

        return n1;
    }
}
