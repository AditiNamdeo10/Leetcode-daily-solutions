class Solution {
    public String toLowerCase(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            int curr=s.charAt(i);
            if(curr<91 && curr>64){
                sb.append((char)(s.charAt(i)+32));
            }else{
                sb.append(s.charAt(i));
            }
            
        }
        return sb.toString();
    }

    //Second option
    // return s.toLowerCase();
}

// Example 1:

// Input: s = "Hello"
// Output: "hello"

// Example 2:

// Input: s = "here"
// Output: "here"

// Example 3:

// Input: s = "LOVELY"
// Output: "lovely"