package digitallibrary.domain;

public abstract class LibraryUser {
    private long id;
    private String name;
    private String email;
    private Role role;

    public LibraryUser(long id, String name, String email, Role role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public long getId() { return id; }

    public String getName() { return name; }

    public String getEmail() { return email; }

    public Role getRole() { return role; }

    public abstract int getBorrowLimit();
}
