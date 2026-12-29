class Solution {
    public boolean judgeCircle(String moves) {
        int x=0;
        int y=0;

        for(int i=0;i<moves.length();i++){
            char curr=moves.charAt(i);
            if(curr=='U'){
                y++;
            }else if(curr=='D'){
                y--;
            }else if(curr=='L'){
                x--;
            }else if(curr=='R'){
                x++;
            }
        }

        if(x==0 && y==0){
            return true;
        }
        return false;
    }
}

// Example 1:

// Input: moves = "UD"
// Output: true
// Explanation: The robot moves up once, and then down once. All moves have the same magnitude,
// so it ended up at the origin where it started. Therefore, we return true.


// Example 2:

// Input: moves = "LL"
// Output: false
// Explanation: The robot moves left twice. It ends up two "moves" to the left of the origin. 
// We return false because it is not at the origin at the end of its moves.