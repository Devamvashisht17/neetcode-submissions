class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] arr= new int[nums.length];
        int prefix=1;
        int n= nums.length;
        for(int i=0;i<nums.length;i++){
            arr[i] = prefix;
            prefix=prefix* nums[i];
        }
        int suffix=1;
        for(int j=n-1;j>=0;j--){
            arr[j] = arr[j]* suffix;
            suffix=suffix* nums[j];
        }
        return arr;
    }
}  
