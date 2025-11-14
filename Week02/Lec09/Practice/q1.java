//
class Hello{
    
    void sum(int a,int b,int c){
        System.out.println(a+b+c);
    }
    void sum(int a,int b){
        System.out.println(a+b);
    }
    void sum(double a,double b,double c){
        System.out.println(a+b+c);
    }
}
public class q1 {
    public static void main(String[] args){
    //double a=23;
    
    Hello obj=new Hello();
    obj.sum(5,6.0,6);
}
}
