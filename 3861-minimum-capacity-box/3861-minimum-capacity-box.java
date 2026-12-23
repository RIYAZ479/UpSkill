class Solution {
    public int minimumIndex(int[] capacity, int itemSize) {
        for(int i = 0; i < capacity.length; i++) {
            if(itemSize == capacity[i]) {
                return i;
            }
        }

        int min = Integer.MAX_VALUE;
        int index = -1;

        for(int j = 0; j < capacity.length; j++) {
            if(min > capacity[j] && capacity[j] > itemSize) {
                min = capacity[j];
                index = j;
            }
        }

        return index;
    }
}