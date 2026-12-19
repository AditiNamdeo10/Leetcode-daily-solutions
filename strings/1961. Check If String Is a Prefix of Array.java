class Solution {
    public boolean isPrefixString(String s, String[] words) {

        StringBuilder sb=new StringBuilder();

        for(int i=0;i<words.length;i++){
            sb.append(words[i]);

            if(sb.length()>s.length()){
                return false;
            }

            if(sb.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
}

// Example 1:

// Input: s = "iloveleetcode", words = ["i","love","leetcode","apples"]
// Output: true
// Explanation:
// s can be made by concatenating "i", "love", and "leetcode" together.


// Example 2:

// Input: s = "iloveleetcode", words = ["apples","i","love","leetcode"]
// Output: false
// Explanation:
// It is impossible to make s using a prefix of arr.