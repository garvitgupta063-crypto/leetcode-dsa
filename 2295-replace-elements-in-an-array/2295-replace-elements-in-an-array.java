class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = operations.length;
        for(int i=0;i<n;i++){
            int a1 = operations[i][0];
            int a2 = operations[i][1];
            for(int j=0;j<nums.length;j++){
                if(nums[j]==a1){
                    nums[j] = a2;
                    break;
                }
            }
        }
        return nums;
    }
}