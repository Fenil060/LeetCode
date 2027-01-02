class Solution {
    public int longestValidSubarray(int[] nums) {
        int ans = 0;
        
        for (int i = 0; i < nums.length; i++) {
            long sum = 0;
            Set<Integer> s = new HashSet<>();
            
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                s.add(nums[j]);
                int len = j - i + 1;
                
                if (sum % len == 0 && !s.contains((int) (sum / len))) {
                    ans = Math.max(ans, len);
                }
            }
        }
        
        return ans;
    }
}
