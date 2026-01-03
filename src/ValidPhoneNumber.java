public class ValidPhoneNumber {
    String pattern ="^[0-9]{1,3} [0-9]{10}$";
    public boolean checkPhoneNumber(String phonenum) {
        if (phonenum==null){
            return false;
        }
        return phonenum.matches(pattern);
    }
    public void validate(String phone) throws InvalidPhoneNumberException{
        if (phone==null || !phone.matches(pattern)){
            throw new InvalidPhoneNumberException("Invalid Phone Number: "+phone);
        }
    }
}
