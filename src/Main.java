import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("User Registration");
        Scanner sc=new Scanner(System.in);
        ValidFirstName Name =new ValidFirstName();
        ValidLastName LName=new ValidLastName();
        ValidEmail Email=new ValidEmail();
        ValidPhoneNumber Phone=new ValidPhoneNumber();
        ValidPassword Password=new ValidPassword();

        System.out.println("Enter the first Name: ");
        String firstName=sc.nextLine();
        boolean fName=Name.checkName(firstName);
        if (fName){
            System.out.println("Valid First Name");
        }
        else{
            System.out.println("Invalid First Name.");
        }
        try {
            Name.validate(firstName);
            System.out.println("First Name validated successfully (Exception Check)");
        } catch(InvalidFirstNameException e) {
            System.out.println("Exception: "+e.getMessage());
        }
        System.out.println("Enter the Last Name: ");
        String LastName=sc.nextLine();
        boolean Lname=LName.checkName(LastName);
        if (Lname){
            System.out.println("Valid Last Name.");
        }
        else{
            System.out.println("Invalid Last Name.");
        }
        try {
            LName.validate(LastName);
            System.out.println("Last Name validated successfully (Exception Check)");
        } catch (InvalidLastNameException e) {
            System.out.println("Exception: " + e.getMessage());
        }        System.out.println("Enter Email: ");
        String emailID=sc.nextLine();
        boolean mail=Email.checkEmail(emailID);
        if (mail){
            System.out.println("Valid Email");
        } else{
            System.out.println("Invalid Email");
        }
        try {
            Email.validate(emailID);
            System.out.println("Email validated successfully (Exception Check)");
        } catch (InvalidEmailException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        System.out.println("Enter Phone Number: ");
        String phoneNum=sc.nextLine();
        boolean pn=Phone.checkPhoneNumber(phoneNum);
        if (pn){
            System.out.println("Valid Phone Number");
        } else{
            System.out.println("Invalid Phone Number");
        }
        try {
            Phone.validate(phoneNum);
            System.out.println("Phone Number validated successfully (Exception Check)");
        } catch (InvalidPhoneNumberException e) {
            System.out.println("Exception: " + e.getMessage());
        }
        System.out.println("Enter Password: ");
        String pass=sc.nextLine();
        boolean pW=Password.checkPassword(pass);
        if (pW){
            System.out.println("Valid Password.");
        } else{
            System.out.println("Invalid Password.");
        }
        try {
            Password.validate(pass);
            System.out.println("Password validated successfully (Exception Check)");
        } catch (InvalidPasswordException e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}
