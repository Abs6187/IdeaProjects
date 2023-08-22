package OOPsinJAVA;

public class Student_Details {

    public static class Student{
        String name;
        int rollno;
        double percent;


    }

    public static void fun(Student x) {
        System.out.println(x.name);
        return;
    }
        public static void main(String[] args) {
        Student x = new Student();
        x.name = "ABS";
        x.rollno =  5;
        x.percent= 92.33;
        fun(x);


        Student s = new Student();
        s.name = "Guptaji";
        s.rollno =  45;
        s.percent= 93.33;

        fun(s);
    }
}
