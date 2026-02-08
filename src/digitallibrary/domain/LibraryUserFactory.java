package digitallibrary.domain;

public class LibraryUserFactory {

    public static LibraryUser create(long id, String name, String email, Role role) {
        if (role == Role.ADMIN) {
            return new AdminUser(id, name, email);
        }
        return new StudentUser(id, name, email);
    }
}
