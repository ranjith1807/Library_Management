public class Encrypt {
    public static String getPass(String pass){
        char[] str=pass.toCharArray();
        int len=pass.length();
        for(int index=0;index<len;index++){
            if(index%2==0){
                str[index]+=5;
            }
            else{
                str[index]-=5;
            }
        }
        return new String(str);
    }
    public static String createPass(String pass){
        char[] str=pass.toCharArray();
        int len=pass.length();
        for(int index=0;index<len;index++){
            if(index%2==0){
                str[index]-=5;
            }
            else{
                str[index]+=5;
            }
        }
        return new String(str);
    }
    
}
