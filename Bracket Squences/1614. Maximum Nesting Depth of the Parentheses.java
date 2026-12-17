class Solution {
    public int maxDepth(String s) {

        int left=0;
        int right=0;
        int count=Integer.MIN_VALUE;

        for(int i=0;i<s.length();i++){

            if(s.charAt(i)=='('){
                left++;
            }else if(s.charAt(i)==')'){
                right++;
            }

            int curr=left-right;

            count=Math.max(count,curr);
        }

        return count;

        //FORMULA: Depth of any character in vps=
        // (number of brackets before it) - (number of right brackets before it)


        // int maxcount=Integer.MIN_VALUE;
        // int count=0;
        // Stack<Character>st=new Stack<>();
        // for(int i=0;i<s.length();i++){
        //     char curr=s.charAt(i);
        //     int c=0;
        //     if(curr=='('){
        //         count++;
        //         maxcount=Math.max(maxcount,count);
        //     }else if(curr==')'){
        //         count--;
        //     }

        // }
        // return maxcount;
    }
}

// Example 1:
// Input: s = "(1+(2*3)+((8)/4))+1"
// Output: 3
// Explanation:
// Digit 8 is inside of 3 nested parentheses in the string.

// Example 2:
// Input: s = "(1)+((2))+(((3)))"
// Output: 3
// Explanation:
// Digit 3 is inside of 3 nested parentheses in the string.

// Example 3:
// Input: s = "()(())((()()))"
// Output: 3