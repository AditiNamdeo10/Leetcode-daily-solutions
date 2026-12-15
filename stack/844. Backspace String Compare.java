class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder sb1=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='#' && sb1.length()!=0){
                sb1.deleteCharAt(sb1.length()-1);
            }else if(s.charAt(i)!='#'){
                sb1.append(s.charAt(i));
            }
        }
        StringBuilder sb2=new StringBuilder();
        for(int i=0;i<t.length();i++){
            if(t.charAt(i)=='#' && sb2.length()!=0){
                sb2.deleteCharAt(sb2.length()-1);
            }else if(t.charAt(i)!='#'){
                sb2.append(t.charAt(i));
            }
        }

        return sb1.toString().equals(sb2.toString());
    }
} 

// Example 1:

// Input: s = "ab#c", t = "ad#c"
// Output: true
// Explanation: Both s and t become "ac".
// Example 2:

// Input: s = "ab##", t = "c#d#"
// Output: true
// Explanation: Both s and t become "".
// Example 3:

// Input: s = "a#c", t = "b"
// Output: false
// Explanation: s becomes "c" while t becomes "b".