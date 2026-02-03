public class check_Rotation {
    public static void main(String[] args) {
        String s1="abcdeabc";
        String s2="cabcdeab";

        
        if(s1.length()!=s2.length()) return;
        String str=s1+s1;
        
        for(int i=0;i<=str.length()-s2.length();i++){
            int j;
            int k;
            for(j=0;j<s2.length();j++){
                if(str.charAt(i+j) !=s2.charAt(j)) break;
            }
            
            if(j== s2.length()){
               
                
                System.out.println("index "+i);
                break;
            }
           
        }
        
    }
   
    
    
}
