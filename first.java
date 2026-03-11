class Person{
     private String name;
     private int age;
     public Person(String name,int age){
        this.name=name;
        this.age=age;
     }
   public String getname(){
    return name;
   }
   public int getage(){
    return age;
   }

}
class Student extends Person{
    private String major;
    public Student(String name,int age,String major){
        super(name, age);
        this.major = major;
    }
    public String getmajor(){
        return major;
    }
 }
public class first {
 
    
    public static void main(String[] args) {
       Student obj = new Student("Chetan",13,"Computer Science");
       System.out.println("name: "+ obj.getname());
       System.out.println("age: "+ obj.getage());
       System.out.println("major: "+ obj.getmajor());
    }
}


