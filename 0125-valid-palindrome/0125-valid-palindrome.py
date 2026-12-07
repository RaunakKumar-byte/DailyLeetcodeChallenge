class Solution:
    def isPalindrome(self, s: str) -> bool:
        n=len(s)
        l=0
        r=n-1
        while l<r:
            if(not s[l].isalnum()):
                l=l+1
            elif(not s[r].isalnum()):
                r=r-1
            else:
                lw=s[l].lower()
                rw=s[r].lower()
                if(lw!=rw):
                    return False
                l=l+1
                r=r-1
        return True
            

        