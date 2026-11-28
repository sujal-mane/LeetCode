class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int c=0;
        Map<Character, Integer>  mp= new HashMap<>();
        for(char ch : stones.toCharArray()){
            if(mp.containsKey(ch)){
                mp.put(ch , mp.get(ch)+1);
            }else{
                mp.put(ch, 1);
            }
        }
        for(char ch : jewels.toCharArray()){
            if(mp.containsKey(ch)) {
                c +=mp.get(ch);
                mp.remove(ch);
            }
        }
        return c;

    }
}