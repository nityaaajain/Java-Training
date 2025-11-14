

public class reverseword {
    public static void main(String[] args){
    String str="Tera Bhai SM";
    String a[]= str.split(" ");
    StringBuilder res=new StringBuilder();
    for(String ele:a){
        StringBuilder val=new StringBuilder(ele);
        res.append(val.reverse().append(" "));
    }
    System.out.println(res);
     

}
}
