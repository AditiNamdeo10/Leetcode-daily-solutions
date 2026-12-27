class Solution {
    public String trafficSignal(int timer) {
        if(timer==0){
            return "Green";
        }else if(timer==30){
            return "Orange";
        }else if(30<timer && timer<=90){
            return "Red";
        }else{
            return "Invalid";
        }
    }
}

// Example 1:

// Input: timer = 60
// Output: "Red"
// Explanation:
// Since timer = 60, and 30 < timer <= 90, the answer is "Red".

// Example 2:

// Input: timer = 5
// Output: "Invalid"
// Explanation:
// Since timer = 5, it does not satisfy any of the given conditions, the answer is "Invalid".