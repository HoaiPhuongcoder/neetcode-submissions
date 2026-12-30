class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++){
            if(map.get(nums[i]) == null){
                map.put((target - nums[i]), i);
            }else{
                int[] result = {map.get(nums[i]), i};
                return result;
            }
        }
        return new int[]{0,0};
    }
}
