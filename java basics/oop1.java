public class oop1 {
    public static void main(String[] args) {
        Student s=new Student();
        s.show();
    }
}
class Student
{
    int roll = 5;
    String name = "xyz";

    void show() {
        System.out.println(roll);
        System.out.println(name);
    }
}