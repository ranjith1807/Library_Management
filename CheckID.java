import java.sql.*;

public class CheckID {
    public static String id;
    public static String pass;
    CheckID(String id,String pass){
        CheckID.id=id;
        CheckID.pass=pass;
        
        check();
    }
    private void check(){
        try {
            Statement statement=Main.connection.createStatement();
            ResultSet set=statement.executeQuery("select userpassword from userdata where userid='"+id+"'");
            set.next();
            String passDB=set.getString(1);
            if((Encrypt.getPass(passDB)).equals(pass)){
                new Library();
            }
            else{
                System.out.println("==INVALID PASSWORD/USERID==");
                new Login();
            }
            
        } catch (Exception e) {
            System.out.println(e);
        }
    }

}
