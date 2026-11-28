class Solution {
    public int countDominantElements(int[] nums) {
        int dominent = 0;
        int n = nums.length;

        if(n==1){
            return 1;
        }

        if(nums[0] >= nums[1]){
            dominent++;
        }

        for(int i=1; i<n-1; i++){
            if(nums[i]*2 >= nums[i-1] + nums[i+1]){
                dominent++;
            }
        }

        if(nums[n-1] >= nums[n-2]){
            dominent++;
        }
    return dominent;
    }
}