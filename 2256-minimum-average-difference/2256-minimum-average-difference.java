
class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min = Long.MAX_VALUE;
        int n = nums.length;
        int a = 0;

        long total = 0;

        for(int i = 0; i < n; i++) {
            total += nums[i];
        }

        long sum = 0;

        for(int i = 0; i < n; i++) {
            sum += nums[i];

            long pro = sum / (i + 1);

            long sum1 = total - sum;

            long pro1 = 0;

            if(i != n - 1) {
                pro1 = sum1 / (n - i - 1);
            }

            long ans = Math.abs(pro - pro1);

            if(ans < min) {
                min = ans;
                a = i;
            }
        }

        return a;
    }
}
