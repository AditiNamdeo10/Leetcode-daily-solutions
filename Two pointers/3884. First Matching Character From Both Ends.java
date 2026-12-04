class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        
        for(int i=0;i<n;i++){
            if(s.charAt(i)==s.charAt(n-1-i)){
                return i;
            }
        }
        return -1;
    }
}

// Example 1:

// Input: s = "abcacbd"
// Output: 1

// Explanation:
// At index i = 1, s[1] and s[5] are both 'b'.
// No smaller index satisfies the condition, so the answer is 1.

// Example 2:

// Input: s = "abc"
// Output: 1

// Explanation:
// ​​​​​​​At index i = 1, the two compared positions coincide, so both characters are 'b'.
// No smaller index satisfies the condition, so the answer is 1.