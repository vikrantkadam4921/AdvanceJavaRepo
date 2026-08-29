package vikrant.abc;

public class personalinfo {

    String email;
    String password;

	public personalinfo(String email, String password) {
		this.email = email;
		this.password = password;
	}

    public void displayInfo() {
        System.out.println(email);
        System.out.println(password);
    }

    
}
