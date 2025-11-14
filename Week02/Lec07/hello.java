class Student{
    String name;
    int rollNumber;
    double marks;
    void display(){
        System.out.println( "Name"+ " "+ name);
        System.out.println("rollNumber"+ " "+ rollNumber);
        System.out.println("marks"+ " "+ marks);
    }
}

// class Main{
//     public static void main(String[] args) {
//         Student s1=new Student();
//         s1.name="om";
//         s1.rollNumber=155;
//         s1.marks=96.0;
//         Student s2=new Student();
//        s2.name="ram";
//        s2.rollNumber=101;
//        s2.marks=96.0;
//        s1.display();
//        s2.display();

        
//     }
// }
public class hello { public static void main(String[] args) {
        Student s1=new Student();
        s1.name="SM";
        s1.rollNumber=155;
        s1.marks=96.0;
        Student s2=new Student();
       s2.name="KR$";
       s2.rollNumber=101;
       s2.marks=100.0;
       s1.display();
       s2.display();
    
}
}
