class Solution:
    def numJewelsInStones(self, jewels: str, stones: str) -> int:
        lst=[]
        c=0
        for i in stones:
            if i in jewels:
                lst.append(i)
                c=c+1               
        return c

# Example 1:
# Input: jewels = "aA", stones = "aAAbbbb"
# Output: 3

# Example 2:
# Input: jewels = "z", stones = "ZZ"
# Output: 0