package user;

import lend.Book;
public class Librarian extends User {
    private String employeeNumber;

    public String getEmployeeNumber() {
        return employeeNumber;
    }

    public void setEmployeeNumber(String employeeNumber) {
        this.employeeNumber = employeeNumber;
    }

    public Librarian() {
    super();
    }
    public Librarian(String userName, String contactInfo, String employeeNumber) {
        super(userName, contactInfo);
        this.employeeNumber = employeeNumber;
    }

    @Override
    public void displayDashboard() {
        System.out.println("Librarian dashboard");
        System.out.println("Employee Number: " + employeeNumber);
    }

    @Override
    public boolean canBorrowBooks() {
        return true;
    }
    public void addNewBook(Book book) {

    }
    public void removeBook(Book book) {

    }
}
