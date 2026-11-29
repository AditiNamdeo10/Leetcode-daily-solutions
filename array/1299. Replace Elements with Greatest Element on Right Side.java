class Solution {
    public int[] replaceElements(int[] arr) {
        int n=arr.length;
        int max=-1;
        for(int i=n-1;i>=0; i--){
            int val=max;
            
            if(arr[i]>max){
                max=arr[i];
            }

            arr[i]=val;
        }
        return arr;
    }
}

// Example 1:

// Input: arr = [17,18,5,4,6,1]
// Output: [18,6,6,6,1,-1]

// Example 2:

// Input: arr = [400]
// Output: [-1]
// Explanation: There are no elements to the right of index 0.

//Time complexity = O(N)  where N is size of array
//Space complexity = O(N)  auxiliary space (only a few extra variables are used)