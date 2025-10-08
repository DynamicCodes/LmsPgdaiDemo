package lms;

import lend.Book;
import lend.NovelBook;
import lend.TextBook;
import user.User;

import java.util.*;

public class LibraryManagementSystem {
    private static List<Book> bookInventory;  //made static but not in question
    private List<User> registeredUsers;

    public LibraryManagementSystem() {
        this.bookInventory = new ArrayList<>();
        this.registeredUsers = new ArrayList<>();
    }


    public List<User> getRegisteredUsers() {
        return registeredUsers;
    }

    public void addBook(Book book) {
        bookInventory.add(book);
    }
    public void registerUser(User user) {
        registeredUsers.add(user);
    }

    public static List<Book> searchBooks(String criteria){
        // Implement search logic based on criteria
        List<Book> result = new ArrayList<Book>();
        for(Book book : bookInventory){
            if(book.getTitle().toLowerCase().contains(criteria.toLowerCase()) || book.getAuthor().toLowerCase().contains(criteria.toLowerCase())){
                result.add(book);
            }
        }
        return result;

    }
    public static List<Book> searchBooks(String criteria, String type){
        List<Book> result = new ArrayList<Book>();

        for (Book book : bookInventory) {
            boolean matchesType = (type.equalsIgnoreCase("TextBook") && book instanceof TextBook) ||
                    (type.equalsIgnoreCase("NovelBook") && book instanceof NovelBook);
            if (matchesType && (book.getTitle().toLowerCase().contains(criteria.toLowerCase()) ||
                    book.getAuthor().toLowerCase().contains(criteria.toLowerCase()))) {
                result.add(book);
            }
        }
        return result;
    }


}
