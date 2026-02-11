import java.sql.*;
public class Display {
    Display(){
        System.out.print("\n1.All BOOKS\n2.BARROWED BOOKS\n3.Back To menu\nEnter your choice : ");
        switch(Main.input.nextInt()){
            case 1:allbook();
            case 2:barrow("same");
            case 3:new Library();
        }
    }
    public static void allbook(){
        try {
            Statement state=Main.connection.createStatement();
            ResultSet set=state.executeQuery("select * from books;");
            boolean tog=true;
            while(set.next()){
                if(set.getString(2)==null && tog){
                    System.out.println("There is no books");
                    new Library();    
                }
                System.out.println(set.getInt(1) +"  " +set.getString(2) +"  " +set.getString(3) +"  " +set.getString(4));
                tog=false;
            }
            new Display();
            
        } catch (Exception e) {
        }
    }
    public static void barrow(String str) {
        try {
            Statement state=Main.connection.createStatement();
            ResultSet set=state.executeQuery("select * from books where availability='NO';");
            boolean tog=true;
            while(set.next()){
                if(set.getString(2)==null && tog){
                    System.out.println("There is no book barrowed");
                    new Library();    
                }
                System.out.println(set.getInt(1) +"  " +set.getString(2) +"  " +set.getString(3) +"  " +set.getString(4));
                tog=false;
            }
            if(str.equals("same")){
                new Display();
            }
            
        } catch (Exception e) {
        }
    }
    
}
