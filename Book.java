import java.sql.Statement;

public class Book {

    public static void addBook() {
        System.out.print("Enter The Book Name : ");
        String bookName=Main.input.next();
        System.out.print("Enter the Rent Price Of the Book : ");
        String price=Main.input.next();
        addBookDb(bookName,price);
    }    

    public static void removeBook() {
        System.out.print("Enter The Book Name to be removed : ");
        String bookName=Main.input.next();
        removeBookDB(bookName);
    }

    private static void addBookDb(String name,String rent) {
        try{
            Statement state=Main.connection.createStatement();
            state.execute("insert into books (bookname,bookrent,availability) values('"+name+"','"+rent+"','YES');");
            System.out.print("\nBook has been added successfully\n");
            new Library();
        }
        catch(Exception e){
            System.out.print("Something went wrong while adding the book "+e);
            new Library();
        }
        
    }
    private static void removeBookDB(String name) {
        try{
            Statement state=Main.connection.createStatement();
            state.execute("delete from books where bookname='"+name+"'");
            System.out.print("\nBook has been removed successfully\n");
            new Library();
        }
        catch(Exception e){
            System.out.print("Something went wrong while adding the book");
            new Library();
        }
        
    }
    
}
