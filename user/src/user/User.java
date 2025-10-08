package user;

public abstract class User {
    private String userId;
    private String userName;
    private String contactInfo;

    private static int totalUsers = 0;

    public String getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public static int getTotalUsers() {
        return totalUsers;
    }

    public User(){
        this.userId = generateUniqueId();
    }
    public User(String userName, String contactInfo) {
        this.userName = userName;
        this.contactInfo = contactInfo;
        this.userId = generateUniqueId();
    }
    public User(User user){
        this.userName = user.getUserName();
        this.contactInfo = user.getContactInfo();
        this.userId = generateUniqueId();
    }
    public abstract void displayDashboard();

    public abstract boolean canBorrowBooks();

    public final String generateUniqueId(){
        return "Users- " + String.valueOf(++totalUsers);
    }

}
