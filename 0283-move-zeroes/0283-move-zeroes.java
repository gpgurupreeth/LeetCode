class Solution {
    public void moveZeroes(int[] nums) {
        int trav=0;
        for(int i=0;i<nums.length;i++){
            if(nums[trav]==0 && nums[i]==0){
                continue;
            }
            else if(nums[trav]==0 && nums[i]!=0){
                int temp=nums[i];
                nums[i]=nums[trav];
                nums[trav]=temp;
                trav++;
            }
            else{
                trav++;
            }
        }
    }
}