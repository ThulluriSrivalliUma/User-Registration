public class ValidEmail {
    String pattern = "^[a-zA-Z0-9]+([._+-]?[a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\\.[a-zA-Z]{2,})+(\\.[a-zA-Z]{2,})?$";
    public boolean checkEmail(String email) {
        if (email==null){
            return false;
        }
        return email.matches(pattern);
    }
}
