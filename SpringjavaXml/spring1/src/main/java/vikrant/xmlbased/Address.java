package vikrant.xmlbased;

public class Address {

    int pincode;
    String city;

    // public void setaddress(int pincode) {
    // this.pincode = pincode;
    // // this.city = city;
    // }

    // public void setcity(String city) {
    // this.city = city;
    // }

    // public void setPincode(int pincode) {
    // this.pincode = pincode;
    // }

    // public void setCity(String city) {
    // this.city = city;
    // }

    public Address(int pincode, String city) {
        this.pincode = pincode;
        this.city = city;
    }

    public void display() {
        System.out.println("Pincode ="+pincode);
        System.out.println("City ="+city);
    }
}
