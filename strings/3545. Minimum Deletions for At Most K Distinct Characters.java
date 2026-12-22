class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }

        int distcount=0;
        for(int f:freq){
            if(f>0){
                distcount++;
            }
        }

        if(distcount<=k){
            return 0;
        }

        Arrays.sort(freq);

        int ans=0;
        int total=distcount-k;

        for(int i=0;i<26;i++){
            if(freq[i]>0 && total>0){
                ans+=freq[i];
                total--;
            }
        }
        return ans;
    }
}

// Input: s = "yyyzz", k = 1

// Output: 2

// Explanation:

// s has two distinct characters ('y' and 'z') with frequencies of 3 and 2, respectively.
// Since we can have at most k = 1 distinct character, remove all occurrences of any one character from the string.
// Removing all 'z' results in at most k distinct characters. Thus, the answer is 2.
 