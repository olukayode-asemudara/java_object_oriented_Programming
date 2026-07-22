package eStore;

public class User {

    private String firstName;
    private String lastName;
    private String email;
    private String address;
    private String password;
    private int age;
    private String phone;

    public User(String firstName, String lastName, String email, String address,
                String password, int age, String phone) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.address = address;
        this.password = password;
        this.age = age;
        this.phone = phone;
    }

    public String getName() {
        return firstName + " " + lastName;
    }


    public String getEmail() {
        return email;
    }
}