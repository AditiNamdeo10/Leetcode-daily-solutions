class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq =new int[26];
        for(int i=0;i<word.length();i++){
            freq[word.charAt(i)-'a']+=1;
        }

        int score=0;
        for(int i=0;i<limits.length;i++){
            if((freq[chars.charAt(i)-'a'])>limits[i]){
                score+=limits[i];
            }else{
                score+=(freq[chars.charAt(i)-'a']);
            }
        }
        return score;
    }
}

// Example 1:

// Input: word = "aabbc", chars = "abc", limits = [2,1,3]
// Output: 4
// Explanation:
// Both occurrences of 'a' earn 1 point each.
// The first occurrence of 'b' earns 1 point, and the second earns 0 points.
// The only occurrence of 'c' earns 1 point.
// Therefore, the total score is 2 + 1 + 1 = 4.

// Example 2:

// Input: word = "aba", chars = "abc", limits = [1,2,5]
// Output: 2
// Explanation:
// The first occurrence of 'a' earns 1 point, and the second earns 0 points.
// The only occurrence of 'b' earns 1 point.
// 'c' does not appear in word, so it earns 0 points.
// Therefore, the total score is 1 + 1 + 0 = 2.

// Example 3:

// Input: word = "leetcode", chars = "etc", limits = [2,1,2]
// Output: 4
// Explanation:
// The first 2 occurrences of 'e' earn 1 point each, and the third earns 0 points.
// The only occurrence of 't' earns 1 point.
// The only occurrence of 'c' earns 1 point.
// The remaining characters ('l', 'o', 'd') are not in chars, so they earn 0 points.
// Therefore, the total score is 2 + 1 + 1 = 4.

