
class Hello{
    void sum(){
        System.out.println("Tbsm");
    }
    void sum(int a){
        System.out.println(a);
    }
    void sum(int a,int b){
        System.out.println(a+b);
    }
}
public class lec9 {
    public static void main(String[] args){

    
    Hello obj=new Hello();
    obj.sum(5,6);
}
}
