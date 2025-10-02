
public class Main {
    public static void main(String[] args) {

        User user = new User("John");
        Address address = new Address("Kyiv", "Staronavodnytska, 45/1", "01011");
        user.setAddress(address);
        System.out.println("User " + user.getUsername() + " lives at " + user.getAddress());
    }
}