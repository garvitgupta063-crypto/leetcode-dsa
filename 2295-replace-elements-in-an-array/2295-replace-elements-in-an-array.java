class Solution {
    public int[] arrayChange(int[] nums, int[][] o) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }

        for(int i=0;i<o.length;i++){
            int a1 = o[i][0];
            int a2 = o[i][1];

            int j = map.get(a1);
            nums[j] = a2;

            map.remove(a1);
            map.put(nums[j],j);
        }
        return nums;
    }
}