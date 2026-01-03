public class ValidEmail {
    String pattern = "^[a-zA-Z0-9]+([._+-]?[a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\\.[a-zA-Z]{2,})+(\\.[a-zA-Z]{2,})?$";
    public boolean checkEmail(String email) {
        if (email==null){
            return false;
        }
        return email.matches(pattern);
    }
    public void validate(String email) throws InvalidEmailException{
        if (email==null || !email.matches(pattern)){
            throw new InvalidEmailException("Invalid Email: "+email);
        }
    }
}
