class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        int n = op.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<n;i++){
            int idx = map.get(op[i][0]);
            nums[idx] = op[i][1];
            map.remove(op[i][0]);
            map.put(op[i][1],idx);
        }
        return nums;
    }
}