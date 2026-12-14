class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int currentcount = 0;
        int maxcount = 0;
        for(int i=0; i < nums.length; i++){
            if(nums[i] == 1){
                currentcount++;
              maxcount =  Math.max(maxcount,currentcount);
            }else if(nums[i] == 0){
                 currentcount = 0;
            }
        }return maxcount;
    }
}