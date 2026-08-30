package vikrant.xmlbased;

// import java.util.List;

public class Student {

    int id;
    String name;
    int age;

    // List<Address> address;

    Address address;

    // public void setaddress(List<Address> address) {
    // this.address=address;
    // }

    public Student(int id, String name, int age, Address address) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public void display() {
        System.out.println("ID ="+id);
        System.out.println("Name ="+name);
        System.out.println("Age ="+age);
        address.display();
        System.out.println("===========");
    }

}
