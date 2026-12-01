class Solution {
    public boolean checkString(String s) {
        int c=2;
        for(int i=1;i<s.length();i++){
            char a=s.charAt(i-1);
            char b=s.charAt(i);
            if(a=='b'&& b=='a'){
             return false;
        }
    }
      return true;
}
}