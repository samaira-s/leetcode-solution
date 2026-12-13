class Solution {
    public String replaceDigits(String s) {
        char[] arr=s.toCharArray();
        for(int i=1;i<s.length();i+=2){
            arr[i]=shift(arr[i-1],(arr[i]-'0'));
        }
          return new String(arr);}
        char shift( char a, int b ){
            char c= (char)(a+b);
            return c;
        }
      
    }
