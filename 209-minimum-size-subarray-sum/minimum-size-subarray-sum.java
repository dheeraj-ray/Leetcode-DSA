class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int left=0;
        int currentsum=0;
        int minLen=Integer.MAX_VALUE;

        for( int right=0; right<nums.length; right++){
            currentsum=currentsum+nums[right];

            while(currentsum>=target){
            minLen=Math.min(minLen, right-left+1);
            currentsum=currentsum-nums[left];
            left++;
        }
        
    }
    return minLen==Integer.MAX_VALUE? 0: minLen;
}
}