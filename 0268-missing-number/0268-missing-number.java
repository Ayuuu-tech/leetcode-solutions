class Solution {
    public int missingNumber(int[] nums) {
        HashMap <Integer , Integer> map = new HashMap<>();
        for(int i = 0 ; i<=nums.length ; i++){ 
            map.put(i,1);
        }
        for(int i = 0 ;i<nums.length ; i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],0);
            }
        }
        for(int i = 0 ; i<=nums.length ; i++){ 
            if(map.get(i) == 1){
                return i;
            }
        }
        return -1;
    }
}