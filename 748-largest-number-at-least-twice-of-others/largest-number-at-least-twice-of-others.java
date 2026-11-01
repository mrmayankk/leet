class Solution {
    public int dominantIndex(int[] nums) {
        int largest= -1, idx = -1, sec = -1;
        for ( int i=0; i<nums.length; i++)
        {
            if(nums[i]>largest)
            {
                sec = largest;
                largest= nums[i];
                idx = i;
            }
            else if(nums[i] > sec){
                sec = nums[i];
            }

        }
        return sec * 2 <= largest ? idx : -1;
    }
}