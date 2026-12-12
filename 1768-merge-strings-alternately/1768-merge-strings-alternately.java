class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder p=new StringBuilder();
    int k=0;
    int i=0;
    int j=0;
    while(i<=word1.length()-1 && j<=word2.length()-1){
        p.append(word1.charAt(i));
        i++;
    
        p.append(word2.charAt(j));
        j++;
   
    }
    while(i<=word1.length()-1){
         p.append(word1.charAt(i));
        i++;
     
    }
    while(j<=word2.length()-1){
         p.append(word2.charAt(j));
        j++;
       
    }
return p.toString();
     }   
    }