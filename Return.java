import java.sql.Statement;

public class Return {

    public static void returnBook() {
        Display.barrow("notsame");
        System.out.print("\nEnter the id of the book to be returned (if more than one separarte it by comma) :");
        String[] id=Main.input.next().split(",");
        change(id);

    }

    private static void change(String[] id) {
        try {
            int len=id.length;
            for(int index=0;index<len;index++){
                Statement state=Main.connection.createStatement();
                state.execute("update books set availability='YES' where ids="+id[index]+"");
            }
            System.out.println("You have successfully returned "+len+" the books");
            new Library();
            
        } catch (Exception e) {
            System.out.println("You can not barrow that book"+e);
        }
    }
    
}
