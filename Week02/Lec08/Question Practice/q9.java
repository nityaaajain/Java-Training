//Q: Write a Java program where:
//- Class Person has method displayName()
//- Class Student inherits Person and adds method displayClass()
//- Class Monitor inherits Student and adds method checkDiscipline()
//- Create an object of Monitor and call all three 
class Person{
    void displayName(){
        System.out.println("TBSM");
    }
}
class Student extends Person{
    void displayClass(){
        System.out.println("First Class");
    }
}
class Monitor extends Student{
    void checkDisplay(){
       // System.out.println("Calm");
        Monitor m2=new Monitor();
        m2.displayClass();
        m2.displayName();
    }
}
public class q9 {
    public static void main(String[] args){
      Monitor m1=new Monitor();
      m1.checkDisplay();
      
    }
}

