import java.sql.Statement;
public class User {

    public static void removeuser() {
        System.out.print("\nEnter the UserName to be removed : ");
        String str=Main.input.next();
        System.out.print("Enter the password for confirmation : ");
        String pass=Main.input.next();
        if(CheckID.pass.equals(pass)){
            removeuserDB(str);
        }
        else{
            System.out.print("==Invalid Pass==");
            Library.display();
        }

    }

    

    public static void adduser() {
        System.out.print("\nEnter the User to be added : ");
        String  str=Main.input.next();
        System.out.print("Enter the temprory password for the user : ");
        String pass=Main.input.next();
        System.out.print("Enter you password for confirmation : ");
        String userPass=Main.input.next();
        if(CheckID.pass.equals(userPass)){
            adduserDB(str,pass);
        }
        else{
            System.out.print("==Invalid Pass==");
            Library.display();
        }


    }

    public static void changePass() {
        System.out.print("\nEnter the name : ");
        String str=Main.input.next();
        System.out.print("Enter the old password : ");
        String pass=Main.input.next();
        System.out.print("Enter the new password : ");
        String newpass=Main.input.next();
        changePassDB(str,newpass);
        new Login();


    }
    private static void changePassDB(String str, String newpass) {

        try{
            Statement state=Main.connection.createStatement();
            state.execute("update userdata set userpassword='"+Encrypt.createPass(newpass)+"' where userid='"+str+"' ;");
            System.out.println("\n==User password has been updated Successfully==");
            new Library();
        }
        catch(Exception e){
            System.out.print("==Something went wrong try again==");
            new Library();
        }
    }



    private static void adduserDB(String str,String pass) {
        try{
            Statement state=Main.connection.createStatement();
            state.execute("insert into userdata values('"+str+"','"+Encrypt.createPass(pass)+"');");
            System.out.println("\n==User has been added Successfully==");
            new Library();
        }
        catch(Exception e){
            System.out.print("Entered Name is wrong");
            new Library();
        }

        
    }

    private static void removeuserDB(String str) {
        try{
            Statement state=Main.connection.createStatement();
            if(CheckID.pass.equals("admin")){
                state.execute("delete from userdata where userid='"+str+"'");
                System.out.println("\n==User has been removed Successfully==");
            }
            else{
                System.out.println("== Invalid password ==");
            }
            new Library();
        }
        catch(Exception e){
            System.out.print("Entered Name is wrong");
            new Library();
        }

        
    }



    
    
}
