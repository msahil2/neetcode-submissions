class Solution {
    public int trap(int[] height) {
        int[] pa=new int[height.length];
        int[] sa= new int[height.length];
        int n=height.length;
        int total=0;
        pa[0]=height[0];
        for(int i=1;i<n;i++){
            pa[i]=Math.max(pa[i-1],height[i]);
        }
        sa[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--){
            sa[i]=Math.max(sa[i+1],height[i]);
        }
        for(int i=0;i<n;i++){
            int lm=pa[i];
            int rm=sa[i];
            if(height[i]<lm&&height[i]<rm){
                total+=Math.min(lm,rm)-height[i];
            }
        }
        return total;
    }
}
