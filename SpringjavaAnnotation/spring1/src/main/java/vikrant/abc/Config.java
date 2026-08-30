package vikrant.abc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan
public class Config {

    @Bean
    public String companyname() {
        return "TCS";
    }

    @Bean
    public User user1() {
        return new User(1, "vikrant", "Mumbai", 20, Address1(), info1());
    }

    @Bean
    public User user2() {
        return new User(2, "Ram", "Pune", 22, Address2(),info2());
    }

    @Bean
    public User user3() {
        return new User(3, "Aakash", "Delhi", 24, Address3(),info3());
    }

    @Bean
    public Address Address1() {
        return new Address(400043);
    }

    @Bean
    public Address Address2() {
        return new Address(800089);
    }

    @Bean
    public Address Address3() {
        return new Address(570043);
    }

    @Bean
    public personalinfo info1() {

        return new personalinfo("Vikrantkadam238@gmail.com", "vik@1212");
    }

    @Bean
    public personalinfo info2() {

        return new personalinfo("Ram@gmail.com", "ram@3434");
    }

    @Bean
    public personalinfo info3() {

        return new personalinfo("Aakash45@hmail.com", "aakash@6678");
    }
}
