package digitallibrary.domain;

public class StudentUser extends LibraryUser {
    public StudentUser(long id, String name, String email) {
        super(id, name, email, Role.STUDENT);
    }

    @Override
    public int getBorrowLimit() {
        return 3;
    }
}
