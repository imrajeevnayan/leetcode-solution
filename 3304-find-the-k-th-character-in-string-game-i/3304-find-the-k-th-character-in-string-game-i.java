class Solution {
    public char kthCharacter(int k) {
        StringBuilder word=new StringBuilder("a");

        while(word.length()< k){
         int n = word.length();  // Missing line
            for(int i=0;i<n;i++){
                char ch=word.charAt(i);
                word.append((char)(ch+1));
            }
        }
      return word.charAt(k-1);
    }
}