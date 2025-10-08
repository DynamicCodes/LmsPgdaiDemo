import lms.LibraryManagementSystem;
import user.Librarian;
import lend.*;
import user.Member;
import user.User;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        TextBook textbook1 = new TextBook("ISBN123", "Mathematics 101", "John Doe", "Mathematics", 3);
        TextBook textbook2 = new TextBook("ISBN456", "Physics Fundamentals", "Jane Smith", "Physics", 2);
        TextBook textbook3 = new TextBook("ISBN789", "Chemistry Basics", "Albert Brown", "Chemistry", 1);

        NovelBook novel1 = new NovelBook("ISBN321", "The Great Adventure", "Emily White", "Adventure");
        NovelBook novel2 = new NovelBook("ISBN654", "Mystery of the Night", "Robert Black", "Mystery");
        NovelBook novel3 = new NovelBook("ISBN987", "Romance in Paris", "Sophia Green", "Romance");


        Member member1 = new Member("John Doe", "John@gmail");
        Librarian librarian1 = new Librarian("Bob", "bob@gmail", "EMP002");

        LibraryManagementSystem lms = new LibraryManagementSystem();
        //add books to the library
        lms.addBook(textbook1);
        lms.addBook(textbook2);
        lms.addBook(textbook3);
        lms.addBook(novel1);
        lms.addBook(novel2);
        lms.addBook(novel3);

        lms.registerUser(member1);
        lms.registerUser(librarian1);

        System.out.println("Books in the Library ");
        for(Book book : lms.searchBooks("")){
            book.displayBookDetails();
            System.out.println();
        }
        System.out.println("Regitsered Users in the Library ");
        for(User user: lms.getRegisteredUsers()){
            System.out.println("User ID: " + user.getUserId());
            System.out.println("User Name: " + user.getUserName());
            System.out.println("Contact Info: " + user.getContactInfo());
            System.out.println();
        }

        novel1.lend(member1);
       // System.out.println(User.getUserId());

    }
}