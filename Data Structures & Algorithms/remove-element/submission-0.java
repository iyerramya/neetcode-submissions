class Solution {
    public int removeElement(int[] nums, int val) {
        int k = 0;
        for(int i=0; i<nums.length; i++) {
            if(nums[i]==val) {
                nums[i] = -1;
            } else {
                k++;
            }
        }
        for(int i=0; i<nums.length;i++) {
            if(nums[i] != -1) {
                continue;
            }
            int j = i;
            while(j<nums.length && nums[j]==-1) {
                j++;
            }
            if(j<nums.length) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }
        return k;
    }
}