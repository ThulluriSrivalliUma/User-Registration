public class ValidPhoneNumber {
    String pattern ="^[0-9]{1,3} [0-9]{10}$";
    public void checkPhoneNumber(String phonenum) {
        if (phonenum.matches(pattern)) {
            System.out.println("Valid Phone Number");
        } else {
            System.out.println("Invalid Phone Number");
        }
    }
}
