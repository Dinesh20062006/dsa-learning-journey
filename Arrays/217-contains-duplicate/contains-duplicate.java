class Solution {
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);
        boolean flag=false;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i-1]==nums[i]){
                flag=true;
                break;
            }
        }
        return flag;
    }
}