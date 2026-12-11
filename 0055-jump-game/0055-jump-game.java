class Solution {
    public boolean canJump(int[] nums) {
        
        outer:
        for(int i=0; i<nums.length-1; i++) {
            if(nums[i]!=0) continue;

            for(int j=i-1; j>=0; j--) {
                if(i<nums[j]+j) continue outer;
            }
            return false;
        }

        return true;
    }
}