// Two-Pointer => left - non zero (swap), right - zero (no swap)
class Solution {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        int left = 0, right = 0;
        int temp = 0;
        for(right = 0; right < n; right++){
            if(nums[right] != 0){
                temp = nums[right];
                nums[right] = nums[left];
                nums[left] = temp;
                left++;
            }
        }
        
    }
}