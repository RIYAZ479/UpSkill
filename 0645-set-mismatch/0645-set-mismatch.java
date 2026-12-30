class Solution {
    public int[] findErrorNums(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(set.contains(nums[i])){
                    list.add(nums[i]);
                }else{
                set.add(nums[i]);
            }
        }
        int m=0;

         for (int i = 1; i <= nums.length; i++) {
            if (!set.contains(i)) {
                m = i;
            }
         }
            list.add(m);
        return list.stream().mapToInt(Integer::intValue).toArray();  
    }
}