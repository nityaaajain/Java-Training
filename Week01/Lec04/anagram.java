public class anagram {
    public static void main(String[] args){
        String str1="hello";
        String str2="lleho";
            int freq2[]=new int[256];
            int n=0;
        int freq1[]=new int[256];
        for(char ch:str1.toCharArray())
        {
            freq1[ch]++;
        }
        for(char ch:str2.toCharArray())
        {
            freq2[ch]++;
        }

        for(int i=0;i<256;i++){
            if(freq1[i]==freq2[i]){
                n=1;
                
            }
            else{
                n=0;
                break;
            }
        }
        if(n==1){
            System.out.println("Valid Anagram");

        }
        else{
            System.out.println("Nope");
        }
    }
}