public class ValidPassword {
    public void checkPassword(String password) {
        boolean n= ((password!=null) && (password.length()>=8));
        if(n){
            System.out.println("Valid Password");
        }
        else {
            System.out.println("Invalid Pasword");
        }
        return;
    }
}
