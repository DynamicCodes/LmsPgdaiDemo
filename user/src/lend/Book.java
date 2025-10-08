package lend;

public abstract class Book implements lendable{
    private String isbn;
    private String title;
    private String author;
    private boolean isAvailable;

    @Override
    public boolean lend(user.User user) {
        if (isAvailable && user.canBorrowBooks()) {
            isAvailable = false;
            return true;
        }
        return false;
    }
    @Override
    public void returnBook(user.User user) {
        isAvailable = true;
    }
    @Override
    public boolean isAvailable() {
        return isAvailable;
    }


    public Book(){
        this.isAvailable = true;
    }
    public Book(String isbn, String title, String author){
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }
    public Book(Book book){
        this.isbn = book.getIsbn();
        this.title = book.getTitle();
        this.author = book.getAuthor();
        this.isAvailable = book.isAvailable();
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    public abstract void displayBookDetails();
}
