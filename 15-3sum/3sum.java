class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> RES = new ArrayList<>();

        for(int I = 0; I < nums.length; I++){
            if(nums[I] > 0) break;
            if(I > 0 && nums[I] == nums[I - 1]) continue;

            int L = I + 1;
            int R = nums.length - 1;

            while(L < R){
                int SUM = nums[I] + nums[L] + nums[R];
                if(SUM > 0) R--;
                else if(SUM < 0) L++;
                else {
                    RES.add(Arrays.asList(nums[I], nums[L], nums[R]));
                    L++;
                    R--;
                    while(L < R && nums[L] == nums[L - 1]) L++;
                } 
            }
        }

        return RES;
    }
}