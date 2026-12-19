class Solution {
    public boolean hasDuplicate(int[] nums) {
        ArrayList<Integer> val = new ArrayList<>();
        for(int ele : nums){
            if(val.contains(ele))return true;
            else val.add(ele);
        }
        return false;
    }
}