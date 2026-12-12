class Solution {
    public int maximumProduct(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);

        int max1= nums[n-1]*nums[n-2]*nums[n-3];
        int max2= nums[0]*nums[1]*nums[n-1];

        return Math.max(max1,max2);

    }
}

// Example 1:

// Input: nums = [1,2,-3]
// Output: -6
// Explanation:
// The only three numbers are 1, 2, and -3, so the maximum product is 1 * 2 * -3 = -6.

// Example 2:
// Input: nums = [1,2,3,4]
// Output: 24
// Explanation:
// The largest product comes from the three greatest numbers: 2 * 3 * 4 = 24.

// Example 3:
// Input: nums = [-1,-2,-3]
// Output: -6
// Explanation:
// The only three numbers are -1, -2, and -3, so the maximum product is (-1) * (-2) * (-3) = -6.

 