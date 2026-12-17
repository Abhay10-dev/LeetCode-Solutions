class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        if(n <= 3) return n;

        int result = 3;

        int length = 2;
        for(int i=2; i < n; i++){
            if(nums[i]-nums[i-1] == nums[i-1]-nums[i-2]){
                length++;
            } else {
                length = 2;
            }

            result = Math.max(result, Math.min(n, length+1));
        }
        

        for(int i=1; i+1 < n; i++){
            int gap = nums[i+1] - nums[i-1];

            if(gap % 2 != 0) continue;

            int d = gap / 2;

            if(nums[i] == nums[i-1] + d) continue;

            int left = 1;
            for(int j=i-1; j >= 1 && nums[j]-nums[j-1] == d; j--){
                left++;
            }

            int right = 1;
            for(int j=i+1; j+1 < n && nums[j+1]-nums[j] == d; j++){
                right++;
            }

            result = Math.max(result, (left + right + 1));
        }

        return result;
    }
}