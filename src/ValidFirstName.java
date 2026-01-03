public class ValidFirstName {
    String pattern = "^[A-Z][a-zA-Z]{2,}$";
    public boolean checkName(String firstName) {
        if (firstName==null){
            return false;
        }
        return firstName.matches(pattern);
    }
    public void validate(String firstName) throws InvalidFirstNameException{
        if (firstName==null || !firstName.matches(pattern)){
            throw new InvalidFirstNameException("Invalid First Name: "+firstName);
        }
    }
}
