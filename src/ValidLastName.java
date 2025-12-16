public class ValidLastName {
    String pattern = "^[A-Z][a-zA-Z]{2,}$";
    public void checkName(String lastName) {
        if (lastName.matches(pattern)) {
            System.out.println("Valid Last Name");
        } else {
            System.out.println("Invalid Last Name");
        }
    }
}
