import java.sql.*;

public class Rent {

    public static void searchAndBarrow() {
        System.out.print("\nEnter the Book name to be Searched : ");
        String bookname=Main.input.next();
        search(bookname);
        System.out.print("Enter the Book id You want to barrow (if you want to barrow more than one book sepsrste ids by comma ) :");
        String[] id=Main.input.next().split(",");
        barrow(id);
    }
   

    public static void search(String name){
        try {
            Statement state=Main.connection.createStatement();
            ResultSet set=state.executeQuery("select * from books where bookname regexp '"+name+"'");
            boolean tog=true;
            while(set.next()){
                if(set.getString(2)==null && tog){
                    System.out.println("There is no book named liked that Please try again :");
                    searchAndBarrow();
                }
                
                System.out.println(set.getInt(1) +"  " +set.getString(2) +"  " +set.getString(3) +"  " +set.getString(4));
                tog=false;
            }
            
        } catch (Exception e) {
            System.out.println("No book has a name like that"+e);
        }


    }
    private static void barrow(String[] id) {
        try {
            int len=id.length;
            for(int index=0;index<len;index++){
                Statement state=Main.connection.createStatement();
                state.execute("update books set availability='NO' where ids="+id[index]+"");
            }
            System.out.println("You have successfully rented "+len+" the books");
            new Library();
            
        } catch (Exception e) {
            System.out.println("You can not barrow that book"+e);
        }
        
    }
    
}
