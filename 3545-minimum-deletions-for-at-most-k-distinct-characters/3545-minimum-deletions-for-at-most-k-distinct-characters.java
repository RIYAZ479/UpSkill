class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        HashSet<Character> set=new HashSet<>();
        int d=0;
        for(int i=0;i<s.length();i++){
            set.add(s.charAt(i));
        }
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        if(set.size()==k || set.size()<k){
            return 0;
        }else if(set.size()==s.length()){
            return set.size()-k;
        }else if(set.size()>k){
   for(int p = 0; p < set.size() - k; p++) {
    int min = Collections.min(map.values());

    for(char c : map.keySet()) {
        if(map.get(c) == min) {
            map.remove(c);
            break;
        }
    }

    d += min;
}
        }

        return d;



    }
}