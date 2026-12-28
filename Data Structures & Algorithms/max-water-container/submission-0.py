class Solution:
    def maxArea(self, arr: List[int]) -> int:
        i=0
        j=len(arr)-1
        sum=0
        max=float('-inf')
        while(i<j):
            sum=(j-i)*min(arr[i],arr[j])
            if max<sum:
                max=sum
            if arr[i]<=arr[j]:
                i+=1
            else:
                j-=1
        return max

        
        