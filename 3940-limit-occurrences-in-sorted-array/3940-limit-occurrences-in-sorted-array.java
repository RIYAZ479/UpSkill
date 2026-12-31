class Solution {
    public int[] limitOccurrences(int[] nums, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int a = nums[i];

            if (map.getOrDefault(a, 0) < k) {
                list.add(a);
                map.put(a, map.getOrDefault(a, 0) + 1);
            }
        }

        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}