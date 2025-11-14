public class freq {
    public static void main(String[] args){
        String str="photosynthesis";
        
        for(int i=0;i<str.length();i++){
            int count=1;
            for(int j=i+1;j<str.length();j++){
                if(str.charAt(i)==str.charAt(j)){
                    count++;
                }


            }
            System.out.println("\nFrequancy is");
            System.out.print(str.charAt(i) ); System.out.print("->"); System.out.print(count);

        }
    }
}
