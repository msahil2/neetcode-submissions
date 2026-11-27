class Solution:
    def isPalindrome(self, s: str) -> bool:
        string=""
        for i in range(len(s)-1,-1,-1):
            if s[i].isalnum():
                string+=s[i].lower()
        print(string)
        if string[::-1]==string:
            return True
        else:
            return False
        