class Solution {
    public int maximumSum(int[] arr) {
        int ans=arr[0];
        int keep=arr[0];
        int del=0;
        for(int i=1;i<arr.length;i++)
        { del=Math.max(keep,del+arr[i]);
            keep=Math.max(arr[i],keep+arr[i]);
           
            ans=Math.max(ans,Math.max(keep,del));
        }
        return ans;
        
    }
}