public class ValidPassword {
    public boolean checkPassword(String password) {
        if (password==null) {
            System.out.println("Password cannot be null.");
            return false;
        }
        boolean isValid=true;
        if (password.length()<8) {
            System.out.println("Password length in less than 8.");
            isValid=false;
        }
        if (!password.matches(".*[A-Z].*")) {
            System.out.println("Password does not contain at least one Upper case. ");
            isValid=false;
        }
        if (!password.matches(".*[0-9].*")) {
            System.out.println("Password does not contain at least one Numeric value. ");
            isValid=false;
        }
        int count = password.replaceAll("[^!@#$%^&*()\\-+=<>?]","").length();
        if (count!=1) {
            System.out.println("Password should only contain one special character.");
            isValid=false;
        }
        if(isValid){
            return true;
        }
        return false;
    }
    public void validate(String password) throws InvalidPasswordException{
        if (!checkPassword(password)){
            throw new InvalidPasswordException("Invalid Password: "+password);
        }
    }
}
