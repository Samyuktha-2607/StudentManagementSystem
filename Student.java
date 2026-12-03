public class Student{
    int id;
    String name;
    int age;
    double marks;
   
    Student(int id,String name,int age,double marks){
        this.id=id;
        this.name=name;
        this.age=age;
        this.marks=marks;
    }
    void displayDetails(){
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Student Age: " + age);
        System.out.println("Student Marks: " + marks);
    }
    
}