class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        
        long ans = Long.MIN_VALUE;

        ans = Math.max(ans, 100000L * nums[0] * nums[1]);
        ans = Math.max(ans, 100000L * nums[n-1] * nums[n-2]);
        ans = Math.max(ans, -100000L * nums[0] * nums[n-1]);

        return ans;
    }
}

// Example 1:

// Input: nums = [-5,7,0]
// Output: 3500000
// Explanation:
// Replacing 0 with -10**5 gives the array [-5, 7, -10**5], which has a product (-5) * 7 * (-10**5) = 3500000. The maximum product is 3500000.

// Example 2:
// Input: nums = [-4,-2,-1,-3]
// Output: 1200000
// Explanation:
// Two ways to achieve the maximum product include:
// [-4, -2, -3] → replace -2 with 105 → product = (-4) * 10**5 * (-3) = 1200000.
// [-4, -1, -3] → replace -1 with 105 → product = (-4) * 10**5 * (-3) = 1200000.
// The maximum product is 1200000.

// Example 3:
// Input: nums = [0,10,0]
// Output: 0
// Explanation:
// There is no way to replace an element with another integer and not have a 0 in the array. Hence, the product of all three elements will always be 0, and the maximum product is 0.

