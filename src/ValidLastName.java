public class ValidLastName {
    String pattern = "^[A-Z][a-zA-Z]{2,}$";
    public boolean checkName(String lastName) {
        if (lastName==null){
            return false;
        }
        return lastName.matches(pattern);
    }
}
