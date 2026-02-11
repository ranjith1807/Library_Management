public class Login {
    Login(){
        getLogin();
    }

    private void getLogin() {
        System.out.print("\nEnter the USER ID : ");
        String userId=Main.input.next();
        System.out.print("Enter the password : ");
        String userPass=Main.input.next();
        new CheckID(userId,userPass);
    }
}
