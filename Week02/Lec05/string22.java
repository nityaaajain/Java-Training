

public class string22 {
    public static void main(String[] args){
    StringBuilder str=new StringBuilder("Tera");
    
    // Insert
    str.insert(2,"Bhai");
    System.out.println(str);

    //Append
    str.append(" Seedhe");    
    System.out.println(str);

    //Replace 
    str.replace(1,4,"Maut");
    System.out.println(str);
    
    // Delete
    str.delete(2,6);
    System.out.println(str);

    // Reverse
    str.reverse();
    System.out.println(str);

    //Length
    System.out.println(str.length());

    //capacity
    System.out.println(str.capacity());

    // deletecharAt
    str.deleteCharAt(1);
    System.out.println(str);

    // setCharAt
    str.setCharAt(0,'X');
    System.out.println(str);

    //





}
}
