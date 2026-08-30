package vikrant.xmlbased;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

    public static void main(String[] args) {
        
        ApplicationContext con = new ClassPathXmlApplicationContext("vikrant.xml");
        college c= con.getBean(college.class);

        c.show();
    }
}
