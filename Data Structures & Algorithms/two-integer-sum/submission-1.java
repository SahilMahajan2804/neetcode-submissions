class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int curr = nums[i];
            int need = target - curr;
            if(mp.containsKey(need))return new int[]{mp.get(need), i};
            else mp.put(curr, i);
        }
        return new int[]{};
    }
}
