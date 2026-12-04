class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;
        int[] nu=new int[2*n];

        for(int i=0;i<n;i++){
            nu[i]=nums[i];
            nu[i+n]=nums[i];
        }

        return nu;
        
    }
}