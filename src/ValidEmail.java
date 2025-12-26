public class ValidEmail {
    String pattern = "^[a-zA-Z0-9]+([._+-]?[a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\\.[a-zA-Z]{2,})+(\\.[a-zA-Z]{2,})?$";
    public void checkEmail(String email) {
        if (email.matches(pattern)) {
            System.out.println("Valid Email");
        } else {
            System.out.println("Invalid Email");
        }
    }
}
