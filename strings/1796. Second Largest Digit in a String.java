class Solution {
    public int secondHighest(String s) {
        int first=-1;
        int second=-1;
        for(int i=0;i<s.length();i++){
            int curr=s.charAt(i);
            if(curr>=48 &&curr<=57){
                int temp=s.charAt(i)-'0';
                if(temp>first){
                    second=first;
                    first=temp;
                }else if(second<temp && temp<first){
                    second=temp;
                }
            }
        }
        return second;
    }
}

// Example 1:

// Input: s = "dfa12321afd"
// Output: 2
// Explanation: The digits that appear in s are [1, 2, 3]. The second largest digit is 2./


// Example 2:

// Input: s = "abc1111"
// Output: -1
// Explanation: The digits that appear in s are [1]. There is no second largest digit.