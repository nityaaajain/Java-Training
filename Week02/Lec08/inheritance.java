
class Animal{
    void eat(){
        System.out.println("Seedhe Maut");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("Tera Bhai");
    }
}
class Pug extends Dog{
    void job(){
        System.out.println("4 Life");
    }
}


public class inheritance {
      public static void main(String [] args){
        Pug s1=new Pug();
        s1.bark();
        s1.eat();
        s1.job();


      }
    
}
