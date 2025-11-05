package Unit3Experiment9;
import org.springframework.context.annotation.*;
import org.springframework.stereotype.*;

class Course{
    void show(){System.out.println("Course: Java Programming");}
}

class Student{
    private Course c;
    Student(Course c){this.c=c;}
    void display(){System.out.println("Student enrolled in:");c.show();}
}

@Configuration
class Config{
    @Bean
    Course course(){return new Course();}
    @Bean
    Student student(){return new Student(course());}
}

public class PartA{
    public static void main(String[] a){
        AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(Config.class);
        Student s=ctx.getBean(Student.class);
        s.display();
        ctx.close();
    }
}
