class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }

        int n = operations.length;

        for(int i = 0; i < n; i++){
            int a1 = operations[i][0];
            int a2 = operations[i][1];

            int j = map.get(a1);

            nums[j] = a2;

            map.remove(a1);
            map.put(a2, j);
        }

        return nums;
    }
}
