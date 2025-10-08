package lend;

import user.User;

public interface lendable {
    public boolean lend(User user);
    public void returnBook(User user);
    public boolean isAvailable();

}
