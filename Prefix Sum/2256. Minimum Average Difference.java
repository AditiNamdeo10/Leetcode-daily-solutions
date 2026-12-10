class Solution {
    public int minimumAverageDifference(int[] nums) {
        int idx=0;
        long leastAvg=Integer.MAX_VALUE;

        long totalSum=0;

        for(int num:nums){
            totalSum+=num;
        }
        long leftSum=0;
        for(int i=0;i<nums.length;i++){
            leftSum+=nums[i];

            long rightSum=totalSum - leftSum;

            long avg1=leftSum/(i+1);

            long avg2=0;

            if(i!=nums.length-1){
                avg2=rightSum/(nums.length-(i+1));
            }

            long absDiff=Math.abs(avg1-avg2);

            if(absDiff<leastAvg){
                leastAvg=absDiff;
                idx=i;
            }
        }
        return idx;

        //BRUTE

        // int leastAvg=Integer.MAX_VALUE;
        // int idx=0;
        // for(int i=0;i<nums.length;i++){
        //     int sum1=0;
        //     int sum2=0;

        //     for(int j=0;j<=i;j++){
        //         sum1+=nums[j];
        //     }
        //     int avg1=sum1/(i+1);

        //     for(int j=i+1;j<nums.length;j++){
        //         sum2+=nums[j];
        //     }
        //     int avg2;

        //     if(i==nums.length-1){
        //         avg2=0;
        //     }else{
        //         avg2=sum2/(nums.length-(i+1));
        //     }

        //     int absDiff=Math.abs(avg1-avg2);

        //     if(absDiff<leastAvg){
        //         leastAvg=absDiff;
        //         idx=i;
        //     }
        // }
        // return idx;
    }
}

// Example 1:

// Input: nums = [2,5,3,9,5,3]
// Output: 3
// Explanation:
// The average difference of index 0 is: |2 / 1 - (5 + 3 + 9 + 5 + 3) / 5| = |2 / 1 - 25 / 5| = |2 - 5| = 3.
// The average difference of index 1 is: |(2 + 5) / 2 - (3 + 9 + 5 + 3) / 4| = |7 / 2 - 20 / 4| = |3 - 5| = 2.
// The average difference of index 2 is: |(2 + 5 + 3) / 3 - (9 + 5 + 3) / 3| = |10 / 3 - 17 / 3| = |3 - 5| = 2.
// The average difference of index 3 is: |(2 + 5 + 3 + 9) / 4 - (5 + 3) / 2| = |19 / 4 - 8 / 2| = |4 - 4| = 0.
// The average difference of index 4 is: |(2 + 5 + 3 + 9 + 5) / 5 - 3 / 1| = |24 / 5 - 3 / 1| = |4 - 3| = 1.
// The average difference of index 5 is: |(2 + 5 + 3 + 9 + 5 + 3) / 6 - 0| = |27 / 6 - 0| = |4 - 0| = 4.
// The average difference of index 3 is the minimum average difference so return 3.


// Example 2:

// Input: nums = [0]
// Output: 0
// Explanation:
// The only index is 0 so return 0.
// The average difference of index 0 is: |0 / 1 - 0| = |0 - 0| = 0.