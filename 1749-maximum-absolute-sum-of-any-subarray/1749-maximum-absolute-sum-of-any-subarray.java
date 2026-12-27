class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int maxSum=0;
        int minSum=0;
        int sum=0;
        for(int i=0; i<nums.length; i++){
           sum=sum+nums[i];
            maxSum=Math.max(maxSum, sum);
            minSum=Math.min(minSum, sum);
        }
        return maxSum-minSum;
    }
}