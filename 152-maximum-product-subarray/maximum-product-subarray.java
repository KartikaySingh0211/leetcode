class Solution {
    public int maxProduct(int[] nums) {
        int maxProd = Integer.MIN_VALUE, curMax = 1, curMin = 1;;
        for(int num: nums){
            int tmp = num * curMax;
            curMax = Math.max(Math.max(num * curMax, num * curMin), num);
            curMin = Math.min(Math.min(tmp, num * curMin), num);
            maxProd = Math.max(maxProd, curMax);
        }
        return maxProd;
    }
}