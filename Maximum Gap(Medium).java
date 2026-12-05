class Solution {
    public int maximumGap(int[] nums) {
        Arrays.sort(nums);

        int i = 0;
        int j = i + 1;
        int maxLen = 0;

        while (i < nums.length - 1 && j < nums.length) {
            maxLen = Math.max(nums[j] - nums[i], maxLen);

            i++;
            j++;
        }

        return maxLen;
    }
}
