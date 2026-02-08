package digitallibrary.repository;

import digitallibrary.domain.LibraryUser;

import java.util.ArrayList;
import java.util.List;

public class InMemoryUserRepository implements UserRepository {

    private final List<LibraryUser> users = new ArrayList<>();

    @Override
    public void add(LibraryUser user) {
        users.add(user);
    }

    @Override
    public LibraryUser findById(Long id) {
        for (LibraryUser user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    @Override
    public List<LibraryUser> findAll() {
        return new ArrayList<>(users);
    }

    @Override
    public void update(LibraryUser user) {
        // для in-memory ничего делать не нужно
    }
}
