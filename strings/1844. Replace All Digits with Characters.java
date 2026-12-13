class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb= new StringBuilder();
        for(int i=0;i<s.length();i+=2){
            char currchar=s.charAt(i);
            sb.append(currchar);

            if(!(i+1>=s.length())){

                int currdig=(int)(s.charAt(i+1)-'0');
                char temp=(char)(currchar+currdig);
                sb.append(temp);
           }

        }
        return sb.toString();
    }
}

// Example 1:

// Input: s = "a1c1e1"
// Output: "abcdef"
// Explanation: The digits are replaced as follows:
// - s[1] -> shift('a',1) = 'b'
// - s[3] -> shift('c',1) = 'd'
// - s[5] -> shift('e',1) = 'f'


// Example 2:

// Input: s = "a1b2c3d4e"
// Output: "abbdcfdhe"
// Explanation: The digits are replaced as follows:
// - s[1] -> shift('a',1) = 'b'
// - s[3] -> shift('b',2) = 'd'
// - s[5] -> shift('c',3) = 'f'
// - s[7] -> shift('d',4) = 'h'
 