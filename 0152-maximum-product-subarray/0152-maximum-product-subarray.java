class Solution {
    public int maxProduct(int[] nums) {
        long max =nums[0], min =nums[0],m=nums[0];
        for(int i=1;i<nums.length;i++){
            if(nums[i]>0){
            max=Math.max(nums[i],max*nums[i]);
            min=Math.min(nums[i],min*nums[i]);
        }
        else if (nums[i]==0){
            max=min=0;
        }else{
        long temp =max;
        max=Math.max(nums[i],min*nums[i]);
        min=Math.min(nums[i],temp*nums[i]);

        } 
        m=Math.max(m,max);
    }
    return(int) m;
}}