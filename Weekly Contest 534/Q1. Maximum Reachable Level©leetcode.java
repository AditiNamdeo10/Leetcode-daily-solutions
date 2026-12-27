class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        
        while(x<100){
            int cost;
            if(x<70){
                cost=fastRate;
            }else{
                cost=slowRate;
            }
            if(t<cost){
                break;
            }
            t-=cost;
            x++;
        }      
        return x;
    }
}

// Maximum level achievable is 100.

// Example 1:

// Input: x = 68, fastRate = 2, slowRate = 5, t = 9
// Output: 71
// Explanation:

// Advancing from level 68 to level 70 takes 2 + 2 = 4 minutes.
// Advancing from level 70 to level 71 takes another 5 minutes, bringing the total to 4 + 5 = 9 minutes.
// All 9 minutes are used, so no further level can be gained.
// Therefore, the maximum achievable level is 71.

// Example 2:
// Input: x = 70, fastRate = 2, slowRate = 5, t = 12
// Output: 72
// Explanation:
// Advancing from level 70 to level 71 takes 5 minutes.
// Advancing from level 71 to level 72 takes another 5 minutes, bringing the total to 5 + 5 = 10 minutes.
// The remaining 2 minutes are insufficient to reach level 73.
// Therefore, the maximum achievable level is 72.©leetcode