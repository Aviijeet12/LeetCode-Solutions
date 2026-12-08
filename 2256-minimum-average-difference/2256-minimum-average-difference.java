class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pre = new long[n];
        pre[0] = nums[0];
        long[] suff = new long[n];
        suff[n-1] = nums[n-1];

        for(int i=1;i<n;i++){
            pre[i] = pre[i-1]+nums[i];
        }
        for(int i=n-2;i>=0;i--){
            suff[i] = suff[i+1]+nums[i];
        }

        long min = Long.MAX_VALUE;
        int ans = 0;
        for(int i=0;i<n;i++){
            long left = pre[i]/(i+1);
            long right = 0;
            if(i!=n-1){
                right = suff[i+1]/(n-i-1);
            }
            long d = Math.abs(left-right);
            if(d<min){
                min = d;
                ans = i;
            }
        }
        return ans;
    }
}