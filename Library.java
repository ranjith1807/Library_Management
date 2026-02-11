public class Library {
    Library(){
        display();
    }
    public static void display(){
        System.out.print("\n1.ADD NEW BOOK\n2.REMOVE BOOK\n3.SEARCH AND RENT BOOKs\n4.RETURN BOOKs\n5.Display Books\n6.ADD NEW USER\n7.REMOVE USER\n8.Change Password\n9.LOG OUT\nENTER YOUR CHOICE : ");
        switch(Main.input.nextInt()){
            case 1:Book.addBook();break;
            case 2:Book.removeBook();break;
            case 3:Rent.searchAndBarrow();break;
            case 4:Return.returnBook();break;
            case 5:new Display();break;
            case 6:User.adduser();break;
            case 7:User.removeuser();break;
            case 8:User.changePass();break;
            default:new Login();
        }
    }
}
