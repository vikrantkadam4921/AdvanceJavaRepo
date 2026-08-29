package vikrant.abc;

public class User {

    int id;
    String username;
    String city;
    int age;

    Address address;

    personalinfo info;

    public User(int id, String username, String city, int age, Address address,personalinfo info) {
        this.id = id;
        this.username = username;
        this.city = city;
        this.age = age;
        this.address = address;
        this.info = info;
    }

    public void display() {
        System.out.println(id);
        System.out.println(username);
        System.out.println(city);
        System.out.println(age);
        address.display();
        info.displayInfo();
        System.out.println("==============");
    }

}
