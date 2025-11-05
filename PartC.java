package Unit3Experiment9;
import org.springframework.context.annotation.*;
import org.springframework.transaction.annotation.*;
import org.springframework.orm.hibernate5.*;
import org.hibernate.*;
import org.hibernate.cfg.*;
import jakarta.persistence.*;
import javax.sql.*;
import com.zaxxer.hikari.*;

@Entity
class Account{
    @Id
    private int id;
    private double balance;
    Account(){}
    Account(int id,double b){this.id=id;this.balance=b;}
    int getId(){return id;}
    double getBalance(){return balance;}
    void setBalance(double b){balance=b;}
}

interface AccountDao{
    Account get(int id);
    void update(Account a);
}

@Repository
class AccountDaoImpl implements AccountDao{
    private SessionFactory f;
    AccountDaoImpl(SessionFactory f){this.f=f;}
    public Account get(int id){return f.getCurrentSession().get(Account.class,id);}
    public void update(Account a){f.getCurrentSession().update(a);}
}

@Service
class BankService{
    private AccountDao d;
    BankService(AccountDao d){this.d=d;}
    @Transactional
    public void transfer(int from,int to,double amt){
        Account a1=d.get(from);
        Account a2=d.get(to);
        a1.setBalance(a1.getBalance()-amt);
        a2.setBalance(a2.getBalance()+amt);
        d.update(a1);
        d.update(a2);
    }
}

@Configuration
@EnableTransactionManagement
class Config{
    @Bean
    DataSource ds(){
        HikariDataSource h=new HikariDataSource();
        h.setJdbcUrl("jdbc:mysql://localhost:3306/test");
        h.setUsername("root");
        h.setPassword("");
        return h;
    }
    @Bean
    SessionFactory sf(){
        return new Configuration().addAnnotatedClass(Account.class).setProperty("hibernate.dialect","org.hibernate.dialect.MySQLDialect").setProperty("hibernate.hbm2ddl.auto","update").setProperty("hibernate.show_sql","true").buildSessionFactory();
    }
    @Bean
    PlatformTransactionManager tx(SessionFactory f){return new HibernateTransactionManager(f);}
    @Bean
    AccountDao dao(SessionFactory f){return new AccountDaoImpl(f);}
    @Bean
    BankService service(AccountDao d){return new BankService(d);}
}

public class PartC{
    public static void main(String[] a){
        AnnotationConfigApplicationContext ctx=new AnnotationConfigApplicationContext(Config.class);
        BankService b=ctx.getBean(BankService.class);
        b.transfer(1,2,500);
        ctx.close();
    }
}
