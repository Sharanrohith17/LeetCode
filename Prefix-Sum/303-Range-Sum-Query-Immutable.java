// LeetCode 303: Range Sum Query - Immutable (Easy)
// https://leetcode.com/problems/range-sum-query-immutable/
// Approach: Build a prefix array with an initial zero.
// Inclusive range sum = prefix[right + 1] - prefix[left].
// Time: O(n) preprocessing, O(1) per query.
// Space: O(n) stored prefix array; O(1) additional space per query.
class NumArray {
    private final int[] prefix;

    public NumArray(int[] nums) {
        prefix = new int[nums.length + 1];

        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        return prefix[right + 1] - prefix[left];
    }
}
