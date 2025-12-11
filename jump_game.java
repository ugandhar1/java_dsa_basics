class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int currentEnd = 0;
        int farthest = 0;

        // We stop at second last because from there we just need one last jump
        for (int i = 0; i < nums.length - 1; i++) {
            farthest = Math.max(farthest, i + nums[i]);

            // If we reached the end of the current jump range
            if (i == currentEnd) {
                jumps++;
                currentEnd = farthest;
            }
        }

        return jumps;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();
        int[] nums = {2,1,2,1,0};
        System.out.println("Minimum jumps needed: " + solution.jump(nums)); // Output: 2
    }
}
