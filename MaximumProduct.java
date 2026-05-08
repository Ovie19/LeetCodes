class MaximumProduct {
    public int maximumProduct(int[] nums) {
        if (nums.length == 3)
            return nums[0] * nums[1] * nums[2];

        int firstMax = Integer.MIN_VALUE;
        int secondMax = firstMax;
        int thirdMax = firstMax;

        int firstMin = Integer.MAX_VALUE;
        int secondMin = firstMin;

        for(int index = 0; index < nums.length; index++) {
            if(nums[index] > firstMax) {
                thirdMax = secondMax;
                secondMax = firstMax;
                firstMax = nums[index];
            } else if(nums[index] > secondMax) {
                thirdMax = secondMax;
                secondMax = nums[index];
            } else if (nums[index] > thirdMax) {
                thirdMax = nums[index];
            }

            if(nums[index] < firstMin) {
                secondMin = firstMin;
                firstMin = nums[index];
            } else if (nums[index] < secondMin)
                secondMin = nums[index];

        }

        return Math.max(firstMax * secondMax * thirdMax, firstMin * secondMin * firstMax);
    }
}