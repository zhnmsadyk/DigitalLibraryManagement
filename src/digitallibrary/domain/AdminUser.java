package digitallibrary.domain;

public class AdminUser extends LibraryUser {
    public AdminUser(long id, String name, String email) {
        super(id, name, email, Role.ADMIN);
    }

    @Override
    public int getBorrowLimit() {
        return 10;
    }
}
