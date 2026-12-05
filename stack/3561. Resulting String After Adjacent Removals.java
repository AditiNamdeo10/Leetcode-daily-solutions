class Solution {
    public String resultingString(String s) {
        StringBuilder sb=new StringBuilder();
        
        for(int i=0;i<s.length();i++){
            char curr=s.charAt(i);
                
            if(sb.length()>0){

                char temp=sb.charAt(sb.length()-1);

                if(Math.abs(temp-curr)==1 || Math.abs(temp-curr)==25){
                    sb.deleteCharAt(sb.length()-1);
                    continue;
                }
            }
            sb.append(curr);
        }
        return sb.toString();
        
    }
}

// Example 1:

// Input: s = "abc"
// Output: "c"
// Explanation: Remove "ab" from the string, leaving "c" as the remaining string.
// No further operations are possible. Thus, the resulting string 
// after all possible removals is "c".

// Example 2:
// Input: s = "adcb"
// Output: ""
// Explanation:
// Remove "dc" from the string, leaving "ab" as the remaining string.
// Remove "ab" from the string, leaving "" as the remaining string.
// No further operations are possible. Thus, the resulting string 
// after all possible removals is "".