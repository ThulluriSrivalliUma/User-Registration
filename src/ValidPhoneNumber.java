public class ValidPhoneNumber {
    String pattern ="^[0-9]{1,3} [0-9]{10}$";
    public boolean checkPhoneNumber(String phonenum) {
        if (phonenum==null){
            return false;
        }
        return phonenum.matches(pattern);
    }
}
