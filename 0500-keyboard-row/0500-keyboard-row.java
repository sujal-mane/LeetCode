class Solution {
    public String[] findWords(String[] words) {
        String[] rows = {
    "qwertyuiop",
    "asdfghjkl",
    "zxcvbnm"
};

HashMap<Character, Integer> map = new HashMap<>();

for (int i = 0; i < rows.length; i++) {
    for (int j = 0; j < rows[i].length(); j++) {
        map.put(rows[i].charAt(j), i + 1);
    }
}
List<String> st= new ArrayList<>();
for(int i=0 ; i< words.length; i++){

    String s= words[i].toLowerCase();
    int row=map.get(s.charAt(0));
    boolean f=true;
    for(int j=1; j< s.length(); j++){
        if(map.get(s.charAt(j))!=row){
            f=false;
            break;
        }
    }
    if(f){
        st.add(words[i]);
    }
}

return st.toArray(new String[0]);


    }
}