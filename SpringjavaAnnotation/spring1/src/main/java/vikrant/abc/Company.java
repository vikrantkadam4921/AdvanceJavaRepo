package vikrant.abc;

import java.lang.reflect.Constructor;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Company {

    @Autowired
    @Qualifier("companyname")
    String cname;

    // @Autowired
    // @Qualifier("user3")
    List<User> user;

    // Address address;
    
    // @Autowired
    // public Company(@Qualifier("user1") User user)
    // {
    //     this.user = user;
    // }

    @Autowired
    public void setUser(List<User> user) {
        this.user = user;
    }

    public void show() {
        System.out.println("CompanyName ="+cname);
        for (User user2 : user) {
            user2.display();
        }
    }

}
