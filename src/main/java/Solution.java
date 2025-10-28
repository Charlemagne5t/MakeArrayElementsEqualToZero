import java.util.Arrays;

class Solution {
    public int countValidSelections(int[] nums) {
        int sum = 0;
        for(int x : nums) {
            sum += x;
        }

        int res = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0) {
                res += check(i, nums, 1, sum);
                res += check(i, nums, -1, sum);
            }
        }
        return res;
    }
    int check(int i, int[] nu, int dir, int sum) {
        int[] nums = Arrays.copyOf(nu, nu.length);
        while(sum != 0) {
            if(i < 0 || i == nums.length){
                return 0;
            }
            if(nums[i] == 0) {
                i += dir;
            }else {
                nums[i]--;
                sum--;
                dir = -dir;
                i += dir;
            }
        }

        return 1;
    }
}