class Solution:
    def capitalizeTitle(self, title: str) -> str:
        ans=list()
        n=len(title)
        
        if n <= 2 or title[1] == ' ' or (n > 2 and title[2] == ' '):
            ans.append(title[0].lower())
        else:
            ans.append(title[0].upper())
        for i in range(1,len(title)):
            if title[i-1]==' ':
                if (i<n-2):
                    if title[i+1]==' ' or title[i+2]==' ':
                        ans.append(title[i].lower())
                    else:
                        ans.append(title[i].upper())
                else:
                    ans.append(title[i].lower())
            else:
                ans.append(title[i].lower())
        return "".join(ans)


# Example 1:

# Input: title = "capiTalIze tHe titLe"
# Output: "Capitalize The Title"
# Explanation:
# Since all the words have a length of at least 3, the first letter of each word is uppercase, and the remaining letters are lowercase.

# Example 2:

# Input: title = "First leTTeR of EACH Word"
# Output: "First Letter of Each Word"
# Explanation:
# The word "of" has length 2, so it is all lowercase.
# The remaining words have a length of at least 3, so the first letter of each remaining word 
# is uppercase, and the remaining letters are lowercase.

# Example 3:

# Input: title = "i lOve leetcode"
# Output: "i Love Leetcode"
# Explanation:
# The word "i" has length 1, so it is lowercase.
# The remaining words have a length of at least 3, so the first letter of each remaining word 
# is uppercase, and the remaining letters are lowercase.