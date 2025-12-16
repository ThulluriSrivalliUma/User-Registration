public class ValidFirstName {
    String pattern = "^[A-Z][a-zA-Z]{2,}$";
    public void checkName(String firstName) {
        if (firstName.matches(pattern)) {
            System.out.println("Valid First Name");
        } else {
            System.out.println("Invalid First Name");
        }
    }
}
