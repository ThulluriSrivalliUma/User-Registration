import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("User Registration");
        Scanner sc=new Scanner(System.in);
        ValidFirstName Name =new ValidFirstName();
        ValidLastName LName=new ValidLastName();
        ValidEmail Email=new ValidEmail();
        System.out.println("Enter the first Name: ");
        String firstName=sc.nextLine();
        Name.checkName(firstName);
        System.out.println("Enter the Last Name: ");
        String LastName =sc.nextLine();
        LName.checkName(LastName);
        System.out.println("Enter Email: ");
        String emailID= sc.nextLine();
        Email.checkEmail(emailID);

    }
}
