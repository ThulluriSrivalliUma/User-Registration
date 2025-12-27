public class ValidFirstName {
    String pattern = "^[A-Z][a-zA-Z]{2,}$";
    public boolean checkName(String firstName) {
        if (firstName==null){
            return false;
        }
        return firstName.matches(pattern);
    }
}
