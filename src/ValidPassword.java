public class ValidPassword {
    public void checkPassword(String password) {
        boolean isValid=true;
        if (password==null || password.length()<8) {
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
            System.out.println("Valid Password");
        }
        else {
            System.out.println("Invalid Pasword");
        }
        return;
    }
}
