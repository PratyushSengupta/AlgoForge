class Solution {
    public int findLengthOfLCIS(int[] nums) {
        int count = 1;
        int a = 1;

        for(int i = 0; i < nums.length - 1; i++) {

            if(nums[i] < nums[i + 1]) {
                count++;
            }
            else {
                count = 1;
            }

            a = Math.max(a, count);
        }

        return a;
        
    }
}