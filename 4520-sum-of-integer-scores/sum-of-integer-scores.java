class Solution {
    public int scoresSum(int[] nums) {
        int sum = 0;

        for (int num : nums) {
            int curr = num;

            int arr[] = new int[10];
            while (curr > 0) {
                int dig = curr % 10;
                arr[dig]++;
                curr /= 10;
            }

            for(int i=0; i<10; i++){
                if(arr[i] >= 2){
                    sum += arr[i]*i;
                }
            }
        }
    return sum;
    }
}