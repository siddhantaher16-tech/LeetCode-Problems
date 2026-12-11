class Solution {
    public int maxSubArray(int[] nums) {

        int [] arr = new int[nums.length];
        arr[0] = nums[0];
        for(int i=1; i<nums.length; i++) {
            arr[i] = Math.max(nums[i], arr[i-1]+nums[i]);
        }
        int max = Integer.MIN_VALUE;
        for(int n : arr) {
            max = Math.max(max,n);
        }

        return max;
    }
}