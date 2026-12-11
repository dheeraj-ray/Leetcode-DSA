import java.util.Arrays;
class Solution {
    public int thirdMax(int[] nums) {
        Arrays.sort(nums);
        int distinctcount=1;

        for(int i=nums.length-2; i>=0; i--){
            if(nums[i]!=nums[i+1]){
                distinctcount++;
    
            if(distinctcount==3){
                return nums[i];
            }
            
        }
        }
            return nums[nums.length-1];
        }
    }
