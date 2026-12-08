class Solution {
    public int minimumAverageDifference(int[] nums) {
        long sum = 0 ;
        for(int i=0;i<nums.length;i++)
        {
            sum+=nums[i];
        }
        long cnt = 0;
        int len = nums.length;
        long val = 0;
        int min = 0;
        long chk = Long.MAX_VALUE;
        for(int i=0;i<len;i++)
        {
            val+=nums[i];
            sum-=nums[i];
            cnt= Math.abs((val/(i+1)) - (sum==0?0:(sum/(len-i-1))));
            //System.out.print((i+1) + " " + (len-i-1) + " ");
            //System.out.println(val + " " + sum + " " + cnt);
            if(chk>cnt) {
            chk = cnt; 
            min = i;
            }
        }
        return min;
    }
}