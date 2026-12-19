class Solution {
    public boolean isAnagram(String s, String t) {
        // int xor = 0;
        Hashtable<Integer, Integer> ht =  new Hashtable<>();
        Hashtable<Integer, Integer> ht1 =  new Hashtable<>();
        for(int i=0; i<s.length(); i++){
            int ch = s.charAt(i);
            if(!ht.containsKey(ch)){
                ht.put(ch, 1);
            }else{
                ht.put(ch, ht.get(ch)+1);
            }
        }
        for(int i=0; i<t.length(); i++){
            int ch = t.charAt(i);
            if(!ht1.containsKey(ch)){
                ht1.put(ch, 1);
            }else{
                ht1.put(ch, ht1.get(ch)+1);
            }
        }
        return ht.equals(ht1);
    }
}
