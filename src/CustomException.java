class InvalidUserDetailException extends Exception{
    public InvalidUserDetailException(String message) {
        super(message);
    }
}
class InvalidFirstNameException extends InvalidUserDetailException{
    public InvalidFirstNameException(String message){
        super(message);
    }
}
class InvalidLastNameException extends InvalidUserDetailException{
    public InvalidLastNameException(String message){
        super(message);
    }
}
class InvalidEmailException extends InvalidUserDetailException{
    public InvalidEmailException(String message){
        super(message);
    }
}
class InvalidPhoneNumberException extends InvalidUserDetailException{
    public InvalidPhoneNumberException(String message){
        super(message);
    }
}
class InvalidPasswordException extends InvalidUserDetailException{
    public InvalidPasswordException(String message){
        super(message);
    }
}

