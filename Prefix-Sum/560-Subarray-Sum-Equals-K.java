import java.util.HashMap;
import java.util.Map;

// LeetCode 560: Subarray Sum Equals K (Medium)
// https://leetcode.com/problems/subarray-sum-equals-k/
// Approach: Count previous prefix sums equal to current prefix sum minus k.
// The initial zero prefix accounts for subarrays starting at index zero.
// Time: O(n) expected. Auxiliary space: O(n).
class Solution {
    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();
        frequency.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int num : nums) {
            sum += num;
            count += frequency.getOrDefault(sum - k, 0);
            frequency.put(sum, frequency.getOrDefault(sum, 0) + 1);
        }

        return count;
    }
}
