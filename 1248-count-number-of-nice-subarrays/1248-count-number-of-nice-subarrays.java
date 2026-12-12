class Solution {
    static int atMost(int[] nums, int k) {
        int i = 0;
        int count = 0;
        int ans = 0;

        for (int j = 0; j < nums.length; j++) {
            if (nums[j] % 2 != 0) {
                count++;
            }

            while (count > k) {
                if (nums[i] % 2 != 0) {
                    count--;
                }
                i++;
            }

            ans += j - i + 1;
        }

        return ans;
    }

    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }
}