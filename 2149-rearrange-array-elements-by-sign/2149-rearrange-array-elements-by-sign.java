class Solution {
    public int[] rearrangeArray(int[] nums) {
        int ans [] = new int [nums.length];
        int i = 0;
        int j = 0;

        for(int k = 0 ; k<nums.length ; k++){
            if(k%2 == 0){
                while(nums[i]<0){
                    i++;
                }
                ans[k] = nums[i];
                i++;
            } else {
                while(nums[j]>0){
                    j++;
                }
                ans[k] = nums[j];
                j++;
            }
        }
        return ans;
    }
}