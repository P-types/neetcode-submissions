class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] nums2=new int[2*(nums.length)];

        for(int i=0,n=nums.length;i<n;i++){
            nums2[i]=nums[i];
            nums2[i+n]=nums[i];
        }

        return nums2;
        
    }
}