// LeetCode 724: Find Pivot Index (Easy)
// https://leetcode.com/problems/find-pivot-index/
// Approach: Maintain a running left sum and derive the right sum from total.
// Time: O(n). Auxiliary space: O(1).
class Solution {
    public int pivotIndex(int[] nums) {
        int total = 0;
        for (int num : nums) {
            total += num;
        }

        int left = 0;
        for (int i = 0; i < nums.length; i++) {
            int right = total - left - nums[i];

            if (left == right) {
                return i;
            }

            left += nums[i];
        }

        return -1;
    }
}
