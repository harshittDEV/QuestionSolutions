class Solution {
    public String decodeMessage(String key, String message) {
        key = key.replaceAll(" ", "");
        Map<Character,Character> m =new HashMap<>();
        StringBuilder ans=new StringBuilder();
        char v='a';
        for(int i=0;i<key.length();i++){
            if(!m.containsKey(key.charAt(i))){

            
            m.put(key.charAt(i),v++);
        }
        }
        for(int j=0;j<message.length();j++){
            if(m.containsKey(message.charAt(j))){
                ans.append(m.get(message.charAt(j)));
            }
            else{
                ans.append(message.charAt(j));
            }
        }
        
return ans.toString();
    }
}