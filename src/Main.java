import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("User Registration");
        Scanner sc=new Scanner(System.in);
        ValidFirstName Name =new ValidFirstName();
        System.out.println("Enter the first Name: ");
        String firstName=sc.nextLine();
        Name.checkName(firstName);
    }
}
