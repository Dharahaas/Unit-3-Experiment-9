package Unit3Experiment9;
import org.hibernate.*;
import org.hibernate.cfg.*;
import jakarta.persistence.*;

@Entity
@Table(name="student")
class Student{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    @Column(name="name")
    private String name;
    @Column(name="age")
    private int age;
    Student(){}
    Student(String name,int age){this.name=name;this.age=age;}
    int getId(){return id;}
    String getName(){return name;}
    int getAge(){return age;}
    void setName(String n){name=n;}
    void setAge(int a){age=a;}
}

public class PartB{
    public static void main(String[] a){
        SessionFactory f=new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Student.class).buildSessionFactory();
        Session s=f.openSession();
        Transaction t=s.beginTransaction();
        Student st=new Student("Alex",21);
        s.save(st);
        t.commit();
        s.close();

        s=f.openSession();
        Student r=s.get(Student.class,1);
        System.out.println(r.getName()+" "+r.getAge());
        s.close();

        s=f.openSession();
        t=s.beginTransaction();
        r=s.get(Student.class,1);
        r.setAge(22);
        s.update(r);
        t.commit();
        s.close();

        s=f.openSession();
        t=s.beginTransaction();
        r=s.get(Student.class,1);
        s.delete(r);
        t.commit();
        s.close();
        f.close();
    }
}
