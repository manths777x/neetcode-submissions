class Solution {

    public String encode(List<String> strs) {

           StringBuilder sb= new StringBuilder();
        for(String s : strs){
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String encode) {
 List<String> words= new ArrayList<>();
        int pos=0;

        while (pos<encode.length()){
            int separator= encode.indexOf("#", pos);
           int length= Integer.parseInt(encode.substring(pos, separator));
            int wordStart= separator+1;
            int wordEnd=wordStart+length;
            String word= encode.substring(wordStart, wordEnd);

            words.add(word);
            pos= wordEnd;
        }
        return words;
    
    }
}
