//Overload a method calculateArea for calculating the area of a circle (use radius as the argument), rectangle (use length and width), and triangle (use base and height).


class Hello{
    
    void area(int a){
        System.out.println(3.14*a*a);
    }
    
    void area(int a,int b){
        System.out.println(2*(a+b));
    }
    void area(int a , int b,int c){
        System.out.println(a*b/2);
    }
}
public class q2 {
    public static void main(String[] args){
    
    
    Hello obj=new Hello();
    obj.area(5,6,5);
}
}
